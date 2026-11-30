package game.player.friend

import game.protocol.response.RetInfo
import kotlinx.serialization.Serializable

@Serializable
data class GetBlackListResponse(
    val retInfo: RetInfo = RetInfo(0, ""),
    val blackList: List<BlackListInfo>
)
