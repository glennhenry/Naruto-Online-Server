package game.expedition

import kotlinx.serialization.Serializable

@Serializable
data class NewExpeditionDifficultyInfo(
    val difficulty: NewExpeditionDifficultyType,
    val state: NewExpeditionDifficultyState,
    val remainTime: UInt = 0u
)
