package game.player.ninja.tactics

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

// for some reason, this request is same as TACTIC_QUERY_INFO handled by [TacticQueryInfoHandler]
class WolfTacticGetInfoHandler: FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_WOLF_TACTIC_GET_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(GetTacticInfoResponse(), fanchant)
        )
    }
}
