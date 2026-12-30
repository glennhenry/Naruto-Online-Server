package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaTryOut(
    val leftMinutes: Int = 0,
    val vipFlag: Int = 0,
    val guildFlag: Int = 0,
)
