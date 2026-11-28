package game.battle

import encore.venue.Venue
import kotlinx.serialization.Serializable

@Serializable
data class CrossSvrInfo(
    val ip: String,
    val port: UInt
) {
    companion object {
        fun dummy(): CrossSvrInfo {
            return CrossSvrInfo(
                ip = Venue.encore.server.host,
                port = Venue.encore.server.socketPort.toUInt()
            )
        }
    }
}
