package game.protocol.response

import encore.network.transport.Connection
import encore.serialization.Protobuf
import game.protocol.TeaCipher
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream

/**
 * Use this key to address the packet serial number on
 * player's Connection storage.
 */
const val PacketSerialKey = "serialkey"

/**
 * Utility to retrieve the stored packet serial key on player's
 * Connection and increment it afterward.
 *
 * Server responses that directly reply to a particular request
 * make use the request's serial number to match packet correctly.
 *
 * In the case of server-initiated response (i.e., without client request beforehand),
 * we can make use of a server-tracked serial number. This method is used to
 * retrieve and increment that serial number.
 */
fun Connection.serial(): Int {
    val serial = get(PacketSerialKey) as? Int ?: 1
    put(PacketSerialKey, serial + 1)
    return serial
}

/**
 * Helper function for handler to directly response to a request
 * using the same command as the request and serial number.
 *
 * Pass the [fanchant] from handler directly.
 */
inline fun <reified T> response(
    payload: T?, fanchant: NarutoFanchant<*>,
    type: Int = 0, encrypt: Boolean = false
): ByteArray {
    return response(payload, fanchant.command, fanchant.serial, type, encrypt)
}

/**
 * Helper function to construct server response for client.
 *
 * This involves packaging the given payload of ProtoBuf format
 * and optionally encrypting them.
 *
 * @param T Type of payload, should be ProtoBuf data class which is
 *          marked with `@Serializable`.
 * @param payload The payload.
 * @param command The target command of this response.
 * @param serial Serial number of packet, usually the order.
 * @param type Optional type number for client. This is typically only
 *             used for specific messages.
 * @param encrypt Whether to encrypt the payload. Server should only encrypt
 *                a particular message when the client is informed.
 */
inline fun <reified T> response(
    payload: T?, command: ProtocolCmd, serial: Int,
    type: Int = 0, encrypt: Boolean = false
): ByteArray {
    val outputBytes = ByteArrayOutputStream()
    val output = DataOutputStream(outputBytes)

    output.writeShort(2305)

    val pbBytes = if (payload != null) {
        if (encrypt) {
            TeaCipher().encrypt(Protobuf.encode(payload))
        } else {
            Protobuf.encode(payload)
        }
    } else {
        byteArrayOf()
    }

    output.writeInt(pbBytes.size)
    output.writeInt(command.id.toInt())
    output.writeInt(serial)
    output.writeInt(type)

    // client expects the header to be 38 bytes
    // even when the actually being used header is only 18 bytes
    // write 20 dummy bytes here
    output.write(ByteArray(20) { 0 })
    output.write(pbBytes)
    output.flush()
    return outputBytes.toByteArray()
}
