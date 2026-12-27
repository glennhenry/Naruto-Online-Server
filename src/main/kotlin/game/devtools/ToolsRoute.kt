package game.devtools

import encore.fancam.Fancam
import encore.route.RouteHandler
import game.assets.common.BaseAssetsDir
import game.assets.common.VersionTag
import game.assets.format.CfgDataFormat
import game.assets.format.XmlDataFormat
import io.ktor.http.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.io.File

class ToolsRoute : RouteHandler {
    override fun Route.install() {
        get("/decode") {
            val name = call.queryParameters["name"]
            if (name == null) {
                call.respond(
                    "Usage: add query name=<filename> (case insensitive) to decode and show it here. \n" +
                            "For example, try /decode?name=arenabadgecfg.xml"
                )
                return@get
            }

            val extension = name.split(".", limit = 2).last().lowercase()
            if (extension != "xml" && extension != "cfg") {
                call.respond("Does not support SWF, only XML/CFG")
                return@get
            }

            Fancam.debug { "Looking for file '$name'" }

            val dir = File(BaseAssetsDir)
            val files = dir.walk()
                .filter { it.isFile && it.name.equals(name, ignoreCase = true) }
                .toList()
                .map { f ->
                    val relativePath = f.relativeTo(dir).invariantSeparatorsPath
                    val (version, _) = relativePath.split('/', limit = 2)
                    f to VersionTag(version)
                }

            if (files.isEmpty()) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    "File not found: $name"
                )
                return@get
            }

            val [file, ver] = files.reduce { prev, cur ->
                if (prev.second.isNewerThan(cur.second)) prev else cur
            }

            val format = when (file.extension.lowercase()) {
                "xml" -> {
                    XmlDataFormat(file).also { it.decode() }
                }

                "cfg" -> {
                    CfgDataFormat(file).also { it.decode() }
                }

                else -> {
                    call.respond("Does not support SWF, only XML/CFG")
                    return@get
                }
            }

            Fancam.debug { "Found ${file.name} of version ${ver.tag}: ${file.path}" }
            call.respond(format.asString())
        }
    }
}
