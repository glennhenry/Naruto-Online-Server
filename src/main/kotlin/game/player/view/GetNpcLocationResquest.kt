package game.player.view

import kotlinx.serialization.Serializable

@Serializable
data class GetNpcLocationResquest(
    val sceneId: Int
)
