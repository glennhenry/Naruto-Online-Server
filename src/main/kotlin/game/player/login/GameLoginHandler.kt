package game.player.login

import game.i18n.Messages

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.character.PlayerInfo
import game.player.register.CharacterStore
import game.player.view.PlayerScene
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@Serializable
private data class LoginFailure(val ret: RetInfo)

@OptIn(ExperimentalSerializationApi::class)
class GameLoginHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<GameLoginRequest>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.LOGIN)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<GameLoginRequest>>) = with(ctx) {
        val player = characters.find(fanchant)
        if (player == null) {
            connection.write(response(LoginFailure(RetInfo(-14001, Messages.CharacterRequired)), fanchant))
            return@with
        }
        connection.put(CharacterStore.SESSION_KEY, NarutoFanchant(fanchant.command, 0, fanchant.playerId, fanchant.role, fanchant.serverId, Unit))
        val login = createLogin(player)
        connection.put(PlayerScene.CONNECTION_KEY, PlayerScene(login.scene.toInt(), login.player.level))
        connection.write(
            response(login, fanchant)
        )
    }

    // playerinfo is requested here, but only some are used
    // some others are used in GetPlayerInfoRequest
    fun createLogin(player: PlayerInfo): GameLoginResponse {
        return GameLoginResponse(
            channel = 1u,
            scene = 2015003u, // North Konoha
            player = player,
            from = 1u,
            secondaryPasswordInfo = SecondaryPasswordInfo(
                status = SecondaryPasswordStatus.PROTO_SECONDARY_PASSWORD_STATUS_NONE,
                remaindForgetTime = 1_000_000u,
                canTryTimes = 5
            ),
            isMergedServer = false,
            hideZoneId = 0,
            canPvp = 0,
            isInnerQq = false,
            guildBeastOpenFlag = false,
            recordWhiteList = false,
            baojuOpenFlag = false,
            inheritFlag = false,
            openDays = 10,
            gmtOffset = 0
        )
    }
}
