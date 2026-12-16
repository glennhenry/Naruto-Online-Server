package game.protocol

import encore.fancam.Fancam
import encore.network.transport.Connection
import encore.network.transport.UndeterminedIdentity
import game.core.mongo.collection.PlayerId
import game.player.common.PlayerKey
import game.startup.login.LoginHandler

/**
 * Since Naruto Online allows to play in multiple servers at a time,
 * `playerId` is concatenated with `serverId` (`/`) to be used as
 * unique identification key.
 */
fun playerIdKey(playerId: PlayerId, serverId: Int): String {
    return "$playerId/$serverId"
}

/**
 * Since Naruto Online allows to play in multiple servers at a time,
 * `playerId` is concatenated with `serverId` (`/`) to be used as
 * unique identification key.
 */
fun playerIdKey(playerId: Int, serverId: Int): String {
    return "$playerId/$serverId"
}

/**
 * Get `playerId` from a concatenated `playerIdKey`.
 */
fun getPlayerIdFromKey(key: String): Int {
    if (key == UndeterminedIdentity) return -1
    return key.split("/").first().toInt()
}

/**
 * Get `serverId` from a concatenated `playerIdKey`.
 */
fun getServerIdFromKey(key: String): Int {
    if (key == UndeterminedIdentity) return -1
    return key.split("/").last().toInt()
}

/**
 * Connection storage key to store [PlayerKey].
 */
const val ConnectionPlayerKey = "playerkey"

/**
 * Get `playerIdKey` from player connection (i.e., "playerId/serverId").
 *
 * This utilizes the stored [PlayerKey] inside connection that is only
 * available after PT_LOGIN in [LoginHandler].
 *
 * @return Pair of [PlayerId] and `serverId`.
 */
fun Connection.getPlayerIdKey(): Pair<PlayerId, Int>? {
    (get(ConnectionPlayerKey) as? PlayerKey)?.let {
        return it.uin.toString() to it.svrId.toInt()
    }
    Fancam.warn {
        "getPlayerIdKey fail because ConnectionPlayerKey " +
                "is missing from Connection: ${this.identity}"
    }
    return null
}
