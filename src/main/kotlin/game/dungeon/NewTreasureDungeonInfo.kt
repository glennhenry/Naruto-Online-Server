package game.dungeon

import kotlinx.serialization.Serializable

@Serializable
data class NewTreasureDungeonInfo(
    val dungeonId: UInt,
    val isOpen: Boolean,
    val passTimes: UInt,
    val passUlimit: UInt,
    val openLevel: Int,
    val openLevelToplimit: Int,
    val expTopLimit: Int,
    val expGotTotal: Int,
    val activePoint: Int,
    val activePointRequired: Int,
)
