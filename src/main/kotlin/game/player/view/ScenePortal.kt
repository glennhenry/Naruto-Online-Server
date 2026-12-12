package game.player.view

import encore.definition.GameDataLoader
import encore.definition.GameDataSource
import encore.definition.GameDefinition
import encore.definition.GameReference
import encore.fancam.Fancam
import game.assets.format.XmlDataFormat
import game.assets.versioning.VersionMap
import game.player.common.Point
import java.util.concurrent.ConcurrentHashMap

data class PlayerScene(val id: Int, val level: UInt) {
    companion object {
        const val CONNECTION_KEY = "playerScene"
    }
}

class ScenePortal(
    private val teleportArrivals: Map<Int, Point>
) : GameDefinition {
    private val byScene = ConcurrentHashMap<Int, List<ScenePortalData>>()

    /**
     * Finds every portal that exists in the [scene].
     */
    fun availableIn(scene: PlayerScene): List<ScenePortalData> =
        byScene.computeIfAbsent(scene.id, ::load).filter { it.minimumLevel <= scene.level }

    /**
     * Finds the arrival point used by the client when entering [destSceneId].
     * Sourced from PortalConfig.xml, which covers every portal destination in
     * the world map. Used by the instant teleport feature, which skips
     * walking and changes scene directly on the client.
     */
    fun arrivalPointIn(destSceneId: Int): Point? = teleportArrivals[destSceneId]

    /**
     * Lazily load NPC configuration in the [sceneId].
     */
    private fun load(sceneId: Int): List<ScenePortalData> {
        val path = "config/role/npc/scene/npccfg_scene${sceneId}.xml"
        val entry = GameReference.get<VersionMap>().getEntry(path) ?: return emptyList()
        return runCatching {
            val file = entry.url.asFile(entry.tag.tag)
            val config = XmlDataFormat(file).apply { decode() }
            config.node.children().mapNotNull { npc ->
                val attrs = npc.attributes()
                if (attrs["npcType"]?.toIntOrNull() != NpcType.NPC_TYPE_PORTAL.id ||
                    attrs["toSceneType"] != "1" || !attrs["doneTaskShow"].isNullOrBlank()
                ) return@mapNotNull null

                val (x, y) = npc.attr("destPixelPoint").split(",").map { it.trim().toUInt() }
                ScenePortalData(
                    id = npc.attr("id").toUInt(),
                    listId = npc.attr("listId").toUInt(),
                    position = Point(x, y),
                    destinationSceneId = npc.attr("toSceneId").toInt(),
                    destination = Point(npc.attr("targetX").toUInt(), npc.attr("targetY").toUInt()),
                    minimumLevel = npc.attr("triggerLevel").toUInt()
                )
            }
        }.onFailure { failure ->
            Fancam.warn { "Unable to load portals for scene $sceneId: ${failure.message}" }
        }.getOrDefault(emptyList())
    }
}

data class ScenePortalData(
    val id: UInt,
    val listId: UInt,
    val position: Point,
    val destinationSceneId: Int,
    val destination: Point,
    val minimumLevel: UInt
)

/**
 * Loader for [ScenePortal].
 *
 * Destination scene id -> arrival point, built from the world map portal
 * graph (PortalConfig.xml). Each PortalDefine lists the arrival
 * coordinates inside its destination scene.
 */
class ScenePortalLoader : GameDataLoader {
    override fun produce(source: GameDataSource): List<GameDefinition> {
        val map = runCatching {
            val config = XmlDataFormat(source.asFile()).apply { decode() }
            config.node.children().mapNotNull { portal ->
                val attrs = portal.attributes()
                val dest = attrs["destination_scene_id"]?.toIntOrNull() ?: return@mapNotNull null
                val x = attrs["point_x"]?.toUIntOrNull() ?: return@mapNotNull null
                val y = attrs["point_y"]?.toUIntOrNull() ?: return@mapNotNull null
                dest to Point(x, y)
            }.toMap()
        }.onFailure { failure ->
            Fancam.warn { "Unable to load the teleport portal graph: ${failure.message}" }
        }.getOrDefault(emptyMap())

        return listOf(ScenePortal(map))
    }
}
