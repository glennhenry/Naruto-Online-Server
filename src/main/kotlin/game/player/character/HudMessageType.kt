@file:OptIn(ExperimentalSerializationApi::class)

package game.player.character

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
enum class HudMessageType(val id: Int) {
    @ProtoNumber(1) PROTO_HUD_MESSAGE_TYPE_ALL(1),
    @ProtoNumber(2) PROTO_HUD_MESSAGE_TYPE_INCREASE(2),
    @ProtoNumber(3) PROTO_HUD_MESSAGE_TYPE_STATUS(3);

    companion object {
        private val lookup = HudMessageType.entries.associateBy { it.id }
        fun fromId(id: Int): HudMessageType? = lookup[id]
    }
}
