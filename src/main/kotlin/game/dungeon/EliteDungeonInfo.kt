package game.dungeon

import kotlinx.serialization.Serializable

@Serializable
data class EliteDungeonInfo(
    val dungeonId: UInt,
    val needPower: UInt,
    val openLevel: UInt,
    val passTimes: UInt,
    val passUlimit: UInt,
    val bestEvaluate: UInt,
    val resetNeedGold: Int,
    val isRecommend: Boolean,
    val todayResetNum: Int,
    val todayResetUltimate: Int,
)
