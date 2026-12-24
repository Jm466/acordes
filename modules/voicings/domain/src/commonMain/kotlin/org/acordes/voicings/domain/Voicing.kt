// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

/**
 * A way of playing a chord.
 *
 * @property frets the fret of each course, in the order of the tuning's courses: 0 for an open course and null for a
 * muted one. Frets are counted from the capo.
 * @property fingering which finger presses each course.
 * @property isComplete whether every note of the chord sounds.
 */
public data class Voicing(
    public val frets: List<Int?>,
    public val fingering: Fingering,
    public val isComplete: Boolean,
) {
    /** The frets that are pressed, without open or muted courses. */
    public val pressedFrets: List<Int>
        get() = frets.filterNotNull().filter { it > 0 }

    /** Whether any course sounds open. */
    public val hasOpenCourses: Boolean
        get() = 0 in frets
}
