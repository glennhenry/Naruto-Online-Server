package game.player.character

import kotlinx.serialization.Serializable

@Serializable
data class HudInfo(
    val type: HudType,
    val status: HudStatusType?,
    val openLevel: Int,
    val refreshTime: UInt?
) {
    companion object {
        fun default(type: HudType, level: Int): HudInfo {
            return HudInfo(
                type = type,
                status = HudStatusType.PROTO_HUD_STATUS_TYPE_DEFAULT,
                openLevel = level,
                refreshTime = null
            )
        }

        fun flash(type: HudType, level: Int): HudInfo {
            return HudInfo(
                type = type,
                status = HudStatusType.PROTO_HUD_STATUS_TYPE_FLASH,
                openLevel = level,
                refreshTime = null
            )
        }
    }
}
