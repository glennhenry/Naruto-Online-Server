package game.player.ninja.tactics

import encore.annotation.IntType
import encore.annotation.Type
import game.items.ItemInfo
import kotlinx.serialization.Serializable

@Serializable
data class TacticInfo(
    @IntType(Type.SIGNED) val index: Int = 0,
    val name: String = "",
    @IntType(Type.SIGNED) val level: Int = 0,
    val stanceList: List<TacticStanceInfo> = emptyList(),
    @IntType(Type.SIGNED) val levelUpNeedReelCount: Int = 0,
    val canLevelUp: Boolean = true,
    @IntType(Type.SIGNED) val itemIdList: List<Int> = emptyList(),
    @IntType(Type.SIGNED) val step: Int = 0,
    val levelGrowth: Int = 0,
    val stepGrowth: Int = 0,
    val maxLevelGrowth: Int = 0,
    val maxStepGrowth: Int = 0,
    val levelMaterials: List<ItemInfo> = emptyList(),
    val stepMaterials: List<ItemInfo> = emptyList(),
    @IntType(Type.SIGNED) val levelUpHaveReelCount: Int = 0,
    @IntType(Type.SIGNED) val wolfAdditionPercentage: Int = 0,
    val wolfAdditionType: TacticAddtionType = TacticAddtionType.PROTO_TACTIC_ADDTION_TYPE_HP,
    val maxLevel: Boolean = false,
)
