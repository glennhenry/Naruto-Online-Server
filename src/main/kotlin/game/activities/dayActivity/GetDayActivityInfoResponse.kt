package game.activities.dayActivity

import encore.annotation.Encode
import encore.annotation.Mode
import game.protocol.response.RetInfo
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class GetDayActivityInfoResponse(
    val ret: RetInfo = RetInfo(0, ""),
    @Encode(Mode.NEVER) val dayActivityInfo: DayActivityInfo? = null
)
