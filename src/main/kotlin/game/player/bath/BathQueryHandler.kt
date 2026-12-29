package game.player.bath

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

// Bath -> hot spring
// the request is only sent if player level > 39 - the unlock level of hot spring
class BathQueryHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ZONE_BATH_INFO_QUERY)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                BathInfoQueryResponse(),
                fanchant
            )
        )
    }
}

@Serializable
data class BathInfoQueryResponse(
    val ret: RetInfo = RetInfo(),
    val restSec: UInt = 0u,
    val strength: UInt = 0u,
    val restHelpBathTimes: UInt = 0u,
    val restBuyBathTimes: UInt = 0u,
    val roleCategory: UInt = 0u
)
