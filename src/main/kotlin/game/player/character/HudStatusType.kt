package game.player.character

import kotlinx.serialization.Serializable

@Serializable
enum class HudStatusType(val id: Int) {
    PROTO_HUD_STATUS_TYPE_DEFAULT(0),
    PROTO_HUD_STATUS_TYPE_FLASH(1),
    PROTO_HUD_STATUS_TYPE_DISAPPEAR(2),
    PROTO_HUD_STATUS_TYPE_NEED_GUIDE(3);

    companion object {
        private val lookup = HudStatusType.entries.associateBy { it.id }
        fun fromId(id: Int): HudStatusType? = lookup[id]
    }
}
