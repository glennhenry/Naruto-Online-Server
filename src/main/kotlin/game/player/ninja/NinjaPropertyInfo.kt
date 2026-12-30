package game.player.ninja

import encore.annotation.Encode
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

@Serializable
data class NinjaPropertyInfo(
    val currentHp: Int = 0,
    @Encode(Mode.NEVER) val hpUlimit: NinjaPropertyComposeInfo? = null,
    @Encode(Mode.NEVER) val bodyAttack: NinjaPropertyComposeInfo? = null,
    @Encode(Mode.NEVER) val bodyDefense: NinjaPropertyComposeInfo? = null,
    @Encode(Mode.NEVER) val ninjaAttack: NinjaPropertyComposeInfo? = null,
    @Encode(Mode.NEVER) val ninjaDefense: NinjaPropertyComposeInfo? = null,
    val growthHp: Int = 0,
    val growthBodyAttack: Int = 0,
    val growthBodyDefense: Int = 0,
    val growthNinjaAttack: Int = 0,
    val growthNinjaDefense: Int = 0,
    @Encode(Mode.NEVER) val allProp: NaurtoAllPropertyInfo? = null
)
