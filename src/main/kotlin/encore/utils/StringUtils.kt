package encore.utils

/**
 * Break the string into multiple lines.
 *
 * For example, `string.breakIntoLines(maxCharsEachLine=5, lineIndent=2)`
 * transforms into:
 * ```
 * abcdefghijklmnopqrstuvwxyz (len=26)
 *
 * abcde
 *   fghij
 *   klmno
 *   pqrst
 *   uvwxy
 *   z
 * ```
 *
 * @param maxCharsEachLine the max chars for each line.
 * @param lineIndent optional amount of spaces to put on each newline.
 */
fun String.breakIntoLines(maxCharsEachLine: Int, lineIndent: Int = 0): String {
    require(maxCharsEachLine > 0)
    val result = StringBuilder(length + length / maxCharsEachLine)

    var start = 0
    while (start < length) {
        val end = minOf(start + maxCharsEachLine, length)
        if (start != 0 && lineIndent != 0) {
            result.append(" ".repeat(lineIndent))
        }
        result.append(this, start, end)
        if (end < length) {
            result.append('\n')
        }
        start = end
    }

    return result.toString()
}

/**
 * Generate a random string of [length] from [pool].
 */
fun randomString(length: Int, pool: List<Char> = ('a'..'z').toList()): String {
    return buildString(length) {
        repeat(length) { append(pool.random()) }
    }
}

/**
 * Ensure the following strings starts with HTTP declaration.
 * @param useHttps
 */
fun String.ensureHttp(useHttps: Boolean = true): String {
    val trimmed = this.trim()
    return when {
        trimmed.startsWith("https://", ignoreCase = true) -> if (useHttps) trimmed else "http://" + trimmed.substring(8)
        trimmed.startsWith("http://", ignoreCase = true) -> if (useHttps) "https://" + trimmed.substring(7) else trimmed
        else -> if (useHttps) "https://$trimmed" else "http://$trimmed"
    }
}
