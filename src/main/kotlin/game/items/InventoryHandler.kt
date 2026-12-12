@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)

package game.items

import game.i18n.Messages

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.character.ProgressUpdate
import game.player.register.CharacterStore
import game.player.view.PlayerScene
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.ProtocolCmd.*
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import game.tasks.TaskInfo
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber
import kotlinx.serialization.protobuf.ProtoType
import kotlinx.serialization.protobuf.ProtoIntegerType.SIGNED

@Serializable
data class TaskRequest(val taskId: Int)

@Serializable
private data class Result(val ret: RetInfo)

@Serializable
private data class TitleList(val ret: RetInfo, val chosenTitle: UInt)

@Serializable
private data class Reward(
    val ret: RetInfo,
    @ProtoNumber(3) val newTask: List<TaskInfo>,
    @ProtoNumber(4) val award: List<ItemInfo>
)

@Serializable
private data class Accepted(val ret: RetInfo, val task: TaskInfo)

@Serializable
private data class BagChange(val bagInfo: BagInfo, val typeList: List<GetBagListType>)

@Serializable
private data class NinjaEquipment(val sequence: UInt, val id: UInt, val level: UInt, val equip: List<EquipInfo>)

@Serializable
private data class FormationEquipment(val ninjaEquip: List<NinjaEquipment>)

@Serializable
private data class EquipmentResult(val ret: RetInfo, val ninjaEquip: FormationEquipment)

@Serializable
private data class NinjaPackage(val ninjas: List<Ninja>, val capacity: UInt, val nextLevel: UInt)

@Serializable
private data class PackageResult(val ret: RetInfo, val ninjaPackage: NinjaPackage)

@Serializable
private data class Position(
    val sequence: UInt,
    @ProtoType(SIGNED) val location: Int,
    @ProtoType(SIGNED) val ninjaId: Int,
    @ProtoType(SIGNED) val hp: Int,
    @ProtoType(SIGNED) val maxHp: Int,
    @ProtoType(SIGNED) val order: Int,
    @ProtoNumber(8) @ProtoType(SIGNED) val level: Int
)

@Serializable
private data class Hotkeys(val q: Int, val w: Int, val e: Int, val r: Int, val t: Int)

@Serializable
private data class Formation(
    val id: UInt, val level: UInt, val current: Boolean, val ninja: List<Position>,
    val hotkeys: Hotkeys, val used: Int, val capacity: Int, val maxNinjas: Int
)

@Serializable
private data class FormationResult(
    val ret: RetInfo, val formation: Formation, val index: Int, val names: List<String>
)

@Serializable
private data class NinjaChange(val ninjas: List<Ninja>)

@Serializable
private data class NinjaList(val ret: RetInfo, val ninjas: List<Ninja>)

class InventoryHandler(
    private val command: ProtocolCmd,
    private val characters: CharacterStore
) : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType = cmdtype(command)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        val success = RetInfo(0, "")
        if (command == CMD_TITLE_GET_TITLE_LIST) {
            connection.write(response(TitleList(success, 0u), fanchant))
            return@with
        }
        val login = characters.session(connection)
        if (login == null) {
            connection.write(response(Result(RetInfo(-1, Messages.LoginRequired)), fanchant))
            return@with
        }

        val task = fanchant.payload as? TaskRequest
        val changed = when (command) {
            TASK_GET_TASK_REWARD -> when (task?.taskId) {
                FIRST_TASK -> characters.claimOpening(connection)
                REGISTRATION_TASK -> characters.claimRegistration(connection)
                else -> false
            }
            TASK_RECEIVE_TASK -> task != null && characters.acceptTask(connection, task.taskId)
            USE_ITEM -> characters.recruit(connection, fanchant.payload as UseItemRequest)
            EQUIP_OPERATION -> characters.equip(connection, fanchant.payload as EquipmentRequest)
            else -> true
        }
        val inventory = characters.inventory(connection)
        if (!changed || inventory == null) {
            connection.write(response(Result(RetInfo(-1, Messages.TaskOrEquipmentUnavailable)), fanchant))
            return@with
        }

        if (command == TASK_GET_TASK_REWARD) {
            val player = characters.find(login) ?: return@with
            val scene = connection.get(PlayerScene.CONNECTION_KEY) as? PlayerScene
            if (scene != null) connection.put(PlayerScene.CONNECTION_KEY, scene.copy(level = player.level))
            val update = ProgressUpdate(15, player.level, player.money, player.exp)
            connection.write(response(update, fanchant.copy(command = UPDATE_SELF_INFO, serial = 0)))
        }
        if (command == TASK_GET_TASK_REWARD && task?.taskId == REGISTRATION_TASK) {
            val menu = fanchant.copy(command = CMD_ZONE_HUD_OPEN, serial = 0)
            connection.write(response(characterMenu(true), menu))
        }
        if (command == TASK_GET_TASK_REWARD || command == EQUIP_OPERATION || command == USE_ITEM) {
            val notify = fanchant.copy(command = NOTIFY_ITEM_CHANGED, serial = 0)
            val bag = BagChange(inventory.bag(), listOf(GetBagListType.PROTO_GET_BAG_LIST_TYPE_ALL))
            connection.write(response(bag, notify))
        }
        val packet = when (command) {
            TASK_GET_TASK_REWARD -> response(Reward(success, listOf(inventory.currentTask()), taskAwards.getValue(requireNotNull(task).taskId)), fanchant)
            TASK_RECEIVE_TASK -> response(Accepted(success, inventory.currentTask()), fanchant)
            else -> {
                val player = characters.find(login) ?: return@with
                val ninja = Ninja(
                    0u, player.ninjia, player.level, 2u, Ninja.detail(player.hp, player.maxHp),
                    inventory.worn(), player.exp, 0
                )
                if (command == EQUIP_OPERATION) {
                    val notify = fanchant.copy(command = NINJA_INFO_CHANGE_NOTIFY, serial = 0)
                    connection.write(response(NinjaChange(listOf(ninja)), notify))
                }
                when (command) {
                    CHOOSE_FORMATION -> {
                        val position = Position(
                            ninja.sequence, 4, ninja.id.toInt(), player.hp.toInt(),
                            player.maxHp.toInt(), 0, ninja.level.toInt()
                        )
                        val formation = Formation(
                            0u, 1u, true, listOf(position), Hotkeys(0, -1, -1, -1, -1), 1, 10, 4
                        )
                        response(FormationResult(success, formation, 0, listOf(player.name)), fanchant)
                    }
                    CMD_ZONE_GET_NINJA_PACKAGE, NINJA_GET_NINJA_TROOP ->
                        response(PackageResult(success, NinjaPackage(listOf(ninja), 2u, 4u)), fanchant)
                    CMD_ZONE_GET_NINJA_STORAGE -> {
                        val offset = (fanchant.payload as StorageRequest).offset
                        val stored = if (inventory.recruited && offset == 0) listOf(Ninja.companionNinja()) else emptyList()
                        response(ReserveResult(success, Reserve(stored)), fanchant)
                    }
                    NINJA_GET_STRENGTHEN_LIST -> {
                        val page = (fanchant.payload as RosterRequest).ninjaType
                        response(RosterResponse(success, inventory.roster(page, ninja)), fanchant)
                    }
                    USE_ITEM -> {
                        val notify = fanchant.copy(command = NINJA_INFO_CHANGE_NOTIFY, serial = 0)
                        connection.write(response(NinjaChange(listOf(Ninja.companionNinja())), notify))
                        response(Result(success), fanchant)
                    }
                    NINJA_GET_NINJA_INFO -> {
                        val requested = (fanchant.payload as NinjaInfoRequest).ninjaSequence
                        val owned = listOf(ninja) + if (inventory.recruited) listOf(Ninja.companionNinja()) else emptyList()
                        response(NinjaList(success, owned.filter { requested.isEmpty() || it.sequence in requested }), fanchant)
                    }
                    else -> {
                        val equipped = NinjaEquipment(ninja.sequence, ninja.id, ninja.level, ninja.equipment)
                        response(EquipmentResult(success, FormationEquipment(listOf(equipped))), fanchant)
                    }
                }
            }
        }
        connection.write(packet)
    }

    companion object {
        val commands = listOf(
            CMD_TITLE_GET_TITLE_LIST, USE_ITEM, NINJA_GET_STRENGTHEN_LIST,
            TASK_GET_TASK_REWARD, TASK_RECEIVE_TASK, CHOOSE_FORMATION, GET_EQUIPMENT_LIST, EQUIP_OPERATION,
            CMD_ZONE_GET_NINJA_PACKAGE, CMD_ZONE_GET_NINJA_STORAGE, NINJA_GET_NINJA_TROOP, NINJA_GET_NINJA_INFO
        )
    }
}

@Serializable
private data class Reserve(val ninjaInfo: List<Ninja>)

@Serializable
private data class ReserveResult(val ret: RetInfo, val ninjaStorage: Reserve)
