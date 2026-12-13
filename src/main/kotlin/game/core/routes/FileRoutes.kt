package game.core.routes

import encore.route.RouteHandler
import io.ktor.http.*
import io.ktor.server.http.content.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import java.io.File

/**
 * Serve file-related endpoints.
 *
 * This mostly serving static files:
 * - Game and website assets in the `assets` folder.
 * - Docs website on production in the `docs_build` folder.
 *
 * Since this is simple, it doesn't use the [RouteHandler]
 */
fun Route.fileRoutes() {
    post("/__client-log") {
        // Dev-only ingestion: only the local launcher may write diagnostics.
        if (!java.net.InetAddress.getByName(call.request.local.remoteHost).isLoopbackAddress) {
            call.respond(HttpStatusCode.Forbidden)
            return@post
        }
        val text = call.receiveText()
        if (text.length > 262144) {
            call.respond(HttpStatusCode.PayloadTooLarge)
            return@post
        }
        ClientLog.append(text)
        call.respond(HttpStatusCode.NoContent)
    }
    // Boot-status endpoint polled by the game page to auto-reload when the
    // server restarts. Responds 200 + bootId only once the game socket is
    // listening; 503 while the server is still starting up.
    get("/__boot") {
        if (ServerStatus.socketReady) {
            call.respondText(ServerStatus.bootId, ContentType.Text.Plain)
        } else {
            call.respondText("starting", ContentType.Text.Plain, HttpStatusCode.ServiceUnavailable)
        }
    }
    get("/") {
        call.respondFile(File("web/index.html"))
    }
    get("/favicon.ico") {
        call.respondFile(File("web/favicon.ico"))
    }
    staticFiles("web", File("web"))

    val docsDir = File("docs_build")
    if (File(docsDir, "index.html").exists()) {
        staticFiles("docs", docsDir)
    } else {
        get("/docs") {
            call.respond(
                HttpStatusCode.NotFound,
                "Docs website not available. Please start it with a separate vite server. " +
                        "If in prod, build the documentation website to access it."
            )
        }
    }
}

private object ClientLog {
    @Synchronized fun append(text: String) {
        val file = File(".logs/client-live.log")
        file.parentFile.mkdirs()
        // Bound disk usage while retaining the previous segment for diagnosis.
        if (file.length() > 20 * 1024 * 1024) {
            file.copyTo(File(".logs/client-live.previous.log"), overwrite = true)
            file.writeText("")
        }
        file.appendText(text + "\n")
    }
}
