// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.core

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordCandidate
import org.acordes.chords.domain.ChordType
import org.acordes.chords.domain.RootSpelling
import org.acordes.instruments.domain.Instrument
import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class IdentifyChordTest {
    private val identify = IdentifyChord()
    private val guitar = Instrument.GUITAR.standardTuning

    @Test
    fun `the open C major shape on guitar is C major`() {
        val found = identify(guitar, capo = 0, frets = listOf(null, 3, 2, 0, 1, 0))

        assertEquals(listOf(ChordCandidate(Chord(Note(Letter.C), ChordType.MAJOR), isComplete = true)), found)
    }

    @Test
    fun `the usual C7 shape is C7 without its fifth`() {
        val found = identify(guitar, capo = 0, frets = listOf(null, 3, 2, 3, 1, 0))

        assertEquals(
            listOf(ChordCandidate(Chord(Note(Letter.C), ChordType.DOMINANT_SEVENTH), isComplete = false)),
            found,
        )
    }

    @Test
    fun `with a capo it names the chord that sounds`() {
        // The G shape 320003 with a capo on fret 2 sounds A major.
        val found = identify(guitar, capo = 2, frets = listOf(3, 2, 0, 0, 0, 3))

        assertEquals(Chord(Note(Letter.A), ChordType.MAJOR), found.first().chord)
    }

    @Test
    fun `the bass is the lowest sound, not the first course`() {
        // 0003 on ukulele sounds G4 C4 E4 C5: C major with C in the bass.
        val found = identify(Instrument.UKULELE.standardTuning, capo = 0, frets = listOf(0, 0, 0, 3))

        assertEquals(Chord(Note(Letter.C), ChordType.MAJOR), found.first().chord)
    }

    @Test
    fun `roots follow the chosen spelling`() {
        // x13331 is B♭ major, or A♯ major with the alternative spelling.
        val frets = listOf(null, 1, 3, 3, 3, 1)

        val found = identify(tuning = guitar, capo = 0, frets = frets, spelling = RootSpelling.ALTERNATIVE)

        assertEquals(Note(Letter.A, Accidental.SHARP), found.single().chord.root)
    }

    @Test
    fun `all courses muted give no chord`() {
        assertEquals(emptyList(), identify(guitar, capo = 0, frets = List(6) { null }))
    }

    @Test
    fun `a fretting with another number of courses is rejected`() {
        assertFailsWith<IllegalArgumentException> { identify(guitar, capo = 0, frets = listOf(0, 0, 0, 0)) }
    }

    @Test
    fun `a negative fret is rejected`() {
        assertFailsWith<IllegalArgumentException> { identify(guitar, capo = 0, frets = listOf(-1, 0, 0, 0, 0, 0)) }
    }
}
