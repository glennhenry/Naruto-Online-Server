package game.battle

import game.protocol.response.RetInfo
import kotlinx.serialization.Serializable

@Serializable
data class FightReconnectResponse(
    val ret: RetInfo = RetInfo(0, ""),
    val crossSvrInfo: CrossSvrInfo?,
    val isInGvgWatch: Boolean,
    val isMixGvg: Boolean,
    val isTowerOfWorlds: Boolean
)
