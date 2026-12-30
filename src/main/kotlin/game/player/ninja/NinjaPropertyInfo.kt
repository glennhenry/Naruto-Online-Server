package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaPropertyInfo(
    val currentHp: Int = 0,
    val hpUlimit: NinjaPropertyComposeInfo? = null,
    val bodyAttack: NinjaPropertyComposeInfo? = null,
    val bodyDefense: NinjaPropertyComposeInfo? = null,
    val ninjaAttack: NinjaPropertyComposeInfo? = null,
    val ninjaDefense: NinjaPropertyComposeInfo? = null,
    val growthHp: Int = 0,
    val growthBodyAttack: Int = 0,
    val growthBodyDefense: Int = 0,
    val growthNinjaAttack: Int = 0,
    val growthNinjaDefense: Int = 0,
    val allProp: NaurtoAllPropertyInfo? = null
)
