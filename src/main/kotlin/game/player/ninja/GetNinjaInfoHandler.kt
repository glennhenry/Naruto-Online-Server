package game.player.ninja

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

// returns the individual details of ninja
class GetNinjaInfoHandler: FanchantHandler<NarutoFanchant<GetNinjaInfoRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ZONE_GET_NINJA_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetNinjaInfoRequest>>) = with(ctx) {
        connection.write(
            response(GetNinjaInfoResponse(), fanchant)
        )
    }
}

@Serializable
data class GetNinjaInfoRequest(
    val ninjaSequence: List<UInt> = emptyList()
)

@Serializable
data class GetNinjaInfoResponse(
    val ret: RetInfo = RetInfo(),
    val ninjaInfo: List<NinjaInfo> = emptyList(),
    val practiceTalisman: Int = 0,
)
