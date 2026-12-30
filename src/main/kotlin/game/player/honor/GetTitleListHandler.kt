package game.player.honor

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

class GetTitleListHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_TITLE_GET_TITLE_LIST)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(GetTitleListResponse(), fanchant)
        )
    }
}

@Serializable
data class GetTitleListResponse(
    val ret: RetInfo = RetInfo(),
    val chosedTitleId: UInt = 0u,
    val ownedTitleList: List<UInt> = emptyList(),
    val unOwnedTitleList: List<UInt> = emptyList()
)
