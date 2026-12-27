package game.assets.versioning

import encore.definition.GameDataLoader
import encore.definition.GameDataSource
import encore.definition.GameDefinition
import encore.fancam.Fancam
import encore.serialization.toAny
import encore.serialization.jsonPrettyPrinter
import encore.venue.Venue
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromStream
import kotlinx.serialization.json.jsonObject
import java.io.File

/**
 * `resource.cfg` loader for usage during server runtime.
 *
 * This also caches the version catalog as `versionMap.json`
 * to ensure subsequent load is faster.
 *
 * Whenever `resource.cfg` is updated, the cache will be updated as well.
 */
class VersionMapLoader : GameDataLoader {
    @OptIn(ExperimentalSerializationApi::class)
    override fun produce(source: GameDataSource): List<GameDefinition> {
        val cached = File("workspace/output/versionMap.json")
        if (cached.exists() && cached.isFile) {
            val json = cached.inputStream().buffered(65536).use {
                jsonPrettyPrinter.decodeFromStream<JsonElement>(it)
            }
            val map = VersionMap(json.jsonObject.toMap())
            if (map.version.tag != Venue.custom.version) {
                Fancam.info { "versionMap.json cache outdated, re-decoding resource.cfg" }
            } else {
                return listOf(map)
            }
        }

        val map = ResourceCfg(source.asFile()).apply { decode() }.versionMap
        map.exportToJson("workspace/output")
        return listOf(map)
    }
}

fun JsonObject.toMap(): Map<String, Any> = entries.associate { (key, value) ->
    key to value.toAny()
}
