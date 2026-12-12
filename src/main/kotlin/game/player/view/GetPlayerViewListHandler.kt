package game.player.view

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi

@ExperimentalSerializationApi
class GetPlayerViewListHandler: FanchantHandler<NarutoFanchant<GetPlayerViewListRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_PLAYER_VIEW)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetPlayerViewListRequest>>) = with(ctx) {
        connection.write(
            response(GetPlayerViewListResponse(
                playerViewList = emptyList(),
                teamMoveList = emptyList(),
                selfTeam = null,
                sceneId = fanchant.payload.sceneId
            ),fanchant)
        )
    }
}
