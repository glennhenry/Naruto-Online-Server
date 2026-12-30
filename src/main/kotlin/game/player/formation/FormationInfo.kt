package game.player.formation

import encore.annotation.Encode
import encore.annotation.IntType
import encore.annotation.Type
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

// lineup data
@Serializable
data class FormationInfo(
    val id: UInt = 0u,
    val level: UInt = 0u,
    val currentFlag: Boolean = false,
    val ninja: List<NinjaArrange> = emptyList(),
    @Encode(Mode.NEVER) val ninjaShortKey: NinjaShortKey? = null,
    val leadershipConsumed: Int = 0,
    val leadershipUlimit: Int = 0,
    val formationNinjaUlimit: Int = 0,
    @IntType(Type.SIGNED) val combatPower: Int = 0,
)
