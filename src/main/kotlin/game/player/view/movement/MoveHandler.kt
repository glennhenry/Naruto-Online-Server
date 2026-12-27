package game.player.view.movement

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.common.Point
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
class MoveHandler : FanchantHandler<NarutoFanchant<PlayerMoveRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.REQ_MOVE_TO)

    // TODO track movement and broadcast for multiplayer
    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<PlayerMoveRequest>>) = with(ctx) {
        connection.write(
            response(
                PlayerMoveResponse(),
                fanchant
            )
        )
    }
}

@ExperimentalSerializationApi
@Serializable
data class PlayerMoveRequest(
    @ProtoNumber(2) val points: List<Point>
)

@Serializable
data class PlayerMoveResponse(val ret: RetInfo = RetInfo())
