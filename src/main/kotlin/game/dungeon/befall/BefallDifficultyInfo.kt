package game.dungeon.befall

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class BefallDifficultyInfo(
    val type: BefallDifficultyType,
    val openLevel: Int = 1,
    val needStrength: Int = 1
)
