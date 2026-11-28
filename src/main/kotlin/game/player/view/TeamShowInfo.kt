package game.player.view

import game.player.common.PlayerKey
import game.player.common.Point
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class TeamShowInfo(
    val captain: PlayerShowInfo,
    val followMember: List<PlayerShowInfo>,
    val teamId: ULong,
    val isFight: Boolean,
    val notifyType: MoveNotifyType,
    val points: List<Point>
) {
    companion object {
        fun dummy(): TeamShowInfo {
            return TeamShowInfo(
                captain = PlayerShowInfo.dummy(PlayerKey(0u, 1u, 1u)),
                followMember = emptyList(),
                teamId = 1u,
                isFight = false,
                notifyType = MoveNotifyType.PROTO_MOVE_NOTIFY_TYPE_FLASH,
                points = emptyList()
            )
        }
    }
}
