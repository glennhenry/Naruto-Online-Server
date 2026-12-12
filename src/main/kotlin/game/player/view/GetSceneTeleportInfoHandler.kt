package game.player.view

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.character.PlayerVipLevel
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@OptIn(ExperimentalSerializationApi::class)
class GetSceneTeleportInfoHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_SCENE_TELEPORT_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        val info = GetSceneTeleportInfoResponse(
            retInfo = RetInfo(0, ""),
            timesInfo = SceneTeleportTimesInfo(
                vipLevel = PlayerVipLevel.PROTO_PLAYER_VIP_LEVEL_NONE,
                vipFreeTimes = TELEPORT_FREE_TIMES,
                teleportItemCount = 0
            )
        )
        connection.write(response(info, fanchant))
    }
}

@OptIn(ExperimentalSerializationApi::class)
@Serializable
private data class GetSceneTeleportInfoResponse(
    @ProtoNumber(1) val retInfo: RetInfo,
    @ProtoNumber(2) val timesInfo: SceneTeleportTimesInfo
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
internal data class SceneTeleportTimesInfo(
    @ProtoNumber(1) val vipLevel: PlayerVipLevel,
    @ProtoNumber(2) val vipFreeTimes: Int,
    @ProtoNumber(3) val teleportItemCount: Int
)
