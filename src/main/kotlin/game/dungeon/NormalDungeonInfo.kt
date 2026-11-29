package game.dungeon

import kotlinx.serialization.Serializable

// plot instance
@Serializable
data class NormalDungeonInfo(
    val dungeonId: UInt,
    val needPower: UInt,
    val openLevel: UInt,
    val bestEvaluate: UInt
)
