package game.i18n

import encore.fancam.Fancam
import java.io.File

/**
 * Provides network error messages for client based on particular translations.
 *
 * Each network message has a key written in English (e.g., `PortalDisabled`).
 *
 * To use the translation:
 * - Call [init] passing in translation file (e.g., `english.txt`) which contains
 *   all the key mapped into the translated language.
 * - Multiple [init] call with will overwrite the existing translations.
 *
 * Add a new translation key as a property in this object and
 * also add the translation in the respective translation text file.
 *
 * If a particular key is missing for other languages, that key itself will
 * be used by default.
 */
object Messages {
    private var translations = mutableMapOf<String, String>()

    fun init(translateFile: File) {
        translateFile.forEachLine {
            val [key, tl] = it.split("=")
            translations[key.trim()] = tl.trim()
        }
    }

    private fun find(key: String): String {
        val value = translations[key] ?: key
        if (key !in translations) Fancam.warn { "Key '$key' not found" }
        return value
    }

    val CharacterOrNameExists: String get() = find("CharacterOrNameExists")
    val CharacterRequired: String get() = find("CharacterRequired")
    val InvalidCharacterOrName: String get() = find("InvalidCharacterOrName")
    val LoginRequired: String get() = find("LoginRequired")
    val TaskOrEquipmentUnavailable: String get() = find("TaskOrEquipmentUnavailable")

    val PortalDisabled: String get() = find("PortalDisabled")
    val CannotReturnKonoha: String get() = find("CannotReturnKonoha")
}
