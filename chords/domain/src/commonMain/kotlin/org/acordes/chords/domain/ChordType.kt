// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Interval

/**
 * The supported chord types.
 *
 * @property intervals the chord's formula: the interval from the root to each of its notes, starting with the root.
 */
public enum class ChordType(
    public val intervals: List<Interval>,
) {
    MAJOR(listOf(Interval.UNISON, Interval.MAJOR_THIRD, Interval.PERFECT_FIFTH)),
    MINOR(listOf(Interval.UNISON, Interval.MINOR_THIRD, Interval.PERFECT_FIFTH)),
    DOMINANT_SEVENTH(listOf(Interval.UNISON, Interval.MAJOR_THIRD, Interval.PERFECT_FIFTH, Interval.MINOR_SEVENTH)),
    MAJOR_SEVENTH(listOf(Interval.UNISON, Interval.MAJOR_THIRD, Interval.PERFECT_FIFTH, Interval.MAJOR_SEVENTH)),
    MINOR_SEVENTH(listOf(Interval.UNISON, Interval.MINOR_THIRD, Interval.PERFECT_FIFTH, Interval.MINOR_SEVENTH)),
    DIMINISHED(listOf(Interval.UNISON, Interval.MINOR_THIRD, Interval.DIMINISHED_FIFTH)),
    AUGMENTED(listOf(Interval.UNISON, Interval.MAJOR_THIRD, Interval.AUGMENTED_FIFTH)),
    SUSPENDED_SECOND(listOf(Interval.UNISON, Interval.MAJOR_SECOND, Interval.PERFECT_FIFTH)),
    SUSPENDED_FOURTH(listOf(Interval.UNISON, Interval.PERFECT_FOURTH, Interval.PERFECT_FIFTH)),
    SIXTH(listOf(Interval.UNISON, Interval.MAJOR_THIRD, Interval.PERFECT_FIFTH, Interval.MAJOR_SIXTH)),
    NINTH(
        listOf(
            Interval.UNISON,
            Interval.MAJOR_THIRD,
            Interval.PERFECT_FIFTH,
            Interval.MINOR_SEVENTH,
            Interval.MAJOR_NINTH,
        ),
    ),
    ADDED_NINTH(listOf(Interval.UNISON, Interval.MAJOR_THIRD, Interval.PERFECT_FIFTH, Interval.MAJOR_NINTH)),
    HALF_DIMINISHED(listOf(Interval.UNISON, Interval.MINOR_THIRD, Interval.DIMINISHED_FIFTH, Interval.MINOR_SEVENTH)),
}
