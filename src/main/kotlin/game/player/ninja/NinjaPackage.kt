package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaPackage(
    val ninjaInfo: List<NinjaInfo> = emptyList(),
    val ninjaPackageUlimit: UInt = 0u,
    val nextOpenPackageLevel: UInt = 0u,
)
