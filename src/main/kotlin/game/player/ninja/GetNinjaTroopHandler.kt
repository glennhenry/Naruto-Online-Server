package game.player.ninja

import encore.annotation.Encode
import encore.annotation.IntType
import encore.annotation.Type
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.formation.FormationInfo
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

// get ninja troop is request to get the ninja details of player.
// this is seen when opening the Ninja interface
class GetNinjaTroopHandler : FanchantHandler<NarutoFanchant<GetPlayerNinjaTroopRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.NINJA_GET_NINJA_TROOP)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetPlayerNinjaTroopRequest>>) = with(ctx) {
        connection.write(
            response(GetPlayerNinjaTroopResponse(), fanchant)
        )
    }
}

@Serializable
data class GetPlayerNinjaTroopRequest(
    @IntType(Type.SIGNED) val option: Int?
)

// response includes NinjaPackage (the currently used 4-7 player ninja details)
// NinjaStorage, in this case, only send the player owned ninjas
//               because the unowned ninja is only requested when opening the Train interface
// FormationInfo, the current running lineup
@Serializable
data class GetPlayerNinjaTroopResponse(
    val ret: RetInfo = RetInfo(),
    @Encode(Mode.NEVER) val ninjaPackage: NinjaPackage? = null,
    @Encode(Mode.NEVER) val ninjaStorage: NinjaStorage? = null,
    @Encode(Mode.NEVER) val formationInfo: FormationInfo? = null,
    @IntType(Type.SIGNED) val awakeNinjaCount: Int = 0,
    @ProtoNumber(7) @IntType(Type.SIGNED) val recruitNinjaCount: Int = 0,
    @ProtoNumber(8) @IntType(Type.SIGNED) val upgradeStarCount: Int = 0,
)
