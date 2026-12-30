package game.player.character.progress

import encore.annotation.Encode
import encore.annotation.IntType
import encore.annotation.Type
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

class GetPromoteInfoHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ROLE_GET_PROMOTE_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(GetRolePromoteInfoResponse(), fanchant)
        )
    }
}

@Serializable
data class GetRolePromoteInfoResponse(
    val ret: RetInfo = RetInfo(),
    // client will ignore if this is -1
    @IntType(Type.SIGNED) val remainStar: Int = -1,
    @IntType(Type.SIGNED) val prevStart: Int = -1,
    @Encode(Mode.NEVER) val attrInfo: PromoteAttrInfo? = null
)
