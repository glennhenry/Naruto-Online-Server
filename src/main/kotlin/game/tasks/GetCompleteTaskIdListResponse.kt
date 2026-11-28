package game.tasks

import game.protocol.response.RetInfo
import kotlinx.serialization.Serializable

@Serializable
data class GetCompleteTaskIdListResponse(
    val ret: RetInfo = RetInfo(0, ""),
    val id: List<UInt>
)
