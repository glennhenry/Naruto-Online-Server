package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class SecondAwakeInfoList(
    val secondAwakenInfos: List<SecondAwakeInfo> = emptyList()
)
