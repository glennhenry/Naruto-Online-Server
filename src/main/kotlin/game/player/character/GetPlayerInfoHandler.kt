package game.player.character

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.register.CharacterStore
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi

@ExperimentalSerializationApi
class GetPlayerInfoHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<GetPlayerInfoRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_USER_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GetPlayerInfoRequest>>) = with(ctx) {
        val player = characters.session(connection)?.let { characters.find(it) } ?: return@with
        connection.write(
            response(GetPlayerInfoResponse(player = player), fanchant)
        )
        connection.write(
            response(
                ProgressUpdate(0, player.level, player.money, player.exp),
                fanchant.copy(command = ProtocolCmd.UPDATE_SELF_INFO, serial = 0)
            )
        )
    }
}
