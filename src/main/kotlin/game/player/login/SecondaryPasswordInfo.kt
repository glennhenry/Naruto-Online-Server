package game.player.login

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class SecondaryPasswordInfo(
    val status: SecondaryPasswordStatus,
    val remaindForgetTime: UInt,
    val canTryTimes: Int
)
