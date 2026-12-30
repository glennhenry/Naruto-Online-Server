package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class StarDetail(
    val upgradeStarNinjaId: UInt = 0u,
    val starAddition: UInt = 0u
)
