package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaLegendConf(
    val ninjaId: UInt = 0u,
    val needStar: UInt = 0u,
    val needLevel: UInt = 0u,
    val needFavour: UInt = 0u,
    val needFinishNinjaAry: List<UInt> = emptyList(),
    val needSequenceNinjaAry: List<UInt> = emptyList(),
    val clientId: UInt = 0u,
    val sortId: Int = 0,
    val skipCheckTimes: Boolean = false,
)
