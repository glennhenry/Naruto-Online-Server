package game.player.view

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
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
 * Scene the HUD "gohome" button (Konoha logo) sends the player to:
 * Konoha Sur (2015002 per SceneCFG.xml).
 */
internal const val GOHOME_SCENE_ID = 2015002

/**
 * Fixed arrival point for the gohome button. The client displays position
 * divided by 10 (LocationView.updateText), so these values show up in the
 * HUD as "Konoha Sur (166,139)".
 */
internal const val GOHOME_X = 1660
internal const val GOHOME_Y = 1390

/**
 * Handles the HUD main button with the Konoha logo (ProtocolCmd.PLAYER_GOHOME).
 *
 * The client sends an empty request (ProtoPlayerHearthStoneRequest) and
 * expects the arrival location (scene, x, y, face) so it can perform the
 * scene change locally through ChangeSceneCommand.
 */
@OptIn(ExperimentalSerializationApi::class)
class GohomeHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.PLAYER_GOHOME)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        val currentScene = connection.get(PlayerScene.CONNECTION_KEY) as? PlayerScene
        val result = if (currentScene != null) {
            connection.put(PlayerScene.CONNECTION_KEY, currentScene.copy(id = GOHOME_SCENE_ID))
            GohomeResponse(
                ret = RetInfo(0, ""),
                location = GohomeLocation(
                    scene = GOHOME_SCENE_ID,
                    x = GOHOME_X,
                    y = GOHOME_Y,
                    face = 0
                )
            )
        } else {
            GohomeResponse(ret = RetInfo(1, "No se pudo regresar a Konoha"))
        }
        connection.write(response(result, fanchant))
    }
}

@OptIn(ExperimentalSerializationApi::class)
@Serializable
private data class GohomeResponse(
    @ProtoNumber(1) val ret: RetInfo,
    @ProtoNumber(2) @EncodeDefault(EncodeDefault.Mode.NEVER) val location: GohomeLocation? = null
)

/**
 * Arrival location returned to the client (ProtoLocationInfo equivalent).
 * Field numbers match the client's `serverProto.inc.ProtoLocationInfo`.
 */
@OptIn(ExperimentalSerializationApi::class)
@Serializable
private data class GohomeLocation(
    @ProtoNumber(1) val scene: Int,
    @ProtoNumber(2) val x: Int,
    @ProtoNumber(3) val y: Int,
    @ProtoNumber(4) val face: Int
)