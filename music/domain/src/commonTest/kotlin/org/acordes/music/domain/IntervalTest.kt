// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class IntervalTest {
    @Test
    fun `named intervals above C reach the notes they are named after`() {
        val expected =
            mapOf(
                Interval.UNISON to Note(Letter.C),
                Interval.MAJOR_SECOND to Note(Letter.D),
                Interval.MINOR_THIRD to Note(Letter.E, Accidental.FLAT),
                Interval.MAJOR_THIRD to Note(Letter.E),
                Interval.PERFECT_FOURTH to Note(Letter.F),
                Interval.DIMINISHED_FIFTH to Note(Letter.G, Accidental.FLAT),
                Interval.PERFECT_FIFTH to Note(Letter.G),
                Interval.AUGMENTED_FIFTH to Note(Letter.G, Accidental.SHARP),
                Interval.MAJOR_SIXTH to Note(Letter.A),
                Interval.MINOR_SEVENTH to Note(Letter.B, Accidental.FLAT),
                Interval.MAJOR_SEVENTH to Note(Letter.B),
                Interval.MAJOR_NINTH to Note(Letter.D),
            )

        assertEquals(expected, expected.mapValues { (interval, _) -> Note(Letter.C) + interval })
    }

    @Test
    fun `an interval number below a unison is rejected`() {
        assertFailsWith<IllegalArgumentException> { Interval(number = 0, semitones = 0) }
    }
}
