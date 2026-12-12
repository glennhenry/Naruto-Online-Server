package game.player.view

import encore.definition.GameReference
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.i18n.Messages
import game.player.common.Point
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

private const val PORTAL_CHANGE_TYPE = 1u

class ChangeSceneHandler : FanchantHandler<NarutoFanchant<ChangeSceneRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CHANGE_SCENE)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<ChangeSceneRequest>>) = with(ctx) {
        val request = fanchant.payload
        val currentScene = connection.get(PlayerScene.CONNECTION_KEY) as? PlayerScene
        val portal = currentScene?.takeIf { request.changeSceneType == PORTAL_CHANGE_TYPE }
            ?.let { GameReference.get<ScenePortal>().availableIn(it).find { portal -> portal.id == request.portalId } }
        val result = if (currentScene != null && portal != null) {
            connection.put(PlayerScene.CONNECTION_KEY, currentScene.copy(id = portal.destinationSceneId))
            ChangeSceneResponse(RetInfo(0, ""), portal.destinationSceneId, portal.destination)
        } else {
            ChangeSceneResponse(RetInfo(1, Messages.PortalDisabled))
        }
        connection.write(response(result, fanchant))
    }
}

@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class ChangeSceneRequest(
    @ProtoNumber(1) val changeSceneType: UInt = 0u,
    @ProtoNumber(2) val portalId: UInt = 0u
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class ChangeSceneResponse(
    @ProtoNumber(1) val ret: RetInfo,
    @ProtoNumber(2) val sceneId: Int = 0,
    @ProtoNumber(3) @EncodeDefault(EncodeDefault.Mode.NEVER) val bornPoint: Point? = null
)
