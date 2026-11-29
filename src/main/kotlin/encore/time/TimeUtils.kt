package encore.time

import java.text.SimpleDateFormat
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.DurationUnit

val basicDateFormatter = SimpleDateFormat("HH:mm:ss")
val preciseBasicDateFormatter = SimpleDateFormat("HH:mm:ss.SSS")
val detailedDateFormatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
val preciseDetailedDateFormatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS")

/**
 * Format this amount of milliseconds in seconds.
 *
 * e.g., `1,39s`
 */
fun Long.millisFormatInSeconds(): String {
    return this.milliseconds.toString(DurationUnit.SECONDS, decimals = 2)
}
