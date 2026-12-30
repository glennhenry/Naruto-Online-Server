package game.player.ninja

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
enum class NinjaSourceType(val id: Int) {
    @ProtoNumber(1) NINJA_SOURCE_TYPE_DEFAULT(1),
    @ProtoNumber(2) NINJA_SOURCE_TYPE_BASE_MAIN(2),
    @ProtoNumber(3) NINJA_SOURCE_TYPE_BASE_RASHOMON(3),
    @ProtoNumber(4) NINJA_SOURCE_TYPE_BASE_MONEY(4),
    @ProtoNumber(5) NINJA_SOURCE_TYPE_SINGLE_ARENA_INFERIOR(5),
    @ProtoNumber(6) NINJA_SOURCE_TYPE_SINGLE_ARENA_MEDIUM(6),
    @ProtoNumber(7) NINJA_SOURCE_TYPE_EXPEDITION(7),
    @ProtoNumber(8) NINJA_SOURCE_TYPE_RANK_BATTLE_MID(8),
    @ProtoNumber(9) NINJA_SOURCE_TYPE_RANK_BATTLE_DOWN(9),
    @ProtoNumber(10) NINJA_SOURCE_TYPE_RANK_BATTLE_UP(10),
    @ProtoNumber(11) NINJA_SOURCE_TYPE_WARWORSHIP(11),
    @ProtoNumber(12) NINJA_SOURCE_TYPE_ARENA_PEAK(12),
    @ProtoNumber(17) NINJA_SOURCE_TYPE_MINECRAFT(17),
    @ProtoNumber(18) NINJA_SOURCE_TYPE_MINECRAFT_1(18),
    @ProtoNumber(19) NINJA_SOURCE_TYPE_MINECRAFT_2(19),
    @ProtoNumber(20) NINJA_SOURCE_TYPE_MINECRAFT_3(20),
    @ProtoNumber(21) NINJA_SOURCE_TYPE_MINECRAFT_4(21),
    @ProtoNumber(22) NINJA_SOURCE_TYPE_BATTLE_ROYAL2(22),
    @ProtoNumber(23) NINJA_SOURCE_TYPE_WARWORSHIP2(23),
    @ProtoNumber(24) NINJA_SOURCE_TYPE_ARENA_THEME(24),
    @ProtoNumber(25) NINJA_SOURCE_TYPE_ARENA_3V3(25),
    @ProtoNumber(28) NINJA_SOURCE_TYPE_JDC_1(28),
    @ProtoNumber(29) NINJA_SOURCE_TYPE_JDC_2(29),
    @ProtoNumber(30) NINJA_SOURCE_TYPE_JDC_3(30);

    companion object {
        private val lookup = NinjaSourceType.entries.associateBy { it.id }
        fun fromId(id: Int): NinjaSourceType? = lookup[id]
    }
}
