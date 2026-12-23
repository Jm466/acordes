// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

/**
 * One finger lying across neighbouring courses. Courses inside it can be pressed higher up by other fingers.
 *
 * @property fret the fret it presses, counted from the capo.
 * @property courses the indices of the first and last course that the barre makes sound, and all between them.
 */
public data class Barre(
    public val fret: Int,
    public val courses: IntRange,
)
