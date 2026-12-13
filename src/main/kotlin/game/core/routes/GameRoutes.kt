package game.core.routes

import encore.fancam.Fancam
import encore.route.RouteHandler
import game.assets.common.ClientAssets
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.io.File

class GameRoutes : RouteHandler {
    override fun Route.install() {
        staticFiles("game", ClientAssets.assetsDir)
        get("/resource.cfg") {
            call.respondFileOrNotFound(ClientAssets.resourceCfg)
        }
        get("/entry.swf") {
            call.respondFileOrNotFound(ClientAssets.entrySwf)
        }
        get("/logincgi") {
            call.respond(HttpStatusCode.OK)
        }
        get("/d") {
            val dn = call.queryParameters["dn"]
            Fancam.debug { "Got /d request with dn: $dn" }
            call.respond("127.0.0.1")
        }
        get("/{rest...}") {
            val path = call.parameters.getAll("rest").orEmpty().joinToString("/")
            val assetsDir = ClientAssets.assetsDir.canonicalFile
            val asset = File(assetsDir, path).canonicalFile
            if (asset.toPath().startsWith(assetsDir.toPath())) {
                // Serve an optional instrumented copy without modifying original assets.
                val overrides = File("workspace/client-overrides").canonicalFile
                val override = File(overrides, path).canonicalFile
                if (override.toPath().startsWith(overrides.toPath()) && override.isFile) {
                    call.response.headers.append(HttpHeaders.CacheControl, "no-store")
                    call.respondFile(override)
                    return@get
                }
                call.respondFileOrNotFound(asset)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}

private suspend fun ApplicationCall.respondFileOrNotFound(file: File) {
    if (file.isFile) {
        respondFile(file)
    } else {
        respond(HttpStatusCode.NotFound)
    }
}
