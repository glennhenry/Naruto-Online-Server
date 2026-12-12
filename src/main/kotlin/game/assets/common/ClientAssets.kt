package game.assets.common

import encore.venue.Venue
import java.io.File

internal object ClientAssets {
    val directory = File(BaseAssetsDir)

    val entry: File
        get() = File(buildDirectory, "entry.swf")

    val catalog: File by lazy {
        val versioned = File(buildDirectory, "resource.cfg")
        // Support the existing layout for the original English build.
        if (!versioned.isFile && Venue.custom.version == "EN_NarutoAlpha9.62Build301") {
            File("workspace/resource.cfg")
        } else {
            versioned
        }
    }

    private val buildDirectory: File
        get() = File(directory, Venue.custom.version)
}
