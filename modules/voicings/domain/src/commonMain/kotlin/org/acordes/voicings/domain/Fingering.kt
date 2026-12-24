// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

/**
 * The fingers that press a voicing.
 *
 * @property fingers the finger on each course, from 1 (index) to 4 (little), or null if the course is not pressed.
 * @property barre the barre, if one finger presses several courses.
 */
public data class Fingering(
    public val fingers: List<Int?>,
    public val barre: Barre?,
) {
    /** How many fingers are used. A barre takes one. */
    public val fingerCount: Int
        get() = fingers.filterNotNull().distinct().size
}
