package game.player.formation

import encore.annotation.Encode
import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

class ChooseFormationHandler : FanchantHandler<NarutoFanchant<ChooseFormationRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CHOOSE_FORMATION)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<ChooseFormationRequest>>) = with(ctx) {
        connection.write(
            response(
                ChooseFormationResponse(
                    formation = FormationInfo(currentFlag = true),
                    currentFormationIndex = 0,
                    formationName = listOf("Example")
                ), fanchant
            )
        )
    }
}

@Serializable
data class ChooseFormationRequest(
    val formationId: FormationType
)

@Serializable
data class ChooseFormationResponse(
    val ret: RetInfo = RetInfo(),
    @Encode(Mode.NEVER) val formation: FormationInfo? = null,
    val currentFormationIndex: Int = 0,
    val formationName: List<String> = emptyList()
)
