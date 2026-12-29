package game.dungeon.befall

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
enum class BefallDifficultyType(val id: Int) {
    @ProtoNumber(1) PROTO_BEFALL_DIFFICULTY_TYPE_EASY(1),
    @ProtoNumber(2) PROTO_BEFALL_DIFFICULTY_TYPE_NOMAL(2),
    @ProtoNumber(3) PROTO_BEFALL_DIFFICULTY_TYPE_HARD(3);

    companion object {
        private val lookup = BefallDifficultyType.entries.associateBy { it.id }
        fun fromId(id: Int): BefallDifficultyType? = lookup[id]
    }
}
