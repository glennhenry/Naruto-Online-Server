package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaAwake(
    val hpProfit: Int = 0,
    val bodyAttackProfit: Int = 0,
    val bodyDefenseProfit: Int = 0,
    val ninjaAttackProfit: Int = 0,
    val ninjaDefenseProfit: Int = 0,
    val growthHpProfit: Int = 0,
    val growthBodyAttackProfit: Int = 0,
    val growthBodyDefenseProfit: Int = 0,
    val growthNinjaAttackProfit: Int = 0,
    val growthNinjaDefenseProfit: Int = 0,
)
