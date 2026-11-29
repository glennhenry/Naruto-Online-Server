package game.dungeon

import kotlinx.serialization.Serializable

@Serializable
data class InfiniteIdolDungeonInfo(
    val dungeonId: UInt,
    val isOpen: Boolean,
    val challengeTimes: Boolean,
    val challengeMaxvalue: Boolean,
    val goodsIdList: List<UInt>,
    val isTooltip: Boolean,
    val isRadis: Boolean,
)
