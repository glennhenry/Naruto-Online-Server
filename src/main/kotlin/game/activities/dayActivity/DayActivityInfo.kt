package game.activities.dayActivity

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class DayActivityInfo(
    val type: DayActivityType,
    val desc: String,
    val image: String,
    val openUi: String,
    val arg: Int,
    val argType: Int,
    val data: Int
)
