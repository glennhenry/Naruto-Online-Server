package game.items

import encore.annotation.Encode
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

@Serializable
data class EquipInfo(
    val id: UInt = 0u,
    val num: UInt = 0u,
    val level: UInt = 0u,
    val inlay: List<JadeInfo> = emptyList(),
    val sequence: ULong = 0U,
    // equipment strengthen?
    val forgeAttr: List<Int> = emptyList(),
    val index: UInt = 0u,
    // equipment upgrade?
    val forgeQualityAttr: List<Int> = emptyList(),
    val forgeLevel: Int = 0,
    val inlayStone: List<BagStoneInfo> = emptyList(),
    val forgeSurmount: Int = 0,
    @Encode(Mode.NEVER) val protoFumoInfo: EquipFumoInfo? = null,
) {
    companion object {
        fun dummy(id: UInt): EquipInfo {
            return EquipInfo(
                id, 1u, 5u,
                listOf(JadeInfo.dummy()),
                123U, listOf(1, 3, 5, 7, 9), 0u,
                listOf(3, 5, 7, 9, 11), 12,
                listOf(BagStoneInfo.dummy()),
                1, EquipFumoInfo.dummy()
            )
        }

        fun dummy(): List<EquipInfo> {
            return listOf(
                // hokage (yellow) equipment
                dummy(30501701u),
                dummy(30502701u),
                dummy(30503701u),
                dummy(30504701u),
                dummy(30505701u)
            )
        }
    }
}
