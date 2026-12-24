// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordType
import org.acordes.chords.domain.RootSpelling
import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.PitchClass
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ChordSearchTest {
    private val c = Note(Letter.C)
    private val cMinorSeventh = Chord(c, ChordType.MINOR_SEVENTH)

    @Test
    fun `a solfège name is found with or without a space`() {
        assertEquals(cMinorSeventh, searchChord("Do m7", NamingSystem.SOLFEGE))
        assertEquals(cMinorSeventh, searchChord("Dom7", NamingSystem.SOLFEGE))
        assertEquals(cMinorSeventh, searchChord("  do   m 7 ", NamingSystem.SOLFEGE))
    }

    @Test
    fun `names of any system are found, whatever the chosen one`() {
        assertEquals(cMinorSeventh, searchChord("Cm7", NamingSystem.SOLFEGE))
        assertEquals(cMinorSeventh, searchChord("Do m7", NamingSystem.ENGLISH))
        assertEquals(
            Chord(Note(Letter.F, Accidental.SHARP), ChordType.MINOR),
            searchChord("Fism", NamingSystem.ENGLISH),
        )
    }

    @Test
    fun `accidentals may be signs or the letters that replace them`() {
        val bFlatMajor = Chord(Note(Letter.B, Accidental.FLAT), ChordType.MAJOR)
        val cSharpMinor = Chord(Note(Letter.C, Accidental.SHARP), ChordType.MINOR)

        assertEquals(bFlatMajor, searchChord("Si♭", NamingSystem.SOLFEGE))
        assertEquals(bFlatMajor, searchChord("Sib", NamingSystem.SOLFEGE))
        assertEquals(bFlatMajor, searchChord("Bb", NamingSystem.ENGLISH))
        assertEquals(cSharpMinor, searchChord("C♯m", NamingSystem.ENGLISH))
        assertEquals(cSharpMinor, searchChord("Do#m", NamingSystem.ENGLISH))
    }

    @Test
    fun `case does not matter`() {
        assertEquals(cMinorSeventh, searchChord("DO M7", NamingSystem.SOLFEGE))
        assertEquals(Chord(c, ChordType.MAJOR_SEVENTH), searchChord("CMAJ7", NamingSystem.ENGLISH))
    }

    @Test
    fun `every root name that nameIn writes is found again, in every system`() {
        val roots =
            RootSpelling.entries.flatMap { spelling ->
                (0..<PitchClass.COUNT).map { spelling.noteOf(PitchClass(it)) }
            }

        for (system in NamingSystem.entries) {
            for (root in roots) {
                val chord = Chord(root, ChordType.DOMINANT_SEVENTH)
                assertEquals(chord, searchChord(chord.nameIn(system), system), "${chord.nameIn(system)} in $system")
            }
        }
    }

    @Test
    fun `every symbol of every style is found again`() {
        val styles =
            listOf(
                ChordSymbolStyle(),
                ChordSymbolStyle(
                    majorSeventh = MajorSeventhSymbol.TRIANGLE,
                    minor = MinorSymbol.MINUS,
                    diminished = DiminishedSymbol.DEGREE,
                    augmented = AugmentedSymbol.PLUS,
                    halfDiminished = HalfDiminishedSymbol.SLASHED_O,
                ),
                ChordSymbolStyle(majorSeventh = MajorSeventhSymbol.SEVEN_M, minor = MinorSymbol.MIN),
            )

        for (style in styles) {
            for (type in ChordType.entries) {
                val name = Chord(c, type).nameIn(NamingSystem.ENGLISH, style)
                assertEquals(Chord(c, type), searchChord(name, NamingSystem.ENGLISH), name)
            }
        }
    }

    @Test
    fun `usual variants of the symbols are also found`() {
        val variants =
            mapOf(
                "C-" to ChordType.MINOR,
                "C-7" to ChordType.MINOR_SEVENTH,
                "CΔ" to ChordType.MAJOR_SEVENTH,
                "Cº" to ChordType.DIMINISHED,
                "Cm7b5" to ChordType.HALF_DIMINISHED,
                "Cmin7♭5" to ChordType.HALF_DIMINISHED,
                "Cø7" to ChordType.HALF_DIMINISHED,
            )

        assertEquals(variants, variants.mapValues { (name, _) -> searchChord(name, NamingSystem.ENGLISH)?.type })
    }

    @Test
    fun `B is B flat only when the chosen system is German`() {
        val b = Chord(Note(Letter.B), ChordType.MAJOR)
        val bFlat = Chord(Note(Letter.B, Accidental.FLAT), ChordType.MAJOR)

        assertEquals(bFlat, searchChord("B", NamingSystem.GERMAN))
        assertEquals(b, searchChord("B", NamingSystem.ENGLISH))
        assertEquals(b, searchChord("B", NamingSystem.SOLFEGE))
        assertEquals(b, searchChord("H", NamingSystem.ENGLISH))
    }

    @Test
    fun `German names that look like English ones with a suffix are read as German`() {
        assertEquals(Chord(Note(Letter.E, Accidental.FLAT), ChordType.MAJOR), searchChord("Es", NamingSystem.ENGLISH))
        assertEquals(
            Chord(Note(Letter.A), ChordType.SUSPENDED_FOURTH),
            searchChord("Asus4", NamingSystem.GERMAN),
        )
    }

    @Test
    fun `text that names no chord gives nothing`() {
        assertNull(searchChord("", NamingSystem.ENGLISH))
        assertNull(searchChord("Cmaj9", NamingSystem.ENGLISH))
        assertNull(searchChord("hello", NamingSystem.ENGLISH))
        assertNull(searchChord("m7", NamingSystem.ENGLISH))
    }
}
