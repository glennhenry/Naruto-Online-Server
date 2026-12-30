package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaStarInfo(
    val ninjaPiecesId: UInt = 0u,
    val beginStar: UInt = 0u,
    val starDetail: List<StarDetail> = emptyList(),
)
