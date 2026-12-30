package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaDetailInfo(
    val birthPlace: UInt = 0u,
    val birthday: UInt = 0u,
    val leaderPower: UInt = 0u,
    val property: NinjaPropertyInfo = NinjaPropertyInfo()
)
