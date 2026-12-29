package game.expedition

import kotlinx.serialization.Serializable

@Serializable
enum class NewExpeditionDifficultyState(val id: Int) {
    PROTO_NEW_EXPEDITION_DIFFICULTY_OPEN(1),
    PROTO_NEW_EXPEDITION_DIFFICULTY_LOCK(2),
    PROTO_NEW_EXPEDITION_DIFFICULTY_SELECT(3);

    companion object {
        private val lookup = NewExpeditionDifficultyState.entries.associateBy { it.id }
        fun fromId(id: Int): NewExpeditionDifficultyState? = lookup[id]
    }
}
