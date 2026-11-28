package game.player.view

import kotlinx.serialization.Serializable

@Serializable
data class GetPlayerViewListRequest(
    val sceneId: Int
)
