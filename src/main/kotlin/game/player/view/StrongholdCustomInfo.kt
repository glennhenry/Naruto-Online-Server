package game.player.view

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class StrongholdCustomInfo(
    val belong: StrongholdBelongType,
    val aScore: Int,
    val bScore: Int
) {
    companion object {
        fun dummy(): StrongholdCustomInfo {
            return StrongholdCustomInfo(
                belong = StrongholdBelongType.PROTO_STRONGHOLD_BELONG_TYPE_NONE,
                aScore = 0,
                bScore = 0
            )
        }
    }
}
