package game.items

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.character.HudIcon
import game.player.character.HudMenu
import game.player.register.CharacterStore
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.response
import kotlinx.serialization.ExperimentalSerializationApi

fun characterMenu(ninjasUnlocked: Boolean): HudMenu {
    val icons = buildList {
        add(HudIcon(type = 1, status = 0, openLevel = 1))
        if (ninjasUnlocked) add(HudIcon(type = 2, status = 0, openLevel = 3))
    }
    return HudMenu(type = 1, hudList = icons)
}

class GetItemListHandler(private val characters: CharacterStore) : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.GET_ITEM_LIST)

    // response can be ProtoGetBagListRsp (from GET_ITEM_LIST)
    // or ProtoBagChangeNotify
    @OptIn(ExperimentalSerializationApi::class)
    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        val inventory = characters.inventory(connection)
        // Item flight animations target HUD_CREW. Install the anchor before the first reward.
        if (connection.get("crewMenuSent") != true) {
            val menu = characterMenu(inventory?.completed?.contains(REGISTRATION_TASK.toUInt()) == true)
            connection.write(response(menu, fanchant.copy(command = ProtocolCmd.CMD_ZONE_HUD_OPEN, serial = 0)))
            connection.put("crewMenuSent", true)
        }
        // must response non-null values
        // sending error != sending empty inventory
        connection.write(
            response(
                GetBagListResponse(
                    bagInfo = inventory?.bag() ?: BagInfo.dummy(),
                    typeList = GetBagListType.PROTO_GET_BAG_LIST_TYPE_ALL
                ), fanchant
            )
        )
    }
}
