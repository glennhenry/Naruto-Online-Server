package game.activities.dayActivity

import game.protocol.response.RetInfo
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class GetDayActivityInfoResponse(
    val ret: RetInfo = RetInfo(0, ""),
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val dayActivityInfo: DayActivityInfo? = null
)
