package game.player.view

import game.protocol.response.RetInfo
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class GetNpcLocationResponse(
    val ret: RetInfo = RetInfo(0, ""),
    val npcList: List<NpcLocation>,
    val sceneId: Int
)
