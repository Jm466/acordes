// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.instruments.domain

import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.Pitch
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class TuningTest {
    private val baritoneUkulele =
        Tuning(
            listOf(
                Pitch.of(Note(Letter.D), octave = 3),
                Pitch.of(Note(Letter.G), octave = 3),
                Pitch.of(Note(Letter.B), octave = 3),
                Pitch.of(Note(Letter.E), octave = 4),
            ),
        )

    @Test
    fun `a capo raises every course of any tuning by its fret`() {
        val expected =
            Tuning(
                listOf(
                    Pitch.of(Note(Letter.E), octave = 3),
                    Pitch.of(Note(Letter.A), octave = 3),
                    Pitch.of(Note(Letter.C), octave = 4) + 1,
                    Pitch.of(Note(Letter.F), octave = 4) + 1,
                ),
            )

        assertEquals(expected, baritoneUkulele.withCapo(fret = 2))
    }

    @Test
    fun `a capo on fret 0 leaves the tuning unchanged`() {
        assertEquals(baritoneUkulele, baritoneUkulele.withCapo(fret = 0))
    }

    @Test
    fun `a negative capo fret is rejected`() {
        assertFailsWith<IllegalArgumentException> { baritoneUkulele.withCapo(fret = -1) }
    }

    @Test
    fun `a tuning without courses is rejected`() {
        assertFailsWith<IllegalArgumentException> { Tuning(emptyList()) }
    }
}
