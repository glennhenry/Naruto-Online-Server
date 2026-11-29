package game.dungeon

import game.protocol.response.RetInfo
import kotlinx.serialization.Serializable

@Serializable
data class GetDungeonListResponse(
    val ret: RetInfo = RetInfo(0, ""),
    val normalDungeonList: List<NormalDungeonInfo>,
    val eliteDungeonList: List<EliteDungeonInfo>,
    val teamDungeonHasRewardTimes: Int,
    val teamDungeonFriendRewardTimes: Int,
    val teamDungeonList: List<TeamDungeonInfo>,
    val foisonDungeonList: List<FoisonDungeonInfo>,
    val treasureDungeonList: List<TreasureDungeonInfo>,
    val newTreasureDungeonList: List<NewTreasureDungeonInfo>,
    val infiniteIdolDungeonList: List<InfiniteIdolDungeonInfo>,
)
