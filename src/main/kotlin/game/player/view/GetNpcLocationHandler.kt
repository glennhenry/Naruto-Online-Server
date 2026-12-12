package game.player.view

import encore.definition.GameReference
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi

@ExperimentalSerializationApi
class GetNpcLocationHandler : FanchantHandler<NarutoFanchant<GetNpcLocationResquest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_NPC_LOCATION)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetNpcLocationResquest>>) = with(ctx) {
        val sceneId = fanchant.payload.sceneId
        val currentScene = connection.get(PlayerScene.CONNECTION_KEY) as? PlayerScene
        val portals = if (currentScene?.id == sceneId) {
            GameReference.get<ScenePortal>().availableIn(currentScene)
        } else {
            emptyList()
        }
        val npcList = portals.map { portal ->
            NpcLocation(
                id = portal.id,
                type = NpcType.NPC_TYPE_PORTAL,
                bornPoint = portal.position,
                status = NpcStatus.NPC_STATUES_APPEAR,
                npcRealId = portal.listId,
                isFight = false,
                path = emptyList(),
                speed = 0,
                cdTime = 0
            )
        }
        connection.write(
            response(
                payload = GetNpcLocationResponse(
                    npcList = npcList,
                    sceneId = sceneId
                ), fanchant = fanchant
            )
        )
    }
}
