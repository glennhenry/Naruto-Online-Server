package encore.definition

import java.io.File
import java.io.InputStream

/**
 * Provides plain access to resource at [path].
 *
 * Using the resource located at path:
 *
 * - [readText] simply read the resource and return the string.
 * - [readBytes] read the resource as bytes.
 * - [asFile] locate the resource and return a file representation.
 * - [asInputStream] open an input stream from the resource file.
 */
class PlainDataSource(override val path: String): GameDataSource {
    override fun readText(): String {
        return File(path).readText()
    }

    override fun readBytes(): ByteArray {
        return File(path).readBytes()
    }

    override fun asFile(): File {
        return File(path)
    }

    override fun asInputStream(): InputStream {
        return asFile().inputStream()
    }
}
