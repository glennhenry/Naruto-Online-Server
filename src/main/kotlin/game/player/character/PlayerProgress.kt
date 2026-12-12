@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)

package game.player.character

import encore.fancam.Fancam
import encore.definition.GameReference
import game.assets.format.XmlDataFormat
import game.assets.versioning.VersionMap
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoIntegerType
import kotlinx.serialization.protobuf.ProtoNumber
import kotlinx.serialization.protobuf.ProtoType

data class PlayerProgress(val level: UInt, val exp: UInt) {
    companion object {
        // Main characters use levelType 1. Older catalogs can omit the XML companion.
        private val costs by lazy {
            runCatching {
                val catalog = GameReference.get<VersionMap>()
                val entry = requireNotNull(catalog.getEntry("config/user/NinjaLevelInfoCFG.xml"))
                val table = XmlDataFormat(entry.url.asFile(entry.tag.tag)).apply { decode() }
                table.node.children().associate { row ->
                    row["level"].value().toUInt() to row["upgradeExp1"].value().toUInt()
                }
            }.getOrElse {
                Fancam.warn { "Using initial level costs: ${it.message}" }
                mapOf(1u to 2000u, 2u to 3000u)
            }
        }

        fun fromTotal(total: UInt): PlayerProgress {
            var level = 1u
            var remaining = total
            while (remaining > 0u) {
                val cost = costs[level] ?: break
                if (cost == 0u || cost > remaining) break
                remaining -= cost
                level++
            }
            return PlayerProgress(level, remaining)
        }
    }
}

@Serializable
data class ProgressUpdate(
    val reason: Int,
    @ProtoNumber(6) val level: UInt,
    @ProtoNumber(7) @ProtoType(ProtoIntegerType.SIGNED) val money: Long,
    @ProtoNumber(11) val exp: UInt
)

@Serializable
data class HudIcon(val type: Int, val status: Int, val openLevel: Int)

@Serializable
data class HudMenu(val type: Int, val hudList: List<HudIcon>)
