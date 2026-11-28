package game.player.view

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
enum class MoveNotifyType(val id: Int) {
    @ProtoNumber(1) PROTO_MOVE_NOTIFY_TYPE_ENTER(1),
    @ProtoNumber(2) PROTO_MOVE_NOTIFY_TYPE_LEAVE(2),
    @ProtoNumber(3) PROTO_MOVE_NOTIFY_TYPE_MOVE(3),
    @ProtoNumber(4) PROTO_MOVE_NOTIFY_TYPE_FLASH(4),
    @ProtoNumber(5) PROTO_MOVE_NOTIFY_TYPE_ROPE(5),
    @ProtoNumber(6) PROTO_MOVE_NOTIFY_TYPE_TEAM_INFO_CHANGE(6);

    companion object {
        private val lookup = MoveNotifyType.entries.associateBy { it.id }
        fun fromId(id: Int): MoveNotifyType? = lookup[id]
    }
}
