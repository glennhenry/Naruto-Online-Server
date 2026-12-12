package game.player.view

import encore.fancam.Fancam
import game.assets.common.ClientAssets
import game.assets.format.XmlDataFormat
import game.assets.versioning.ResourceCfg
import game.player.common.Point
import java.util.concurrent.ConcurrentHashMap

internal data class PlayerScene(val id: Int, val level: UInt) {
    companion object {
        const val CONNECTION_KEY = "playerScene"
    }
}

internal data class ScenePortal(
    val id: UInt,
    val listId: UInt,
    val position: Point,
    val destinationSceneId: Int,
    val destination: Point,
    val minimumLevel: UInt
)

internal object ScenePortals {
    private val byScene = ConcurrentHashMap<Int, List<ScenePortal>>()
    private val versionMap by lazy {
        runCatching {
            ResourceCfg(ClientAssets.catalog).apply { decode() }.versionMap
        }.onFailure { failure ->
            Fancam.warn { "Unable to load the scene portal catalog: ${failure.message}" }
        }.getOrNull()
    }

    fun availableIn(scene: PlayerScene): List<ScenePortal> =
        byScene.computeIfAbsent(scene.id, ::load).filter { it.minimumLevel <= scene.level }

    /**
     * Destination scene id -> arrival point, built from the world map portal
     * graph (PortalConfig.xml). Each PortalDefine lists the arrival
     * coordinates inside its destination scene.
     */
    private val teleportArrivals: Map<Int, Point> by lazy { loadTeleportArrivals() }

    /**
     * Finds the arrival point used by the client when entering [destSceneId].
     * Sourced from PortalConfig.xml, which covers every portal destination in
     * the world map. Used by the instant teleport feature, which skips
     * walking and changes scene directly on the client.
     */
    fun arrivalPointIn(destSceneId: Int): Point? = teleportArrivals[destSceneId]

    private fun loadTeleportArrivals(): Map<Int, Point> {
        val path = "config/role/npc/scene/client_export_conf/PortalConfig.xml"
        val entry = versionMap?.getEntry(path) ?: return emptyMap()
        return runCatching {
            val file = entry.url.asFile(entry.tag.tag)
            val config = XmlDataFormat(file).apply { decode() }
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
    }

    private fun load(sceneId: Int): List<ScenePortal> {
        val path = "config/role/npc/scene/npccfg_scene${sceneId}.xml"
        val entry = versionMap?.getEntry(path) ?: return emptyList()
        return runCatching {
            val file = entry.url.asFile(entry.tag.tag)
            val config = XmlDataFormat(file).apply { decode() }
            config.node.children().mapNotNull { npc ->
                val attrs = npc.attributes()
                if (attrs["npcType"]?.toIntOrNull() != NpcType.NPC_TYPE_PORTAL.id ||
                    attrs["toSceneType"] != "1" || !attrs["doneTaskShow"].isNullOrBlank()
                ) return@mapNotNull null

                val (x, y) = npc.attr("destPixelPoint").split(",").map { it.trim().toUInt() }
                ScenePortal(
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
