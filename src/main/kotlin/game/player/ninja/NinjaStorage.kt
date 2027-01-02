package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaStorage(
    val ninjaInfo: List<NinjaInfo> = emptyList()
)
