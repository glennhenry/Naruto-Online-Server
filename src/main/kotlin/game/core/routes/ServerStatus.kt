package game.core.routes

import java.util.UUID

/**
 * Global server-run status used to let the game page auto-reload when the
 * server restarts.
 *
 * [bootId] is generated once per JVM run, so it changes on every server start.
 * The game page (web/index.html) polls `GET /__boot` and reloads itself when it
 * observes a different boot id than the one it saw on first load.
 *
 * [socketReady] gates the `/__boot` response: the HTTP server (Ktor) starts a
 * few moments before the game socket (port 7777) is bound, so we only report a
 * boot id once BOTH are up. This avoids the page reloading too early and the
 * Flash client failing to connect to a socket that is not listening yet.
 */
object ServerStatus {
    val bootId: String = UUID.randomUUID().toString()

    @Volatile
    var socketReady: Boolean = false

    fun markSocketReady() {
        socketReady = true
    }
}