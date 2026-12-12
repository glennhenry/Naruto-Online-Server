package game.assets.common

import encore.fancam.Fancam
import encore.venue.Venue
import java.io.File

/**
 * Provides query for basic client assets requirement such as
 * entry and resource CFG.
 */
object ClientAssets {
    val assetsDir = File(BaseAssetsDir)
    private val buildDirectory = File(assetsDir, Venue.custom.version)
    val entrySwf: File = File(buildDirectory, "entry.swf")

    val resourceCfg: File = run {
        // resource.cfg by default exist in the same directory as entry.swf
        val inBuildDir = File(buildDirectory, "resource.cfg")

        // if it is missing, try checking in the workspace
        if (!inBuildDir.isFile) {
            return@run File("workspace/resource.cfg")
        }
        inBuildDir
    }

    /**
     * Check the existence of the current version of assets (entry and resource.cfg).
     */
    fun checkAssets() {
        if (!entrySwf.isFile) {
            Fancam.warn {
                "Couldn't find 'entry.swf'. " +
                        "The game can't run without it - do you have the entry.swf " +
                        "of the declared venue.xml version ${Venue.custom.version} and other game assets?"
            }
        }
        if (!resourceCfg.isFile) {
            Fancam.warn {
                "Couldn't find 'resource.cfg'. " +
                        "The game can't run without it - do you have the resource.cfg " +
                        "of the declared venue.xml version ${Venue.custom.version} and other game assets?"
            }
        }
    }
}

/**
 * Base CDN URL of Naruto Online only needed to download assets.
 */
val BaseCdnUrl by lazy {
    if (!Venue.isInitialized()) {
        Venue.prepare()
    }
    Venue.custom.cdnUrl
}

/**
 * The base path for local assets directory.
 * This path is before each assets' version tag.
 */
val BaseAssetsDir by lazy {
    if (!Venue.isInitialized()) {
        Venue.prepare()
    }
    Venue.custom.assetsDir
}
