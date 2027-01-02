package game.player.ninja

import encore.annotation.Encode
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

// get ninja storage returns a list of ninja in the game in batch
// this is typically requested when opening the Ninja interface (owned ninjas)
// and subsequently the Train interface for unowned ninjas
class GetNinjaStorageHandler: FanchantHandler<NarutoFanchant<GetNinjaStorageRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ZONE_GET_NINJA_STORAGE)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetNinjaStorageRequest>>) = with(ctx) {
        connection.write(
            response(GetNinjaStorageResponse(), fanchant)
        )
    }
}

@Serializable
data class GetNinjaStorageRequest(
    val ninjaSourceType: NinjaSourceType?,
    val offset: Int?,
    val length: Int?
)

@Serializable
data class GetNinjaStorageResponse(
    val retInfo: RetInfo = RetInfo(),
    @Encode(Mode.NEVER) val ninjaStorage: NinjaStorage? = null
)
