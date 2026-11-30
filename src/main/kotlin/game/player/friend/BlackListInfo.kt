package game.player.friend

import game.player.character.DiamondInfo
import game.player.character.PlayerVipLevel
import game.player.common.PlayerKey
import kotlinx.serialization.Serializable

@Serializable
data class BlackListInfo(
    val playerKey: PlayerKey,
    val name: String,
    val level: Int,
    val roleCategory: Int,
    val vipLevel: PlayerVipLevel,
    val diamondInfo: DiamondInfo?,
    val logoutTime: ULong,
    val combatPower: UInt,
) {
    companion object {
        fun dummy(): BlackListInfo {
            return BlackListInfo(
                playerKey = PlayerKey(1u, 1u, 1u),
                name = "FriendExample",
                level = 21,
                roleCategory = 1,
                vipLevel = PlayerVipLevel.PROTO_PLAYER_VIP_LEVEL_NONE,
                diamondInfo = null,
                logoutTime = 1000U,
                combatPower = 10_000u
            )
        }
    }
}
