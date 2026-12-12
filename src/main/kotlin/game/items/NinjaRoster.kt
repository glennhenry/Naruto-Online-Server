@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)

package game.items

import game.protocol.response.RetInfo
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoIntegerType.SIGNED
import kotlinx.serialization.protobuf.ProtoNumber
import kotlinx.serialization.protobuf.ProtoType

const val STARTER_NINJA = 11000111u
const val REQUIRED_FRAGMENTS = 5

@Serializable
data class UseItemRequest(val items: List<ItemIndex> = emptyList())

@Serializable
data class ItemIndex(val index: UInt = 0u, val itemId: UInt, val num: UInt)

@Serializable
data class StorageRequest(@ProtoNumber(2) val offset: Int = 0)

@Serializable
data class RosterRequest(val ninjaType: Int = 0)

@Serializable
data class Attribute(val original: Int, val other: Int, val vip: Int)

@Serializable
data class Properties(
    val hp: Int, val maxHp: Attribute, val attack: Attribute, val defense: Attribute,
    val ninjutsu: Attribute, val resistance: Attribute
)

@Serializable
data class NinjaDetail(@ProtoNumber(4) val leadership: UInt, @ProtoNumber(5) val properties: Properties)

@Serializable
data class Ninja(
    val sequence: UInt, val id: UInt, val level: UInt, val state: UInt,
    val detail: NinjaDetail,
    val equipment: List<EquipInfo>,
    @ProtoNumber(9) val exp: UInt,
    @ProtoNumber(15) @ProtoType(SIGNED) val stars: Int
) {
    companion object {
        // CrewNinjaModule reads every composed stat before populating the equipment slots.
        fun detail(hp: UInt, maxHp: UInt): NinjaDetail {
            val empty = Attribute(0, 0, 0)
            return NinjaDetail(1u, Properties(hp.toInt(), Attribute(maxHp.toInt(), 0, 0), empty, empty, empty, empty))
        }

        fun companionNinja() = Ninja(1u, STARTER_NINJA, 1u, 0u, detail(100u, 100u), emptyList(), 0u, 0)
    }
}

@Serializable
data class RecruitInfo(val ninjaId: UInt, val item: UInt, val count: UInt, val required: UInt)

@Serializable
data class RosterEntry(
    val owned: Int,
    @EncodeDefault(EncodeDefault.Mode.NEVER) val ninja: Ninja? = null,
    @EncodeDefault(EncodeDefault.Mode.NEVER) val recruit: RecruitInfo? = null
)

@Serializable
data class Roster(val entries: List<RosterEntry>)

@Serializable
data class RosterResponse(val ret: RetInfo, val roster: Roster)

fun StarterInventory.roster(page: Int, main: Ninja): Roster {
    val entries = when {
        page == 0 -> listOf(RosterEntry(1, ninja = main))
        page != 1 -> emptyList()
        recruited -> listOf(RosterEntry(1, ninja = Ninja.companionNinja()))
        fragments > 0 -> listOf(RosterEntry(0, recruit = RecruitInfo(
            STARTER_NINJA, FRAGMENT, fragments.toUInt(), REQUIRED_FRAGMENTS.toUInt()
        )))
        else -> emptyList()
    }
    return Roster(entries)
}

@Serializable
data class NinjaInfoRequest(@kotlinx.serialization.protobuf.ProtoPacked val ninjaSequence: List<UInt> = emptyList())
