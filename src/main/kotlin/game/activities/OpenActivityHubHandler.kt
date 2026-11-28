package game.activities

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

class OpenActivityHubHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ACTIVITY_HUB_OPEN)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                OpenActivityHubResponse(
                    // listOf(ActivityHubNodeInfo.dummy(1, 2101))
                    todayActivityList = emptyList(),
                    otherActivityList = emptyList(),
                    activePoint = 0,
                    storeInfo = DailyItemStore(listOf(DailyItem.dummy()))
                ), fanchant
            )
        )
    }
}
