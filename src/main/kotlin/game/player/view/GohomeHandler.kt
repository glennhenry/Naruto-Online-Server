package game.player.view

import encore.annotation.Encode
import encore.annotation.Mode
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.i18n.Messages
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

/**
 * Scene the HUD "gohome" button (Konoha logo) sends the player to:
 * Konoha Sur (2015002 per SceneCFG.xml).
 */
const val GOHOME_SCENE_ID = 2015002

/**
 * Fixed arrival point for the gohome button. The client displays position
 * divided by 10 (LocationView.updateText), so these values show up in the
 * HUD as "Konoha Sur (166,139)".
 */
const val GOHOME_X = 1660
const val GOHOME_Y = 1390

/**
 * Handles the HUD main button with the Konoha logo (ProtocolCmd.PLAYER_GOHOME).
 *
 * The client sends an empty request (ProtoPlayerHearthStoneRequest) and
 * expects the arrival location (scene, x, y, face) so it can perform the
 * scene change locally through ChangeSceneCommand.
 */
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
            GohomeResponse(ret = RetInfo(1, Messages.CannotReturnKonoha))
        }
        connection.write(response(result, fanchant))
    }
}

@Serializable
private data class GohomeResponse(
    val ret: RetInfo = RetInfo(),
    @Encode(Mode.NEVER) val location: GohomeLocation? = null
)

/**
 * Arrival location returned to the client (ProtoLocationInfo equivalent).
 * Field numbers match the client's `serverProto.inc.ProtoLocationInfo`.
 */
@Serializable
private data class GohomeLocation(
    val scene: Int = 0,
    val x: Int = 0,
    val y: Int = 0,
    val face: Int = 0
)