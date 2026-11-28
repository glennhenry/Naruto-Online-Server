package game.player.view

import game.player.character.DiamondInfo
import game.player.character.ExtraShowInfo
import game.player.character.PlayerVipLevel
import game.player.character.TaskSign
import game.player.common.PlayerKey
import game.player.common.Point
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class PlayerShowInfo(
    val playerKey: PlayerKey,
    val ninja: Int,
    val notifyType: MoveNotifyType,
    val points: List<Point>,
    val name: String,
    val isFight: Boolean,
    val vipLevel: PlayerVipLevel,
    val level: Int,
    val titleId: UInt,
    val diamondInfo: DiamondInfo?,
    val taskSign: TaskSign,
    val showNinja: Int,
    val fashionNinja: Int,
    val extraShowInfo: ExtraShowInfo,
) {
    companion object {
        fun dummy(playerKey: PlayerKey): PlayerShowInfo {
            return PlayerShowInfo(
                playerKey = playerKey,
                ninja = 10000101,
                notifyType = MoveNotifyType.PROTO_MOVE_NOTIFY_TYPE_MOVE,
                points = listOf(Point(5u, 5u), Point(10u, 10u)),
                name = "TestName",
                isFight = false,
                vipLevel = PlayerVipLevel.PROTO_PLAYER_VIP_LEVEL_NONE,
                level = 12,
                titleId = 0u,
                diamondInfo = null,
                taskSign = TaskSign.PROTO_TASK_SIGN_SCENE_ESCORT_NONE,
                showNinja = 10000101,
                fashionNinja = 13103801,
                extraShowInfo = ExtraShowInfo.dummy()
            )
        }
    }
}
