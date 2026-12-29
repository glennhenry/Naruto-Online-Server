package game.expedition

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

// unknown what is expedition
class ExpeditionOpenUIHandler: FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_NEW_EXPEDITION_OPEN_UI)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                NewExpeditionOpenUiResponse(),
                fanchant
            )
        )
    }
}

@Serializable
data class NewExpeditionOpenUiResponse(
    val ret: RetInfo = RetInfo(),
    val difficultyInfoList: List<NewExpeditionDifficultyInfo> = emptyList()
)
