package encore.backstage.command.core

import encore.backstage.command.Command
import encore.backstage.command.types.Argument
import encore.backstage.command.types.ArgumentInputs
import encore.backstage.command.types.ArgumentType
import encore.backstage.command.types.CommandResult
import encore.time.TimeCenter
import encore.time.basicDateFormatter
import encore.utils.support.className
import game.core.context.ServerContext
import kotlin.time.Duration.Companion.milliseconds

/**
 * Get an online player information by its playerId.
 */
class GetOnlineCommand : Command {
    override val id: String = "get-online"
    override val name: String = "Get online"
    override val description: String = """
        Get the details of a particular online player by its playerId.
        Will also return the storage content of the player's connection for debugging purpose.

        Use ListOnlineCommand to get the list of online players and their playerId.
    """.trimIndent()
    override val arguments: List<Argument> = listOf(
        Argument("playerId", "Player ID", "Unique playerId of the player", ArgumentType.String),
        Argument("limit", "Limit", "Limit connection's storage query", ArgumentType.Int, 20)
    )

    override suspend fun execute(
        serverContext: ServerContext,
        args: ArgumentInputs
    ): CommandResult {
        val playerId = args.getString("playerId")
        val limit = args.getInt("limit")

        return CommandResult.Success(
            buildString {
                val presence = serverContext.subunits.presence.getPresence(playerId)
                if (presence != null) {
                    appendLine("playerId: ${presence.connectionIdentity.playerId}")
                    appendLine("username: ${presence.connectionIdentity.username}")
                    appendLine("remoteAddress: ${presence.connectionIdentity.remoteAddress}")
                    appendLine("onlineSince: ${basicDateFormatter.format(presence.onlineSince)} (${(TimeCenter.now() - presence.onlineSince).milliseconds.inWholeMinutes} minutes)")
                    appendLine("lastNetworkActivity: ${basicDateFormatter.format(presence.lastNetworkActivity)}")
                    appendLine()
                    appendLine("storage (with limit=$limit):")
                    presence.peekStorage(limit).forEachIndexed { idx, [key, value] ->
                        appendLine("${idx + 1})  key=$key, value=$value (class=${value.className()})")
                    }
                    appendLine()
                } else {
                    appendLine("playerId '$playerId' is either not found or not online.")
                }
            }
        )
    }
}
