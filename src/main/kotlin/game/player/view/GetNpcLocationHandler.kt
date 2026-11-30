package game.player.view

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi

@ExperimentalSerializationApi
class GetNpcLocationHandler: FanchantHandler<NarutoFanchant<GetNpcLocationResquest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_NPC_LOCATION)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetNpcLocationResquest>>) = with(ctx) {
        connection.write(
            response(
                payload = GetNpcLocationResponse(
                    ret = RetInfo(1, "No NPC"),
                    npcList = emptyList(),
                    sceneId = 2015003
                ), fanchant = fanchant
            )
        )
    }
}