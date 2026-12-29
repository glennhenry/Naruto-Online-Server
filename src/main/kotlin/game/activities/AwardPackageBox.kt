package game.activities

import game.items.ItemInfo
import kotlinx.serialization.Serializable

@Serializable
data class AwardPackageBox(
    val boxId: UInt = 0u,
    val awardStatus: UInt = 0u,
    val award: List<ItemInfo> = emptyList(),
    val value: UInt = 0u,
    val boxDesc: String = "",
    val totalLeft: UInt = 0u,
    val totalRight: UInt = 0u,
    val beginTime: UInt = 0u,
    val endTime: UInt = 0u
) {
    companion object {
        fun dummy(): AwardPackageBox {
            return AwardPackageBox(
                boxId = (1u..1000u).random(),
                awardStatus = 1u,
                award = listOf(ItemInfo.dummy()),
                value = 1u,
                boxDesc = "Box description",
                totalLeft = 1u,
                totalRight = 1u,
                beginTime = 0u,
                endTime = 1000u
            )
        }
    }
}
