package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaPropertyStrengthenInfo(
    val level: Int = 0,
    val maxLevel: Int = 0,
    val needItemNum: Int = 0,
    val currentBuff: Int = 0,
    val nextBuff: Int = 0,
    val needNinjaLevel: Int = 0,
    val strengthMaxNeedItemNum: Int = 0,
)
