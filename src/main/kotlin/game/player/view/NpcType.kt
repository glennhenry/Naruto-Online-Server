package game.player.view

import kotlinx.serialization.Serializable

@Serializable
enum class NpcType(val id: Int) {
    NPC_TYPE_WORLD_BOSS(0),
    NPC_TYPE_PVP_BATTLE_FIELD(1),
    NPC_TYPE_FIGHT(2),
    NPC_TYPE_INTERACTION(3),
    NPC_TYPE_TRIGGER(4),
    NPC_TYPE_PORTAL(5),
    NPC_TYPE_ROPE(7),
    NPC_TYPE_SNARE(8),
    NPC_TYPE_OBSTACLE(9),
    NPC_TYPE_SEAL(10),
    NPC_TYPE_INVISBLE(11),
    NPC_TYPE_ACTIVITY(13),
    NPC_TYPE_LIMIT(14),
    NPC_TYPE_BOSS(16),
    NPC_TYPE_STRONGHOLD(17);

    companion object {
        private val lookup = NpcType.entries.associateBy { it.id }
        fun fromId(id: Int): NpcType? = lookup[id]
    }
}
