// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class NoteTest {
    @Test
    fun `natural notes have the pitch classes of the C major scale`() {
        assertEquals(
            listOf(0, 2, 4, 5, 7, 9, 11),
            Letter.entries.map { Note(it).pitchClass.semitones },
        )
    }

    @Test
    fun `C sharp and D flat are different notes with the same sound`() {
        val cSharp = Note(Letter.C, Accidental.SHARP)
        val dFlat = Note(Letter.D, Accidental.FLAT)

        assertNotEquals(cSharp, dFlat)
        assertEquals(cSharp.pitchClass, dFlat.pitchClass)
    }

    @Test
    fun `accidentals that cross the octave keep a valid pitch class`() {
        assertEquals(Note(Letter.C).pitchClass, Note(Letter.B, Accidental.SHARP).pitchClass)
        assertEquals(Note(Letter.B).pitchClass, Note(Letter.C, Accidental.FLAT).pitchClass)
    }

    @Test
    fun `double accidentals move the note two semitones`() {
        assertEquals(Note(Letter.G).pitchClass, Note(Letter.F, Accidental.DOUBLE_SHARP).pitchClass)
        assertEquals(Note(Letter.A).pitchClass, Note(Letter.B, Accidental.DOUBLE_FLAT).pitchClass)
    }

    @Test
    fun `an interval is spelled with the letter its number requires`() {
        assertEquals(Note(Letter.F, Accidental.SHARP), Note(Letter.C) + Interval(number = 4, semitones = 6))
        assertEquals(Note(Letter.G, Accidental.FLAT), Note(Letter.C) + Interval.DIMINISHED_FIFTH)
    }

    @Test
    fun `the spelling of the lower note carries over to the upper one`() {
        assertEquals(
            Note(Letter.E, Accidental.SHARP),
            Note(Letter.C, Accidental.SHARP) + Interval.MAJOR_THIRD,
        )
        assertEquals(Note(Letter.F), Note(Letter.D, Accidental.FLAT) + Interval.MAJOR_THIRD)
    }

    @Test
    fun `intervals can cross one or more octaves`() {
        assertEquals(Note(Letter.D, Accidental.SHARP), Note(Letter.B) + Interval.MAJOR_THIRD)
        assertEquals(Note(Letter.C, Accidental.SHARP), Note(Letter.B) + Interval.MAJOR_NINTH)
        assertEquals(Note(Letter.B), Note(Letter.B) + Interval(number = 15, semitones = 24))
    }

    @Test
    fun `notes beyond double accidentals can be spelled`() {
        assertEquals(
            Note(Letter.D, Accidental(semitones = 3)),
            Note(Letter.B, Accidental.DOUBLE_SHARP) + Interval.MAJOR_THIRD,
        )
    }
}
