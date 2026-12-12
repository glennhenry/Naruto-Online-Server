package game.player.register

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response

class RegisterHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<RegisterRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_REGISTER_ROLE)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<RegisterRequest>>) = with(ctx) {
        val result = characters.register(fanchant)
        connection.write(response(RegisterResponse(result), fanchant))
    }
}
