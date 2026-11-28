package game.player.view

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
enum class StrongholdBelongType(val id: Int) {
    @ProtoNumber(-1) PROTO_STRONGHOLD_BELONG_TYPE_NONE(1),
    @ProtoNumber(0) PROTO_STRONGHOLD_BELONG_TYPE_A(0),
    @ProtoNumber(1) PROTO_STRONGHOLD_BELONG_TYPE_B(1);

    companion object {
        private val lookup = StrongholdBelongType.entries.associateBy { it.id }
        fun fromId(id: Int): StrongholdBelongType? = lookup[id]
    }
}
