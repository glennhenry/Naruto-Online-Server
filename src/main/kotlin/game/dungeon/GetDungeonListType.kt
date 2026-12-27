package game.dungeon

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
enum class GetDungeonListType(val id: Int) {
    @ProtoNumber(1) PROTO_GET_DUNGEON_LIST_TYPE_ALL(1),
    @ProtoNumber(2) PROTO_GET_DUNGEON_LIST_TYPE_NORMAL(2),
    @ProtoNumber(3) PROTO_GET_DUNGEON_LIST_TYPE_ELITE(3),
    @ProtoNumber(4) PROTO_GET_DUNGEON_LIST_TYPE_TEAM(4),
    @ProtoNumber(5) PROTO_GET_DUNGEON_LIST_TYPE_FOISON(5),
    @ProtoNumber(6) PROTO_GET_DUNGEON_LIST_TYPE_TREASURE(6),
    @ProtoNumber(7) PROTO_GET_DUNGEON_LIST_TYPE_NEW_TREASURE(7),
    @ProtoNumber(8) PROTO_GET_DUNGEON_LIST_TYPE_INFINITE_IDOL(8);

    companion object {
        private val lookup = GetDungeonListType.entries.associateBy { it.id }
        fun fromId(id: Int): GetDungeonListType? = lookup[id]
    }
}
