package game.dungeon

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.items.REGISTRATION_TASK
import game.player.register.CharacterStore
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

class GetDungeonListHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<GetDungeonListRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_DUNGEON_LIST)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetDungeonListRequest>>) = with(ctx) {
        val type = fanchant.payload.type
        val includeStory = type == GetDungeonListType.PROTO_GET_DUNGEON_LIST_TYPE_ALL ||
            type == GetDungeonListType.PROTO_GET_DUNGEON_LIST_TYPE_NORMAL
        val history = characters.inventory(connection)?.completed.orEmpty()
        val story = if (includeStory && REGISTRATION_TASK.toUInt() in history) {
            listOf(NormalDungeonInfo(dungeonId = 2030u, needPower = 10u, openLevel = 3u, bestEvaluate = 0u))
        } else emptyList()
        connection.write(
            response(
                GetDungeonListResponse(
                    normalDungeonList = story,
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
