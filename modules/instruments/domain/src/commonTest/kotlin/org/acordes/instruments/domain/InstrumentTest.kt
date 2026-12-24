// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.instruments.domain

import org.acordes.music.domain.Pitch
import kotlin.test.Test
import kotlin.test.assertEquals

class InstrumentTest {
    @Test
    fun `the guitar has six single strings tuned E2 A2 D3 G3 B3 E4`() {
        assertEquals(tuningOf(40, 45, 50, 55, 59, 64), Instrument.GUITAR.standardTuning)
        assertEquals(1, Instrument.GUITAR.stringsPerCourse)
    }

    @Test
    fun `the laud has six double courses tuned G sharp 2 to A4`() {
        assertEquals(tuningOf(44, 49, 54, 59, 64, 69), Instrument.LAUD.standardTuning)
        assertEquals(2, Instrument.LAUD.stringsPerCourse)
    }

    @Test
    fun `the bandurria has six double courses tuned G sharp 3 to A5`() {
        assertEquals(tuningOf(56, 61, 66, 71, 76, 81), Instrument.BANDURRIA.standardTuning)
        assertEquals(2, Instrument.BANDURRIA.stringsPerCourse)
    }

    @Test
    fun `the ukulele has four single strings in re-entrant tuning G4 C4 E4 A4`() {
        assertEquals(tuningOf(67, 60, 64, 69), Instrument.UKULELE.standardTuning)
        assertEquals(1, Instrument.UKULELE.stringsPerCourse)
    }

    @Test
    fun `the laud sounds an octave below the bandurria`() {
        assertEquals(
            Instrument.BANDURRIA.standardTuning.courses,
            Instrument.LAUD.standardTuning.courses
                .map { it + 12 },
        )
    }

    @Test
    fun `the default span depends on the instrument`() {
        assertEquals(
            mapOf(
                Instrument.GUITAR to 4,
                Instrument.LAUD to 4,
                Instrument.BANDURRIA to 5,
                Instrument.UKULELE to 5,
            ),
            Instrument.entries.associateWith { it.defaultMaxSpan },
        )
    }

    @Test
    fun `positions are searched up to fret 12 on every instrument`() {
        assertEquals(setOf(12), Instrument.entries.map { it.highestFret }.toSet())
    }

    private fun tuningOf(vararg midiNumbers: Int): Tuning = Tuning(midiNumbers.map { Pitch(it) })
}
