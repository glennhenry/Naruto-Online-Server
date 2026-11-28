package game.player.view

import kotlinx.serialization.Serializable

@Serializable
data class CampNpcInfo(
    val totalHp: Int,
    val currentHp: Int,
    val aHp: Int,
    val bHp: Int
) {
    companion object {
        fun dummy(): CampNpcInfo {
            return CampNpcInfo(
                totalHp = 1000,
                currentHp = 500,
                aHp = 200,
                bHp = 800
            )
        }
    }
}
