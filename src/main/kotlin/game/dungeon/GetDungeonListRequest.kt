package game.dungeon

import kotlinx.serialization.Serializable

@Serializable
data class GetDungeonListRequest(
    val type: GetDungeonListType
)
