package game.others

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

// HudPlugin.swf -> MainUIExecuter.as made PING request
// it measures the time taken for ping response to be received.
// and updates the network indicator top left
class PingHandler: FanchantHandler<NarutoFanchant<Pong>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_PING)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<Pong>>) = with(ctx) {
        connection.write(response(Ping(), fanchant))
    }
}

@Serializable
data class Pong(val sendTime: Long, val roundTripTime: Long)

@Serializable
data class Ping(val ret: RetInfo = RetInfo())
