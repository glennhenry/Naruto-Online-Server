package game.dungeon

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

class GetDungeonListHandler : FanchantHandler<NarutoFanchant<GetDungeonListHandler>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_DUNGEON_LIST)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetDungeonListHandler>>) = with(ctx) {
        connection.write(
            response(
                GetDungeonListResponse(
                    normalDungeonList = emptyList(),
                    eliteDungeonList = emptyList(),
                    teamDungeonHasRewardTimes = 1,
                    teamDungeonFriendRewardTimes = 1,
                    teamDungeonList = emptyList(),
                    foisonDungeonList = emptyList(),
                    treasureDungeonList = emptyList(),
                    newTreasureDungeonList = emptyList(),
                    infiniteIdolDungeonList = emptyList()
                ), fanchant
            )
        )
    }
}
