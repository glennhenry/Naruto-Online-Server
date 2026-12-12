package game.assets.versioning

import encore.definition.GameDefinition
import flex.messaging.io.amf.ASObject
import game.assets.amf.Amf
import game.assets.common.AssetsPath
import game.assets.common.VersionTag
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.File

/**
 * Represent the Naruto Online assets version map inside the `resource.cfg`.
 *
 * The version map is an entry of all Naruto Online assets
 * with information like size, version, and URL.
 *
 * It is considered the *remote index* as they are needed
 * by a remote server to properly serve required game files.
 *
 * This class is not constructed directly as `resource.cfg`
 * must be decoded beforehand with [ResourceCfg.decode].
 *
 * @param decoded Decoded result of version map using [Amf].
 */
class VersionMap(decoded: Map<String, Any>) : GameDefinition {
    private val map = mutableMapOf<String, RemoteAssetsEntry>()

    /**
     * Represents which version does this version map belongs to.
     *
     * It is derived from the version of `entry.swf`, which is
     * usually same version as `resource.cfg`, and is the latest
     * within all assets in the map.
     */
    lateinit var version: VersionTag

    private var totalSize: Long = 0
    private var optionalAssetsSize: Long = 0
    private var optionalAssetsAmount: Int = 0

    init {
        decoded.forEach { (url, value) ->
            // one edge case where value is not a map, it's literally "version": "..."
            if (value is ASObject || value is Map<*, *>) {
                val tag = VersionTag(requireNotNull(value["tag"]) {
                    "VersionMap creation error: tag null for value '$value'"
                } as String)

                // the version of resource.cfg is not listed in the file
                // but a heuristic can determine it via entry.swf version
                // as it is always updated to download the newer resource.cfg
                if (url == "entry.swf") {
                    version = tag
                }

                map[url] = RemoteAssetsEntry(
                    url = AssetsPath(url),
                    tag = tag,
                    size = (requireNotNull(value["size"]) {
                        "VersionMap creation error: size null for value '$value'"
                    } as Int).also { totalSize += it },
                    ver = requireNotNull(value["ver"]) {
                        "VersionMap creation error: ver null for value '$value'"
                    } as Int,
                    belong = value["belong"] as? String
                ).also {
                    if (it.isOptionalAssets()) {
                        optionalAssetsSize += it.size
                        optionalAssetsAmount += 1
                    }
                }
            }
        }
    }

    /**
     * Returns the assets entry of [url] or `null` if not found.
     */
    fun getEntry(url: String): RemoteAssetsEntry? {
        return map[url]
    }

    /**
     * Returns the amount of all assets entries.
     */
    fun numEntries(): Int {
        return map.size
    }

    /**
     * Return all entries in the version map.
     */
    fun entries(): List<RemoteAssetsEntry> {
        return map.values.toList()
    }

    /**
     * Returns the sum of all entry size in bytes.
     */
    fun totalSizeBytes(): Long {
        return totalSize
    }

    /**
     * Returns the amount of optional assets entries.
     */
    fun numOptionalEntries(): Int {
        return optionalAssetsAmount
    }

    /**
     * Returns the sum of all optional assets entry in bytes.
     */
    fun totalOptionalSizeBytes(): Long {
        return optionalAssetsSize
    }

    @Serializable
    private data class AssetsEntryJson(
        val size: Int,
        val belong: String? = null,
        val tag: String,
        val ver: Int,
        val url: String,
        // needed to re-encode back into valid AMF
        val __amfType: String = "alias.com.tencent.morefun.naruto.file::FileAssetInfo"
    )

    private val jsonPrinter = Json {
        prettyPrint = true
        prettyPrintIndent = "  "
        encodeDefaults = true
    }

    /**
     * Export the version map into JSON in the respective [outputDir].
     */
    fun exportToJson(outputDir: String = "workspace/output") {
        File(outputDir).mkdirs()
        val output = File(outputDir, "versionMap.json")
        output.writeText(
            jsonPrinter.encodeToString(map.mapValues { (_, entry) ->
                AssetsEntryJson(
                    url = entry.url.path,
                    tag = entry.tag.tag,
                    size = entry.size,
                    ver = entry.ver,
                    belong = entry.belong
                )
            })
        )
    }
}
