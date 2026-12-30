package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NaurtoAllPropertyInfo(
    val hpUlimit: Int = 0,
    val bodyAttack: Int = 0,
    val bodyDefense: Int = 0,
    val ninjaAttack: Int = 0,
    val ninjaDefense: Int = 0,
    val critValue: Int = 0,
    val critDamageValue: Int = 0,
    val speed: Int = 0,
    val comboValue: Int = 0,
    val controlValue: Int = 0,
    val bodyPenetrateValue: Int = 0,
    val ninjaPenetrateValue: Int = 0,
    val damageReduceValue: Int = 0,
    val hpRestore: Int = 0,
    val fireAttack: Int = 0,
    val windAttack: Int = 0,
    val thunderAttack: Int = 0,
    val earthAttack: Int = 0,
    val waterAttack: Int = 0,
    val fireResist: Int = 0,
    val windResist: Int = 0,
    val thunderResist: Int = 0,
    val earthResist: Int = 0,
    val waterResist: Int = 0,
    val nixAttack: Int = 0,
    val nixResist: Int = 0,
)
