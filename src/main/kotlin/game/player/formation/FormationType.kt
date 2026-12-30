package game.player.formation

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
enum class FormationType(val id: Int) {
    @ProtoNumber(0) DEFAULT_FORMATION(0),
    @ProtoNumber(1) BASE_MAIN_FORMATION(1),
    @ProtoNumber(2) BASE_RASHOMON_FORMATION(2),
    @ProtoNumber(3) BASE_MONEY_FORMATION(3),
    @ProtoNumber(4) SINGLE_ARENA_INFERIOR(4),
    @ProtoNumber(5) SINGLE_ARENA_MEDIUM(5),
    @ProtoNumber(8) EXPEDITION_FORMATION(8),
    @ProtoNumber(9) FORMATION_TYPE_RANK_BATTLE_MID(9),
    @ProtoNumber(10) FORMATION_TYPE_RANK_BATTLE_DOWN(10),
    @ProtoNumber(11) FORMATION_TYPE_RANK_BATTLE_UP(11),
    @ProtoNumber(14) FORMATION_TYPE_WARWORSHIP(14),
    @ProtoNumber(19) FORMATION_TYPE_ARENA_PEAK(19),
    @ProtoNumber(20) FORMATION_TYPE_MINECRAFT_1(20),
    @ProtoNumber(21) FORMATION_TYPE_MINECRAFT_2(21),
    @ProtoNumber(22) FORMATION_TYPE_MINECRAFT_3(22),
    @ProtoNumber(23) FORMATION_TYPE_MINECRAFT_4(23),
    @ProtoNumber(24) FORMATION_TYPE_MINECRAFT_ROB(24),
    @ProtoNumber(25) FORMATION_TYPE_MINECRAFT_MIRROR(25),
    @ProtoNumber(26) FORMATION_TYPE_WARWORSHIP2(26),
    @ProtoNumber(27) FORMATION_TYPE_ARENA_THEME(27),
    @ProtoNumber(28) FORMATION_TYPE_ARENA_3V3(28),
    @ProtoNumber(29) FORMATION_TYPE_JDC_1(29),
    @ProtoNumber(30) FORMATION_TYPE_JDC_2(30),
    @ProtoNumber(31) FORMATION_TYPE_JDC_3(31);

    companion object {
        private val lookup = FormationType.entries.associateBy { it.id }
        fun fromId(id: Int): FormationType? = lookup[id]
    }
}
