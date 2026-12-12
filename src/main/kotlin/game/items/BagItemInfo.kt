package game.items

import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@OptIn(ExperimentalSerializationApi::class)
@Serializable
data class BagItemInfo(
    val commonItemInfo: CommonItemInfo,
    @EncodeDefault(EncodeDefault.Mode.NEVER) val jadeInfo: JadeInfo? = null,
    val index: UInt
) {
    companion object {
        fun dummy(): BagItemInfo {
            return BagItemInfo(
                commonItemInfo = CommonItemInfo.dummy(),
                jadeInfo = JadeInfo.dummy(),
                index = 0u
            )
        }
    }
}
