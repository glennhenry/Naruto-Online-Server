package game.assets.common

import encore.venue.Venue
import java.io.File

object ClientAssets {
    val directory = File(BaseAssetsDir)

    val entry: File
        get() = File(buildDirectory, "entry.swf")

    val catalog: File by lazy {
        val versioned = File(buildDirectory, "resource.cfg")
        // Support the existing layout for the original English build.
        if (!versioned.isFile && Venue.custom.version.startsWith("EN_NarutoAlpha")) {
            File("workspace/resource.cfg")
        } else {
            versioned
        }
    }

    private val buildDirectory: File
        get() = File(directory, Venue.custom.version)
}
