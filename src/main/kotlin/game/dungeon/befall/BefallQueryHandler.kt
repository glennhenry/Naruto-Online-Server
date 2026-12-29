package game.dungeon.befall

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

// befall is strong approaching!
@ExperimentalSerializationApi
class BefallQueryHandler: FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.BEFALL_DUNGEON_QUERY_INFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                GetBefallDungeonListResponse(),
                fanchant
            )
        )
    }
}

@ExperimentalSerializationApi
@Serializable
data class GetBefallDungeonListResponse(
    val ret: RetInfo = RetInfo(),
    // client only read the first element
    // that could be because there is only one variant of SA per 2 weeks
    val befallDungeonList: List<BefallDungeonInfo> = emptyList()
)
