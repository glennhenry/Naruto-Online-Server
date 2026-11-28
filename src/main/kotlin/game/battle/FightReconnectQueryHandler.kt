package game.battle

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response

class FightReconnectQueryHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_FIGHT_RECONNECT_QUERY)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                FightReconnectResponse(
                    ret = RetInfo(-8037, ""),
                    crossSvrInfo = null,
                    isInGvgWatch = false,
                    isMixGvg = false,
                    isTowerOfWorlds = false
                ), fanchant
            )
        )
    }
}
