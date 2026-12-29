package game.ninjaExam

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

class GetExamInfoHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_EXAM_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                GetNinjaExamInfoResponse(examinfo = NinjaExamInfo()), fanchant
            )
        )
    }
}

@Serializable
data class GetNinjaExamInfoResponse(
    val ret: RetInfo = RetInfo(),
    val examinfo: NinjaExamInfo,
    val stageItemInfo: List<ExamStageItemInfo> = emptyList(),
    @Encode(Mode.NEVER) val currItemInfo: ExamStageItemInfo? = null,
    val examTeamOpenFlag: Boolean = false,
)
