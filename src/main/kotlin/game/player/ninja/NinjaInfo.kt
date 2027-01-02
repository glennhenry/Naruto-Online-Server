package game.player.ninja

import encore.annotation.Encode
import game.items.EquipInfo
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

@Serializable
data class NinjaInfo(
    val ninjaSequence: UInt = 0u,
    val ninjaId: UInt = 0u,
    val level: UInt = 0u,
    val ninjaState: UInt = 0u, // 0 = unowned, 1/2 = owned (?)
    @Encode(Mode.NEVER) val detailInfo: NinjaDetailInfo? = null,
    val equipementInfo: List<EquipInfo> = emptyList(),
    val awakenLevel: UInt = 0u,
    @Encode(Mode.NEVER) val ninjaAwakeInfo: NinjaAwake? = null,
    val exp: UInt = 0u,
    val fullExp: UInt = 0u,
    val combat: UInt = 0u,
    val mood: UInt = 0u,
    val allProfitRatio: Int = 0,
    val rolePromoteLevel: Int = 0,
    val starLevel: Int = 0,
    @Encode(Mode.NEVER) val ninjaStarInfo: NinjaStarInfo? = null,
    val awakeLevel: UInt = 0u,
    val awakeItemInfos: List<AwakeItem> = emptyList(),
    val ninjaPiecesCount: UInt = 0u,
    val upgradeStarPiecesNeed: UInt = 0u,
    val upgradeMoneyTongbiNeed: UInt = 0u,
    @Encode(Mode.NEVER) val propertyStrengthenInfo: NinjaPropertyStrengthenInfoList? = null,
    val expeditionHasFight: UInt = 0u,
    val arenaWinFlag: UInt = 0u,
    @Encode(Mode.NEVER) val tryOutInfo: NinjaTryOut? = null,
    val favour: UInt = 0u,
    @Encode(Mode.NEVER) val ninjaLegendConf: NinjaLegendConf? = null,
    val secondAwakenLevel: Int = 0,
    @Encode(Mode.NEVER) val secondAwakenInfoList: SecondAwakeInfoList? = null,
    val fashionId: Int = 0,
    val pieceCountUsed: Int = 0,
    val assistCardSkillId: List<Int> = emptyList(),
    val forbbidenFlag: Boolean = false,
    val leftHireSec: Int = 0
)
