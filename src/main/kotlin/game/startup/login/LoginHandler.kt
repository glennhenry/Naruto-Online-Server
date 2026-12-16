package game.startup.login

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.core.context.ServerContext
import game.player.common.PlayerKey
import game.protocol.ConnectionPlayerKey
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.playerIdKey
import game.protocol.response.response

/**
 * Handles [LoginRequest] message.
 */
class LoginHandler(private val serverContext: ServerContext) : FanchantHandler<NarutoFanchant<LoginRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.PT_LOGIN)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<LoginRequest>>) = with(ctx) {
        connection.write(
            response(
                // timestamp from this response isn't used
                // so just response anything valid
                payload = LoginResponse(timestamp = 1u),
                fanchant = fanchant,
                encrypt = false
            )
        )

        // TODO consult accountrepository to retrieve username
        connection.updateIdentity(
            playerId = playerIdKey(fanchant.playerId, fanchant.serverId),
            username = "noname"
        )
        connection.put(
            ConnectionPlayerKey,
            PlayerKey.fromInt(fanchant.playerId, fanchant.serverId, fanchant.role)
        )

        serverContext.playerLifecycleHandler.onIdentified(serverContext, connection)
    }
}
