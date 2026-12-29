package game.activities.signIn

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import encore.time.TimeCenter
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

class SignInGetInfoHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.SIGNIN_GET_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                SignInQueryResponse(
                    signInData = SignInData(
                        totalMonthSignCount = 0u,
                        curTime = (TimeCenter.now() / 1000).toUInt(),
                        monthSignStatus = List(31) { 3u },
                        packageBoxes = emptyList()
                    )
                ), fanchant
            )
        )
    }
}

@Serializable
data class SignInQueryResponse(
    val ret: RetInfo = RetInfo(),
    val signInData: SignInData
)
