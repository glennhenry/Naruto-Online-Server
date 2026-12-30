package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class AwakeItem(
    val awakeNeedItemId: UInt = 0u,
    val awakeNeedItemNum: UInt = 0u,
    val awakeHaveItemNum: UInt = 0u,
)
