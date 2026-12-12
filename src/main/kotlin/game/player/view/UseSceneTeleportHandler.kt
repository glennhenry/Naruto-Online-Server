package game.player.view

import encore.definition.GameReference
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.character.PlayerVipLevel
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

/**
 * Free teleport times granted to every player.
 * The client disables the world map teleport button when both
 * vipFreeTimes and teleportItemCount are zero.
 */
const val TELEPORT_FREE_TIMES = 99

/**
 * Handles the world map instant teleport button (ProtocolCmd.USE_SCENE_TELEPORT).
 *
 * The client sends the destination scene id and expects the arrival
 * location (scene, x, y, face) so it can perform the scene change
 * locally through ChangeSceneCommand.
 */
@OptIn(ExperimentalSerializationApi::class)
class UseSceneTeleportHandler : FanchantHandler<NarutoFanchant<UseSceneTeleportRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.USE_SCENE_TELEPORT)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<UseSceneTeleportRequest>>) = with(ctx) {
        val destSceneId = fanchant.payload.destSceneId
        val currentScene = connection.get(PlayerScene.CONNECTION_KEY) as? PlayerScene
        val arrival = GameReference.get<ScenePortal>().arrivalPointIn(destSceneId)
        val result = if (currentScene != null && arrival != null) {
            connection.put(PlayerScene.CONNECTION_KEY, currentScene.copy(id = destSceneId))
            UseSceneTeleportResponse(
                retInfo = RetInfo(0, ""),
                location = TeleportLocation(
                    scene = destSceneId,
                    x = arrival.x.toInt(),
                    y = arrival.y.toInt(),
                    face = 0
                ),
                timesInfo = SceneTeleportTimesInfo(
                    vipLevel = PlayerVipLevel.PROTO_PLAYER_VIP_LEVEL_NONE,
                    vipFreeTimes = TELEPORT_FREE_TIMES,
                    teleportItemCount = 0
                )
            )
        } else {
            UseSceneTeleportResponse(retInfo = RetInfo(1, "Destino no disponible"))
        }
        connection.write(response(result, fanchant))
    }
}

@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class UseSceneTeleportRequest(
    @ProtoNumber(1) val destSceneId: Int = 0
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
private data class UseSceneTeleportResponse(
    @ProtoNumber(1) val retInfo: RetInfo,
    @ProtoNumber(2) @EncodeDefault(EncodeDefault.Mode.NEVER) val location: TeleportLocation? = null,
    @ProtoNumber(3) @EncodeDefault(EncodeDefault.Mode.NEVER) val timesInfo: SceneTeleportTimesInfo? = null
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class TeleportLocation(
    @ProtoNumber(1) val scene: Int,
    @ProtoNumber(2) val x: Int,
    @ProtoNumber(3) val y: Int,
    @ProtoNumber(4) val face: Int
)