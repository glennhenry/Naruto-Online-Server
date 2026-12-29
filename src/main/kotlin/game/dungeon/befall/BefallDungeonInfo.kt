package game.dungeon.befall

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class BefallDungeonInfo(
    val dungeonId: Int = 0,
    val remainderTimes: Int = 0,
    val difficultyList: List<BefallDifficultyInfo> = emptyList(),
    val beginTime: UInt = 0u,
    val endTime: UInt = 0u,
    val guildExtendTimes: UInt = 0u,
    val useExtendPlayers: List<String> = emptyList(),
)
