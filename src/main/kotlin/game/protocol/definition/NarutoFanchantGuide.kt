package game.protocol.definition

import encore.fancam.Fancam
import encore.network.fanchant.Fanchant
import encore.network.fanchant.guide.DecodeResult
import encore.network.fanchant.guide.FanchantGuide
import encore.serialization.Protobuf
import encore.utils.startsWithBytes
import game.dungeon.GetDungeonListRequest
import game.gdpr.GetRoleRequest
import game.others.Pong
import game.player.character.GetPlayerInfoRequest
import game.player.formation.ChooseFormationRequest
import game.player.login.GameLoginRequest
import game.player.ninja.GetNinjaInfoRequest
import game.player.ninja.GetNinjaPackageRequest
import game.player.ninja.GetNinjaStorageRequest
import game.player.ninja.GetPlayerNinjaTroopRequest
import game.player.ninja.tactics.GetTacticInfoRequest
import game.player.register.RecommendRoleNameRequest
import game.player.register.RegisterRequest
import game.player.view.ChangeSceneRequest
import game.player.view.GetNpcLocationResquest
import game.player.view.GetPlayerViewListRequest
import game.player.view.UseSceneTeleportRequest
import game.player.view.movement.PlayerMoveRequest
import game.startup.login.LoginRequest
import game.telemetry.ReportLog
import kotlinx.serialization.ExperimentalSerializationApi
import java.io.DataInputStream

/**
 * Decode Naruto Online messages and materialize it into
 * [NarutoFanchant] with one of the payload message in [materialize].
 * If the payload is not recognized, it fallbacks to [FallbackNarutoFanchant].
 */
class NarutoFanchantGuide : FanchantGuide<SocketProtocol> {
    override fun verify(data: ByteArray): Boolean {
        // packet always starts with magic number 2305
        return data.startsWithBytes(byteArrayOf(0x09, 0x01))
    }

    override fun tryDecode(data: ByteArray): DecodeResult<SocketProtocol> {
        val input = DataInputStream(data.inputStream())
        input.readShort() // magic 2305
        val bytesLen = input.readInt()
        // client writes as UInt, and there is commandId above 2,1 billion
        val commandId = input.readInt()
        val index = input.readInt()
        input.readInt() // 1
        input.readDouble() // 0
        val selfuin = input.readInt()
        val selfRole = input.readShort()
        val serId = input.readShort()
        input.readInt() // 0
        val bytes = input.readNBytes(bytesLen)

        return DecodeResult.Success(
            SocketProtocol(
                commandId = commandId.toUInt(),
                index = index,
                uin = selfuin,
                role = selfRole.toInt(),
                serverId = serId.toInt(),
                bytes = bytes
            )
        )
    }

    @ExperimentalSerializationApi
    override fun materialize(decoded: SocketProtocol): Fanchant {
        val bytes = if (decoded.commandId == ProtocolCmd.PT_LOGIN.id ||
            decoded.commandId == ProtocolCmd.CMD_GETENCRYPT_LIST.id
        ) {
            decoded.bytes
        } else {
            // encryption disabled
            // TeaCipher().decrypt(decoded.bytes)
            decoded.bytes
        }

        val command = ProtocolCmd.fromId(decoded.commandId)

        // map each opcode to protobuf decoding a certain payload class
        // add more here...
        // (and dont forget to create a handler afterward, so it will be routed there)
        val payload = when (command) {
            ProtocolCmd.PT_LOGIN -> Protobuf.decode<LoginRequest>(bytes)
            ProtocolCmd.CMD_GETENCRYPT_LIST -> null
            ProtocolCmd.SYS_REPORT -> Protobuf.decode<ReportLog>(bytes)
            ProtocolCmd.REPORT_GDPR_CHECK -> null
            ProtocolCmd.CMD_GET_ROLE -> Protobuf.decode<GetRoleRequest>(bytes)
            ProtocolCmd.CMD_RECOMMEND_NAME -> Protobuf.decode<RecommendRoleNameRequest>(bytes)
            ProtocolCmd.CMD_REGISTER_ROLE -> Protobuf.decode<RegisterRequest>(bytes)
            ProtocolCmd.CMD_HONOR_GET_SETTING -> null
            ProtocolCmd.HELLO_PACKAGE -> null
            ProtocolCmd.LOGIN -> Protobuf.decode<GameLoginRequest>(bytes)
            ProtocolCmd.GET_USER_INFO -> Protobuf.decode<GetPlayerInfoRequest>(bytes)
            ProtocolCmd.CMD_ACTIVITY_WISHING_LIGHT_QUERY -> null
            ProtocolCmd.CMD_ACTIVITY_HUB_GET_MAIN_UI -> null
            ProtocolCmd.CMD_ACTIVITY_HUB_OPEN -> null
            ProtocolCmd.GET_ITEM_LIST -> null
            ProtocolCmd.VIP_GET_VIP_DETAIL -> null
            ProtocolCmd.GET_WIPE_OUT_STATE -> null
            ProtocolCmd.TASK_GET_ALL_TASK_INFO -> null
            ProtocolCmd.GET_DAY_ACTIVITY_INFO -> null
            ProtocolCmd.GET_FRIEND_LIST -> null
            ProtocolCmd.CMD_PING -> Protobuf.decode<Pong>(bytes)
            ProtocolCmd.GET_PLAYER_VIEW -> Protobuf.decode<GetPlayerViewListRequest>(bytes)
            ProtocolCmd.GET_NPC_LOCATION -> Protobuf.decode<GetNpcLocationResquest>(bytes)
            ProtocolCmd.CHANGE_SCENE -> Protobuf.decode<ChangeSceneRequest>(bytes)
            ProtocolCmd.GET_SCENE_TELEPORT_INFO -> null
            ProtocolCmd.USE_SCENE_TELEPORT -> Protobuf.decode<UseSceneTeleportRequest>(bytes)
            ProtocolCmd.PLAYER_GOHOME -> null
            ProtocolCmd.TASK_GET_HISTORY -> null
            ProtocolCmd.CMD_FIGHT_RECONNECT_QUERY -> null
            ProtocolCmd.GET_DUNGEON_LIST -> Protobuf.decode<GetDungeonListRequest>(bytes)
            ProtocolCmd.CMD_FRIEND_GET_BLACK_LIST -> null
            ProtocolCmd.REQ_MOVE_TO -> Protobuf.decode<PlayerMoveRequest>(bytes)
            ProtocolCmd.CMD_ZONE_BATH_INFO_QUERY -> null
            ProtocolCmd.SIGNIN_GET_INFO -> null
            ProtocolCmd.BEFALL_DUNGEON_QUERY_INFO -> null
            ProtocolCmd.CMD_NEW_EXPEDITION_OPEN_UI -> null
            ProtocolCmd.GET_EXAM_INFO -> null
            ProtocolCmd.CMD_ZONE_GET_NINJA_PACKAGE -> Protobuf.decode<GetNinjaPackageRequest>(bytes)
            ProtocolCmd.CMD_TITLE_GET_TITLE_LIST -> null
            ProtocolCmd.CMD_ROLE_GET_PROMOTE_INFO -> null
            ProtocolCmd.CHOOSE_FORMATION -> Protobuf.decode<ChooseFormationRequest>(bytes)
            ProtocolCmd.TACTIC_QUERY_INFO -> Protobuf.decode<GetTacticInfoRequest>(bytes)
            ProtocolCmd.CMD_WOLF_TACTIC_GET_INFO -> Protobuf.decode<GetTacticInfoRequest>(bytes)
            ProtocolCmd.NINJA_GET_NINJA_TROOP -> Protobuf.decode<GetPlayerNinjaTroopRequest>(bytes)
            ProtocolCmd.CMD_ZONE_GET_NINJA_STORAGE -> Protobuf.decode<GetNinjaStorageRequest>(bytes)
            ProtocolCmd.CMD_ZONE_GET_NINJA_INFO -> Protobuf.decode<GetNinjaInfoRequest>(bytes)
            else -> {
                Fancam.warn {
                    "Discovered unrecognized commandId: '${decoded.commandId}'"
                }
                return FallbackNarutoFanchant(decoded)
            }
        }

        return NarutoFanchant(
            command = command,
            serial = decoded.index,
            playerId = decoded.uin,
            role = decoded.role,
            serverId = decoded.serverId,
            payload = payload
        )
    }
}
