package game.protocol.definition

import encore.network.stage.POLICY_FILE_REQUEST
import io.ktor.utils.io.ByteReadChannel
import io.ktor.utils.io.readAvailable
import io.ktor.utils.io.readFully
import java.nio.ByteBuffer

private const val HEADER_SIZE = 38
private const val MAX_PAYLOAD_SIZE = 16 * 1024 * 1024

/** Read one complete message from the TCP stream. */
internal suspend fun readNarutoFrame(input: ByteReadChannel): ByteArray? {
    val prefix = ByteArray(6)
    if (input.readAvailable(prefix, 0, 1) == -1) return null

    if (prefix[0] == '<'.code.toByte()) {
        val policy = ByteArray(POLICY_FILE_REQUEST.length)
        policy[0] = prefix[0]
        input.readFully(policy, start = 1)
        require(policy.decodeToString() == POLICY_FILE_REQUEST) { "Invalid Flash policy request" }
        return policy
    }

    input.readFully(prefix, start = 1)
    require(prefix[0] == 0x09.toByte() && prefix[1] == 0x01.toByte()) { "Invalid Naruto frame marker" }
    val payloadSize = ByteBuffer.wrap(prefix).getInt(2)
    require(payloadSize in 0..MAX_PAYLOAD_SIZE) { "Invalid Naruto payload length: $payloadSize" }
    val frame = prefix.copyOf(HEADER_SIZE + payloadSize)
    input.readFully(frame, start = prefix.size)
    return frame
}

/**
 * Represent the wire-level structure of Naruto Online messages.
 *
 * This isn't intended to be used by handler, but an intermediate
 * representation that transform into [NarutoFanchant].
 *
 * @property commandId Message's opcode
 * @property index Message's serial number
 * @property uin userId
 * @property role user role ???
 * @property serverId Server ID
 * @property bytes Payload bytes which may be encrypted.
 */
data class SocketProtocol(
    val commandId: UInt,
    val index: Int,
    val uin: Int,
    val role: Int,
    val serverId: Int,
    val bytes: ByteArray
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as SocketProtocol

        if (commandId != other.commandId) return false
        if (index != other.index) return false
        if (uin != other.uin) return false
        if (role != other.role) return false
        if (serverId != other.serverId) return false
        if (!bytes.contentEquals(other.bytes)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = commandId.hashCode()
        result = 31 * result + index
        result = 31 * result + uin
        result = 31 * result + role
        result = 31 * result + serverId
        result = 31 * result + bytes.contentHashCode()
        return result
    }
}
