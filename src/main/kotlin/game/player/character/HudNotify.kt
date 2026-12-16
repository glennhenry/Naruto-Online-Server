package game.player.character

import kotlinx.serialization.Serializable

@Serializable
data class HudNotify(
    val type: HudMessageType,
    val hudList: List<HudInfo>,
    val unopenedList: List<HudInfo>
)
