// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.instruments.domain

import org.acordes.music.domain.Pitch

/**
 * The pitch of each open course of an instrument. Any pitches are valid, including alternative tunings.
 *
 * @property courses the open pitches in the order of the courses on the neck, starting with the one players call the
 * last (the 6th on a guitar). It is not always the order of pitch: the ukulele's 4th course is higher than its 3rd.
 */
public data class Tuning(
    public val courses: List<Pitch>,
) {
    init {
        require(courses.isNotEmpty()) { "A tuning needs at least one course" }
    }

    /**
     * Returns the tuning that sounds with a capo on [fret], which becomes the new nut. Fret 0 means no capo.
     */
    public fun withCapo(fret: Int): Tuning {
        require(fret >= 0) { "Capo fret must not be negative, but was $fret" }
        return Tuning(courses.map { it + fret })
    }
}
