package game.tasks

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.register.CharacterStore
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

class GetCompleteTaskIdListHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.TASK_GET_HISTORY)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                GetCompleteTaskIdListResponse(
                    id = characters.inventory(connection)?.completed.orEmpty()
                ), fanchant
            )
        )
    }
}
