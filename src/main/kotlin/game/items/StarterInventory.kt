package game.items

import game.tasks.ConditionInfo
import game.tasks.TaskInfo
import kotlinx.serialization.Serializable

const val FIRST_TASK = 10001
const val REGISTRATION_TASK = 10006
const val KONOHAMARU_TASK = 10011
const val FRAGMENT = 20400002u
private const val IRON = 10600101u
private const val GOGGLES = 30501101u

// Reward group 30010006 lists the same equipment twice. Each copy needs its own sequence.
val taskAwards = mapOf(
    FIRST_TASK to listOf(ItemInfo(IRON, 1, 0u), ItemInfo(GOGGLES, 2, 0u)),
    REGISTRATION_TASK to listOf(ItemInfo(FRAGMENT, 5, 0u))
)

data class StarterInventory(
    val iron: Int,
    val sequences: List<Long>,
    val equipped: Long,
    val fragments: Int,
    val recruited: Boolean,
    val completed: List<UInt>,
    val accepted: Boolean
) {
    fun currentTask(): TaskInfo {
        val task = when (completed.lastOrNull()?.toInt()) {
            REGISTRATION_TASK -> KONOHAMARU_TASK
            FIRST_TASK -> REGISTRATION_TASK
            else -> FIRST_TASK
        }
        val state = when {
            task == FIRST_TASK -> 2u
            !accepted -> 0u
            task == REGISTRATION_TASK -> 2u
            else -> 1u
        }
        val objectives = if (task == KONOHAMARU_TASK) {
            listOf(ConditionInfo(id = 1u, type = 2u, state = 0u, data = 0u))
        } else emptyList()
        return TaskInfo(
            id = task.toUInt(),
            type = 1u, state = state, isNew = 1u, conditions = objectives,
            acceptTime = 0u, condState = if (state == 2u) 1u else 0u, activePoint = 0
        )
    }

    fun bag(): BagInfo {
        val items = if (iron > 0) {
            listOf(BagItemInfo(CommonItemInfo(IRON, iron.toUInt(), 0u, 0), null, 0u))
        } else emptyList()
        val cards = if (fragments > 0) {
            val status = when {
                recruited -> BagCardRecruitStatus.PROTO_BAG_CARD_RECRUIT_STATUS_ALREADY
                fragments >= REQUIRED_FRAGMENTS -> BagCardRecruitStatus.PROTO_BAG_CARD_RECRUIT_STATUS_CAN
                else -> BagCardRecruitStatus.PROTO_BAG_CARD_RECRUIT_STATUS_CANNT
            }
            listOf(BagCardInfo(FRAGMENT, fragments.toUInt(), 0u, 0u, status))
        } else emptyList()
        return BagInfo.empty().copy(
            card = cards,
            item = items,
            equip = sequences.filter { it != equipped }.map(::goggles)
        )
    }

    fun worn(): List<EquipInfo> = sequences.filter { it == equipped }.map(::goggles)

    private fun goggles(sequence: Long) = EquipInfo(
        id = GOGGLES, num = 1u, level = 1u, inlay = emptyList(), sequence = sequence.toULong(),
        forgeAttr = List(5) { 0 }, index = sequence.toUInt(), forgeQualityAttr = List(5) { 0 },
        forgeLevel = 0, inlayStone = emptyList(), forgeSurmount = 0, protoFumoInfo = null
    )
}

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@Serializable
data class EquipmentRequest(
    val cmdId: Int,
    val ninjaSeq: UInt = 0u,
    @kotlinx.serialization.protobuf.ProtoPacked val equipmentSequence: List<ULong> = emptyList()
)
