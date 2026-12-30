package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaPropertyComposeInfo(
    val original: Int = 0,
    val other: Int = 0,
    val vip: Int = 0
)
