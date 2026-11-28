package game.player.character

import game.map.MapAttackCareerType
import game.map.MapAttackColor
import game.player.honor.HonorShowTitle
import game.player.pk.FreePkPlayerStats
import game.player.pk.ShowFreePKBattle
import kotlinx.serialization.Serializable

@Serializable
data class ExtraShowInfo(
    val isRedName: Boolean,
    val redNameNeedFightTimes: Int,
    val remainderRedNameFightTimes: Int,
    val valentineNum: Int,
    val battlefieldIsDeath: Boolean?,
    val battlefieldContinuousKill: Int?,
    val battlefieldCampIndex: Int?,
    val showSummonMonsterId: Int?,
    val activitySummerRemainTime: UInt?,
    val freePkStats: FreePkPlayerStats?,
    val freePkBattle: ShowFreePKBattle?,
    val honorTitle: HonorShowTitle?,
    val guildId: ULong?,
    val guildName: String?,
    val fireFlowerRemainTime: UInt?,
    val mapAttackColor: MapAttackColor,
    val mapAttackCareer: MapAttackCareerType,
    val mapAttackCareerLvl: Boolean,
) {
    companion object {
        fun dummy(): ExtraShowInfo {
            return ExtraShowInfo(
                isRedName = false,
                redNameNeedFightTimes = 0,
                remainderRedNameFightTimes = 0,
                valentineNum = 0,
                battlefieldIsDeath = false,
                battlefieldContinuousKill = 0,
                battlefieldCampIndex = 1,
                showSummonMonsterId = 0,
                activitySummerRemainTime = 0u,
                freePkStats = FreePkPlayerStats.PROTO_FREE_PK_PLAYER_STATS_NONE,
                freePkBattle = ShowFreePKBattle(
                    freePkBattleId = 0u,
                    freePkSide = 0
                ),
                honorTitle = HonorShowTitle(
                    cupId = 0,
                    affixId = 0,
                    effectId = 0
                ),
                guildId = 0u,
                guildName = "NotAkatsuki",
                fireFlowerRemainTime = 0u,
                mapAttackColor = MapAttackColor.PROTO_MAP_ATTACK_COLOR_WHITE,
                mapAttackCareer = MapAttackCareerType.PROTO_MAP_ATTACK_CAREER_TYPE_NONE,
                mapAttackCareerLvl = false
            )
        }
    }
}
