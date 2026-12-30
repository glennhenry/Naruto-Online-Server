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
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

/**
 * GetNinjaPackage handler is supposed to return the list of ninja the player has.
 * This depends on ninjaSourceType. For example:
 * - NINJA_SOURCE_TYPE_DEFAULT must return the 4-7 ninjas
 *   that is shown if you open the Character interface.
 * - Type like NINJA_SOURCE_TYPE_EXPEDITION return for specific system,
 *   survival trial.
 */
@ExperimentalSerializationApi
class GetNinjaPackageHandler : FanchantHandler<NarutoFanchant<GetNinjaPackageRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ZONE_GET_NINJA_PACKAGE)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetNinjaPackageRequest>>) = with(ctx) {
        connection.write(
            response(GetNinjaPackageResponse(), fanchant)
        )
    }
}

@ExperimentalSerializationApi
@Serializable
data class GetNinjaPackageRequest(
    val ninjaSourceType: NinjaSourceType,
    val offset: Int = 0,
    val length: Int = 0
)

@Serializable
data class GetNinjaPackageResponse(
    val ret: RetInfo = RetInfo(),
    @Encode(Mode.NEVER) val ninjaPackage: NinjaPackage? = null
)
