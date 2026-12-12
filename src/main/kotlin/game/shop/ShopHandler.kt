@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)

package game.shop

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.RetInfo
import game.protocol.response.response
import kotlinx.serialization.Serializable

// ProtoStoreItemInfo fields 1..6. pageSign: 1=items, 2=equipment enhancement.
// IDs come from CommonItemCFG/GemItemCFG; prices and ordering were observed
// on the official store. Names, icons and descriptions remain client-owned.
@Serializable
data class StoreItem(
    val id: UInt,
    val cashPrice: UInt,
    val goldPrice: UInt,
    val memberPrice: UInt,
    val pageSign: UInt,
    val seq: UInt
)

@Serializable
private data class StoreResponse(
    val ret: RetInfo,
    val itemInfo: List<StoreItem>,
    val limitButtonState: Int
)

val storeCatalog = listOf(
    StoreItem(40701201u, 15u, 15u, 15u, 2u, 1u),
    StoreItem(40702201u, 15u, 15u, 15u, 2u, 2u),
    StoreItem(40703201u, 12u, 12u, 12u, 2u, 3u),
    StoreItem(40704201u, 15u, 15u, 15u, 2u, 4u),
    StoreItem(40705201u, 12u, 12u, 12u, 2u, 5u),
    StoreItem(40701401u, 135u, 135u, 135u, 2u, 6u),
    StoreItem(40702401u, 135u, 135u, 135u, 2u, 7u),
    StoreItem(40703401u, 108u, 108u, 108u, 2u, 8u),
    StoreItem(40704401u, 135u, 135u, 135u, 2u, 9u),
    StoreItem(40705401u, 108u, 108u, 108u, 2u, 10u),
    StoreItem(10800005u, 125u, 125u, 125u, 1u, 1u),
    StoreItem(10830001u, 63u, 63u, 63u, 1u, 2u),
    StoreItem(12300008u, 13u, 13u, 13u, 1u, 3u),
    StoreItem(12300009u, 25u, 25u, 25u, 1u, 4u),
    StoreItem(12300010u, 38u, 38u, 38u, 1u, 5u),
    StoreItem(12300011u, 63u, 63u, 63u, 1u, 6u),
    StoreItem(12300006u, 13u, 13u, 13u, 1u, 7u),
    StoreItem(12300007u, 19u, 19u, 19u, 1u, 8u),
    StoreItem(10190259u, 20u, 20u, 20u, 1u, 9u),
    StoreItem(10190260u, 38u, 38u, 38u, 1u, 10u),
    StoreItem(10600599u, 50u, 50u, 50u, 1u, 11u),
    StoreItem(10800041u, 13u, 13u, 13u, 1u, 12u),
    StoreItem(10800042u, 38u, 38u, 38u, 1u, 13u),
    StoreItem(10800043u, 63u, 63u, 63u, 1u, 14u),
    StoreItem(10800044u, 13u, 13u, 13u, 1u, 15u),
    StoreItem(10800045u, 38u, 38u, 38u, 1u, 16u),
    StoreItem(10800046u, 63u, 63u, 63u, 1u, 17u),
    StoreItem(10190070u, 125u, 125u, 125u, 1u, 18u),
    StoreItem(10190189u, 10u, 10u, 10u, 1u, 19u),
    StoreItem(10810001u, 63u, 63u, 63u, 1u, 20u),
    StoreItem(13500001u, 1225u, 1225u, 1225u, 1u, 21u),
    StoreItem(12600001u, 375u, 375u, 375u, 1u, 22u),
    StoreItem(10200011u, 13u, 13u, 13u, 1u, 23u),
    StoreItem(10800001u, 13u, 13u, 13u, 1u, 24u),
    StoreItem(10800002u, 10u, 10u, 10u, 1u, 25u),
    StoreItem(10811001u, 15u, 15u, 15u, 1u, 26u),
    StoreItem(13700002u, 25u, 25u, 25u, 1u, 27u),
    StoreItem(13700003u, 25u, 25u, 25u, 1u, 28u),
    StoreItem(13700004u, 25u, 25u, 25u, 1u, 29u),
    StoreItem(13700005u, 25u, 25u, 25u, 1u, 30u),
    StoreItem(13700006u, 25u, 25u, 25u, 1u, 31u),
    StoreItem(13700007u, 25u, 25u, 25u, 1u, 32u),
    StoreItem(13700008u, 25u, 25u, 25u, 1u, 33u),
    StoreItem(13700009u, 25u, 25u, 25u, 1u, 34u),
    StoreItem(13700010u, 25u, 25u, 25u, 1u, 35u),
    StoreItem(10800063u, 30u, 30u, 30u, 1u, 36u),
    StoreItem(13700051u, 25u, 25u, 25u, 1u, 37u),
    StoreItem(13700052u, 31u, 31u, 31u, 1u, 38u),
    StoreItem(13700053u, 37u, 37u, 37u, 1u, 39u),
    StoreItem(13700054u, 50u, 50u, 50u, 1u, 40u),
    StoreItem(13700055u, 62u, 62u, 62u, 1u, 41u),
    StoreItem(12300026u, 100u, 100u, 100u, 1u, 42u),
    StoreItem(12300025u, 136u, 136u, 136u, 1u, 43u),
    StoreItem(10190602u, 10u, 10u, 10u, 1u, 44u),
    StoreItem(10190675u, 10u, 10u, 10u, 1u, 45u),
    StoreItem(10190261u, 50u, 50u, 50u, 1u, 46u),
    StoreItem(10190262u, 75u, 75u, 75u, 1u, 47u),
    StoreItem(10840079u, 40u, 40u, 40u, 1u, 48u),
)

class ShopHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType = cmdtype(ProtocolCmd.CS_SHOP_GETSHOPINFO)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        // The request is empty. The client sorts by seq and filters by pageSign.
        connection.write(response(StoreResponse(RetInfo(0, ""), storeCatalog, 0), fanchant))
    }
}
