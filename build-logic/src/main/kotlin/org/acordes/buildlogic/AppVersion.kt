// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.buildlogic

private const val MAJOR_WEIGHT = 10_000
private const val MINOR_WEIGHT = 100

/** A `MAJOR.MINOR.PATCH` version and the Android version code derived from it (decision 0036). */
internal class AppVersion(
    val name: String,
) {
    val code: Int

    init {
        val match =
            requireNotNull(Regex("""(\d+)\.(\d{1,2})\.(\d{1,2})""").matchEntire(name)) {
                "acordes.version must be MAJOR.MINOR.PATCH, with MINOR and PATCH below 100, but is '$name'"
            }
        val (major, minor, patch) = match.destructured
        code = major.toInt() * MAJOR_WEIGHT + minor.toInt() * MINOR_WEIGHT + patch.toInt()
    }
}
