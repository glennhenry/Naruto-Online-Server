package game.player.ninja.tactics

import encore.annotation.IntType
import encore.annotation.Type
import kotlinx.serialization.Serializable

@Serializable
data class TacticStanceInfo(
    @IntType(Type.SIGNED) val pos: Int = 0,
    val additionType: TacticAddtionType = TacticAddtionType.PROTO_TACTIC_ADDTION_TYPE_HP,
    @IntType(Type.SIGNED) val additionVal: Int = 0,
    @IntType(Type.SIGNED) val nextLevelAdditionVal: Int = 0,
    @IntType(Type.SIGNED) val percentVal: Int = 0,
    @IntType(Type.SIGNED) val nextPercentVal: Int = 0,
)
