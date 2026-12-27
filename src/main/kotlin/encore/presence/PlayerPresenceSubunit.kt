package encore.presence

import encore.fancam.Fancam
import encore.fancam.Tags
import encore.network.lifecycle.PlayerLifecycle
import encore.network.transport.Connection
import encore.network.transport.UndeterminedIdentity
import encore.subunit.Subunit
import encore.subunit.scope.ServerScope
import encore.time.TimeCenter
import game.core.mongo.collection.PlayerId
import java.util.concurrent.ConcurrentHashMap

/**
 * Server subunit for tracking players presence status by their
 * connection to the socket server.
 *
 * This is used for:
 * - Finding connection details like playerId or username.
 * - Tracking player's activity such as whether they are online or offline.
 * - Get the last active time of a player.
 * - Peek through player's connection internal storage.
 */
class PlayerPresenceSubunit : Subunit<ServerScope> {
    private val onlinePlayers = ConcurrentHashMap<String, PlayerPresence>()

    /**
     * Mark the [playerId] as online.
     *
     * Does nothing if:
     * - the player is already online
     * - `playerId` is equal to [UndeterminedIdentity]
     *
     * This isn't called manually anywhere, but within one of the
     * [PlayerLifecycle] hook to get access to the player's connection.
     *
     * @param playerId PlayerId
     * @param connection Player's connection.
     */
    fun markOnline(playerId: PlayerId, connection: Connection) {
        if (playerId == UndeterminedIdentity) {
            Fancam.warn { "markOnline: Undetermined identity won't be marked online" }
            return
        }
        val now = TimeCenter.now()
        onlinePlayers[playerId] = PlayerPresence(
            connectionIdentity = connection.identity,
            onlineSince = now,
            lastNetworkActivity = now,
            peekStorage = { connection.peekStorage(it) }
        )
        Fancam.trace(Tags.Presence) { "PlayerId $playerId is now online" }
    }

    /**
     * Mark the [playerId] as offline. Does nothing if the player is already offline.
     */
    fun markOffline(playerId: PlayerId) {
        onlinePlayers.remove(playerId)
        Fancam.trace(Tags.Presence) { "PlayerId $playerId is now offline" }
    }

    /**
     * Returns whether player with [playerId] is currently online.
     */
    fun isOnline(playerId: PlayerId): Boolean {
        return onlinePlayers.contains(playerId)
    }

    /**
     * Returns whether player with [playerId] is currently online.
     */
    fun isOffline(playerId: PlayerId): Boolean {
        return !onlinePlayers.contains(playerId)
    }

    /**
     * Update the last network activity of [playerId]. Does nothing if the player is not online.
     */
    fun updateLastActivity(playerId: PlayerId) {
        onlinePlayers[playerId]?.lastNetworkActivity = TimeCenter.now()
    }

    /**
     * Get the amount of online players currently.
     */
    fun getNumOnlinePlayers(): Int {
        return onlinePlayers.size
    }

    /**
     * Get all currently online players.
     */
    fun getAllPlayers(limit: Int = 20): List<PlayerPresence> {
        return onlinePlayers.values.take(limit)
    }

    /**
     * Get the [PlayerPresence] data for [playerId].
     * @return `null` if player is not online.
     */
    fun getPresence(playerId: PlayerId): PlayerPresence? {
        return onlinePlayers[playerId]
    }

    override suspend fun debut(scope: ServerScope): Result<Unit> = Result.success(Unit)
    override suspend fun disband(scope: ServerScope): Result<Unit> {
        onlinePlayers.clear()
        return Result.success(Unit)
    }
}
