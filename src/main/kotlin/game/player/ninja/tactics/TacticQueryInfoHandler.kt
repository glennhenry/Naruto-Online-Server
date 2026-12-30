package game.player.ninja.tactics

import encore.annotation.IntType
import encore.annotation.Type
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.ninja.NinjaSourceType
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

// for some reason, this request is same as CMD_WOLF_TACTIC_GET_INFO handled by [WolfTacticGetInfoHandler]
class TacticQueryInfoHandler: FanchantHandler<NarutoFanchant<GetTacticInfoRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.TACTIC_QUERY_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetTacticInfoRequest>>) = with(ctx) {
        connection.write(
            response(GetTacticInfoResponse(), fanchant)
        )
    }
}

@Serializable
data class GetTacticInfoRequest(
    val ninjaSourceType: NinjaSourceType? = null
)

@Serializable
data class GetTacticInfoResponse(
    val ret: RetInfo = RetInfo(),
    @IntType(Type.SIGNED) val currentTacticIdx: Int = 0,
    val tacticList: List<TacticInfo> = emptyList()
)
