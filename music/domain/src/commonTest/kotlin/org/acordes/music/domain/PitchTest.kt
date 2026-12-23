// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PitchTest {
    @Test
    fun `reference pitches have their standard MIDI numbers`() {
        assertEquals(60, Pitch.of(Note(Letter.C), octave = 4).midiNumber)
        assertEquals(69, Pitch.of(Note(Letter.A), octave = 4).midiNumber)
        assertEquals(0, Pitch.of(Note(Letter.C), octave = -1).midiNumber)
    }

    @Test
    fun `the octave belongs to the letter and not to the sound`() {
        assertEquals(
            Pitch.of(Note(Letter.B), octave = 3),
            Pitch.of(Note(Letter.C, Accidental.FLAT), octave = 4),
        )
        assertEquals(
            Pitch.of(Note(Letter.C), octave = 4),
            Pitch.of(Note(Letter.B, Accidental.SHARP), octave = 3),
        )
    }

    @Test
    fun `adding semitones moves the pitch up or down`() {
        val e2 = Pitch.of(Note(Letter.E), octave = 2)

        assertEquals(Pitch.of(Note(Letter.A), octave = 2), e2 + 5)
        assertEquals(Pitch.of(Note(Letter.D), octave = 2), e2 + -2)
    }

    @Test
    fun `the pitch class ignores the octave`() {
        assertEquals(Note(Letter.E).pitchClass, Pitch.of(Note(Letter.E), octave = 2).pitchClass)
        assertEquals(Note(Letter.E).pitchClass, Pitch.of(Note(Letter.E), octave = 4).pitchClass)
    }

    @Test
    fun `pitches are ordered by height`() {
        assertTrue(Pitch.of(Note(Letter.C), octave = 4) < Pitch.of(Note(Letter.G), octave = 4))
        assertTrue(Pitch.of(Note(Letter.C), octave = 5) > Pitch.of(Note(Letter.G), octave = 4))
    }
}
