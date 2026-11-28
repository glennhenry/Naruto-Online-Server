package game.player.view

import game.protocol.response.RetInfo
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class GetPlayerViewListResponse(
    val ret: RetInfo = RetInfo(0, ""),
    val playerViewList: List<PlayerShowInfo>,
    val teamMoveList: List<TeamShowInfo>,
    val selfTeam: TeamShowInfo?,
    val sceneId: Int,
)
