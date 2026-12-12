package game.player.view

import game.player.common.Point
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable

@ExperimentalSerializationApi
@Serializable
data class NpcLocation(
    val id: UInt,
    val type: NpcType,
    val bornPoint: Point,
    val status: NpcStatus,
    val npcRealId: UInt,
    val isFight: Boolean,
    val path: List<Point>,
    val speed: Int,
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val strongholdInfo: StrongholdCustomInfo? = null,
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val campNpcInfo: CampNpcInfo? = null,
    val cdTime: Int,
) {
    companion object {
        fun dummy(): NpcLocation {
            return NpcLocation(
                id = 176u,
                type = NpcType.NPC_TYPE_INTERACTION,
                bornPoint = Point(790u, 760u),
                status = NpcStatus.NPC_STATUES_APPEAR,
                npcRealId = 27000039u,
                isFight = false,
                path = emptyList(),
                speed = 1,
                strongholdInfo = StrongholdCustomInfo.dummy(),
                campNpcInfo = CampNpcInfo.dummy(),
                cdTime = 0
            )
        }
    }
}
