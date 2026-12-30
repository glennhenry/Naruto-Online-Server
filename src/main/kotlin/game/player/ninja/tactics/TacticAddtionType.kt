package game.player.ninja.tactics

import kotlinx.serialization.Serializable

@Serializable
enum class TacticAddtionType(val id: Int) {
    PROTO_TACTIC_ADDTION_DUMMY(0),
    PROTO_TACTIC_ADDTION_TYPE_HP(1),
    PROTO_TACTIC_ADDTION_TYPE_BODY_ATTACK(2),
    PROTO_TACTIC_ADDTION_TYPE_BODY_DEFENSE(3),
    PROTO_TACTIC_ADDTION_TYPE_NINJA_ATTACK(4),
    PROTO_TACTIC_ADDTION_TYPE_NINJA_DEFENSE(5),
    PROTO_TACTIC_ADDTION_TYPE_CRIT_VALUE(6),
    PROTO_TACTIC_ADDTION_TYPE_CRIT_DAMAGE_VALUE(7),
    PROTO_TACTIC_ADDTION_TYPE_SPEED(8),
    PROTO_TACTIC_ADDTION_TYPE_COMBO_VALUE(9),
    PROTO_TACTIC_ADDTION_TYPE_CONTROL_VALUE(10);

    companion object {
        private val lookup = TacticAddtionType.entries.associateBy { it.id }
        fun fromId(id: Int): TacticAddtionType? = lookup[id]
    }
}
