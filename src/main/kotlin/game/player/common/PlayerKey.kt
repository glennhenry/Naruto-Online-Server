package game.player.common

import kotlinx.serialization.Serializable

@Serializable
data class PlayerKey(
    val uin: UInt,
    val roleId: UInt,
    val svrId: UInt
) {
    companion object {
        fun fromInt(playerId: Int, serverId: Int, roleId: Int): PlayerKey {
            return PlayerKey(
                uin = playerId.toUInt(),
                roleId = roleId.toUInt(),
                svrId = serverId.toUInt()
            )
        }
    }
}
