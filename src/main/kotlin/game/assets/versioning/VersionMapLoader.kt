package game.assets.versioning

import encore.definition.GameDataLoader
import encore.definition.GameDataSource
import encore.definition.GameDefinition

/**
 * `resource.cfg` loader for usage in server runtime.
 */
class VersionMapLoader: GameDataLoader {
    override fun produce(source: GameDataSource): List<GameDefinition> {
        return listOf(ResourceCfg(source.asFile()).apply { decode() }.versionMap)
    }
}
