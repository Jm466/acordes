// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.Pitch
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ChordIdentificationTest {
    private val c = Note(Letter.C)
    private val e = Note(Letter.E)
    private val g = Note(Letter.G)
    private val a = Note(Letter.A)
    private val bFlat = Note(Letter.B, Accidental.FLAT)

    @Test
    fun `the open C major shape is C major`() {
        // x32010 on guitar: C3 E3 G3 C4 E4.
        val pitches = listOf(c at 3, e at 3, g at 3, c at 4, e at 4)

        assertEquals(listOf(ChordCandidate(Chord(c, ChordType.MAJOR), isComplete = true)), identifyChords(pitches))
    }

    @Test
    fun `a seventh chord without its fifth is found and marked incomplete`() {
        // x32310 on guitar: C3 E3 B♭3 C4 E4, without the G.
        val pitches = listOf(c at 3, e at 3, bFlat at 3, c at 4, e at 4)

        assertEquals(
            listOf(ChordCandidate(Chord(c, ChordType.DOMINANT_SEVENTH), isComplete = false)),
            identifyChords(pitches),
        )
    }

    @Test
    fun `the root in the bass decides which of two chords with the same notes comes first`() {
        val withCInBass = identifyChords(listOf(c at 3, e at 3, g at 3, a at 3))
        val withAInBass = identifyChords(listOf(a at 2, c at 3, e at 3, g at 3))

        val c6 = Chord(c, ChordType.SIXTH)
        val am7 = Chord(a, ChordType.MINOR_SEVENTH)
        assertEquals(listOf(c6, am7), withCInBass.map { it.chord })
        assertEquals(listOf(am7, c6), withAInBass.map { it.chord })
    }

    @Test
    fun `without the root in the bass, complete chords come first`() {
        // C E A: A minor, complete, or C6 without its fifth.
        val withEInBass = identifyChords(listOf(e at 3, a at 3, c at 4))

        assertEquals(
            listOf(
                ChordCandidate(Chord(a, ChordType.MINOR), isComplete = true),
                ChordCandidate(Chord(c, ChordType.SIXTH), isComplete = false),
            ),
            withEInBass,
        )
    }

    @Test
    fun `the root in the bass matters more than being complete`() {
        val withCInBass = identifyChords(listOf(c at 3, e at 3, a at 3))

        assertEquals(
            listOf(Chord(c, ChordType.SIXTH), Chord(a, ChordType.MINOR)),
            withCInBass.map { it.chord },
        )
    }

    @Test
    fun `among complete chords without the root in the bass, the simpler type comes first`() {
        // C E G A with E in the bass: A minor seventh is declared before the sixth.
        val withEInBass = identifyChords(listOf(e at 3, g at 3, a at 3, c at 4))

        assertEquals(
            listOf(Chord(a, ChordType.MINOR_SEVENTH), Chord(c, ChordType.SIXTH)),
            withEInBass.map { it.chord },
        )
    }

    @Test
    fun `a triad without its fifth is not a chord`() {
        assertEquals(emptyList(), identifyChords(listOf(c at 3, e at 3, c at 4)))
    }

    @Test
    fun `an altered fifth cannot be left out`() {
        // C E♭ B♭ is C half-diminished without its G♭, which is its character.
        val withoutFlatFifth = listOf(c at 3, Note(Letter.E, Accidental.FLAT) at 3, bFlat at 3)

        assertTrue(identifyChords(withoutFlatFifth).none { it.chord.type == ChordType.HALF_DIMINISHED })
    }

    @Test
    fun `a note outside every chord gives no candidate`() {
        val cluster = listOf(c at 3, Note(Letter.C, Accidental.SHARP) at 3, Note(Letter.D) at 3)

        assertEquals(emptyList(), identifyChords(cluster))
    }

    @Test
    fun `no sounding note gives no candidate`() {
        assertEquals(emptyList(), identifyChords(emptyList()))
    }

    @Test
    fun `roots are spelled with the chosen spelling`() {
        // B♭ D F: B♭ major, whose root the alternative spelling calls A♯.
        val pitches = listOf(bFlat at 2, Note(Letter.D) at 3, Note(Letter.F) at 3)

        val common = identifyChords(pitches, RootSpelling.COMMON).single().chord
        val alternative = identifyChords(pitches, RootSpelling.ALTERNATIVE).single().chord

        assertEquals(bFlat, common.root)
        assertEquals(Note(Letter.A, Accidental.SHARP), alternative.root)
        assertEquals(ChordType.MAJOR, alternative.type)
    }

    private infix fun Note.at(octave: Int): Pitch = Pitch.of(this, octave)
}
