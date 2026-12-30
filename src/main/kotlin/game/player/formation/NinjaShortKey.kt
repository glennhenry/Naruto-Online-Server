package game.player.formation

import kotlinx.serialization.Serializable

// the binding of QWER to mystery skill
@Serializable
data class NinjaShortKey(
    val shortKey_0: Int = 0,
    val shortKey_1: Int = 0,
    val shortKey_2: Int = 0,
    val shortKey_3: Int = 0,
    val shortKey_4: Int = 0,
)
