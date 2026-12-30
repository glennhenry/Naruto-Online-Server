package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class MetamorphicInfo(
    val metamorphicType: Int = 0,
    val grade: Int = 0,
    val rarity: Int = 0
)
