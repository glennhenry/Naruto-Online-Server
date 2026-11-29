package game.dungeon

import kotlinx.serialization.Serializable

@Serializable
data class FoisonDungeonInfo(
    val dungeonId: UInt,
    val isOpen: Boolean,
    val openDay: Int,
    val needPower: UInt,
    val passTimes: UInt,
    val passUlimit: UInt,
    val coolTime: Int,
    val easyOpenLevel: Int,
    val normalOpenLevel: Int,
    val hardOpenLevel: Int,
    val veryHardOpenLevel: Int,
    val ultimateOpenLevel: Int,
    val bestEvaluate: UInt,
)
