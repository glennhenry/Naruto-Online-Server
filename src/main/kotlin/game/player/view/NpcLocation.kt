package game.player.view

import game.player.common.Point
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
    val strongholdInfo: StrongholdCustomInfo,
    val campNpcInfo: CampNpcInfo,
    val cdTime: Int,
) {
    companion object {
        fun dummy(): NpcLocation {
            return NpcLocation(
                id = 11900747u,
                type = NpcType.NPC_TYPE_INTERACTION,
                bornPoint = Point(48u, 66u),
                status = NpcStatus.NPC_STATUES_APPEAR,
                npcRealId = 11900747u,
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
