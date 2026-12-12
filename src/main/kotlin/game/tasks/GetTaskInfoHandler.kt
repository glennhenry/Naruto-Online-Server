package game.tasks

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.register.CharacterStore
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

class GetTaskInfoHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.TASK_GET_ALL_TASK_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        val tasks = listOfNotNull(characters.inventory(connection)?.currentTask())
        connection.write(
            response(
                TaskInfoListResponse(
                    tasks = tasks,
                    taskCountInfo = TaskCountInfo.dummy()
                ), fanchant
            )
        )
    }
}
