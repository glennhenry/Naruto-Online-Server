package game.player.view

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
enum class NpcStatus(val id: Int) {
    @ProtoNumber(1) NPC_STATUES_APPEAR(1),
    @ProtoNumber(2) NPC_STATUES_DISAPPEAR(2),
    @ProtoNumber(3) NPC_STATUES_MOVE(3);

    companion object {
        private val lookup = NpcStatus.entries.associateBy { it.id }
        fun fromId(id: Int): NpcStatus? = lookup[id]
    }
}
