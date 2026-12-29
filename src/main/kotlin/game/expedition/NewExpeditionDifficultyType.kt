package game.expedition

import kotlinx.serialization.Serializable

@Serializable
enum class NewExpeditionDifficultyType(val id: Int) {
    PROTO_NEW_EXPEDITION_DIFFICULTY_TYPE_INVALID(0),
    PROTO_NEW_EXPEDITION_DIFFICULTY_TYPE_COMMON(1),
    PROTO_NEW_EXPEDITION_DIFFICULTY_TYPE_ELITE(2),
    PROTO_NEW_EXPEDITION_DIFFICULTY_TYPE_LIMIT(3);

    companion object {
        private val lookup = NewExpeditionDifficultyType.entries.associateBy { it.id }
        fun fromId(id: Int): NewExpeditionDifficultyType? = lookup[id]
    }
}
