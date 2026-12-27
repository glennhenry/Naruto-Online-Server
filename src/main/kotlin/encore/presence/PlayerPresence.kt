package encore.presence

import encore.network.transport.Connection
import encore.network.transport.ConnectionIdentity

/**
 * Represents the presence status of a player.
 *
 * @property connectionIdentity [Connection] identity of the player.
 * @property onlineSince The timestamp (in milliseconds since epoch)
 *                       when the player came online.
 * @property lastNetworkActivity The timestamp (in milliseconds since epoch)
 *                               of the player's most recent network activity.
 * @property peekStorage Callback to peek to the [Connection]'s internal storage
 *                       with [Connection.peekStorage] taking an `Int` for the limit.
 */
data class PlayerPresence(
    val connectionIdentity: ConnectionIdentity,
    val onlineSince: Long,
    @Volatile
    var lastNetworkActivity: Long,
    val peekStorage: (Int) -> List<Pair<String, Any>>
)
