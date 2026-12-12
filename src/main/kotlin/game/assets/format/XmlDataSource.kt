package game.assets.format

import encore.definition.GameDataSource
import encore.definition.GameReference
import game.assets.versioning.VersionMap
import java.io.File
import java.io.InputStream

class XmlDataSource(override val path: String) : GameDataSource {
    override fun readText(): String {
        TODO("Use asFile() and pass it to XmlDataFormat")
    }

    override fun readBytes(): ByteArray {
        TODO("Use asFile() and pass it to XmlDataFormat")
    }

    override fun asFile(): File {
        val entry = GameReference.get<VersionMap>().getEntry(path)
        return requireNotNull(entry?.url?.asFile(entry.tag.tag)) {
            "Resource file doesn't exist: '$path'"
        }
    }

    override fun asInputStream(): InputStream {
        TODO("Use asFile() and pass it to XmlDataFormat")
    }
}
