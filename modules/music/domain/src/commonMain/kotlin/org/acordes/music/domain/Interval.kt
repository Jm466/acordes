// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

/**
 * The distance between two notes, counted both in letters and in semitones.
 *
 * Both are needed to spell notes: the augmented fourth and the diminished fifth span six semitones, but above C they
 * are F♯ and G♭.
 *
 * @property number the interval's number, counting both ends: 1 for a unison, 3 for a third, 9 for a ninth.
 * @property semitones the interval's size.
 */
public data class Interval(
    public val number: Int,
    public val semitones: Int,
) {
    init {
        require(number >= 1) { "Interval number must be at least 1, but was $number" }
    }

    public companion object {
        /** 1: C to C. */
        public val UNISON: Interval = Interval(number = 1, semitones = 0)

        /** 2: C to D. */
        public val MAJOR_SECOND: Interval = Interval(number = 2, semitones = 2)

        /** ♭3: C to E♭. */
        public val MINOR_THIRD: Interval = Interval(number = 3, semitones = 3)

        /** 3: C to E. */
        public val MAJOR_THIRD: Interval = Interval(number = 3, semitones = 4)

        /** 4: C to F. */
        public val PERFECT_FOURTH: Interval = Interval(number = 4, semitones = 5)

        /** ♭5: C to G♭. */
        public val DIMINISHED_FIFTH: Interval = Interval(number = 5, semitones = 6)

        /** 5: C to G. */
        public val PERFECT_FIFTH: Interval = Interval(number = 5, semitones = 7)

        /** ♯5: C to G♯. */
        public val AUGMENTED_FIFTH: Interval = Interval(number = 5, semitones = 8)

        /** 6: C to A. */
        public val MAJOR_SIXTH: Interval = Interval(number = 6, semitones = 9)

        /** ♭7: C to B♭. */
        public val MINOR_SEVENTH: Interval = Interval(number = 7, semitones = 10)

        /** 7: C to B. */
        public val MAJOR_SEVENTH: Interval = Interval(number = 7, semitones = 11)

        /** 9: C to the D of the next octave. */
        public val MAJOR_NINTH: Interval = Interval(number = 9, semitones = 14)
    }
}
