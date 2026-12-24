// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordType
import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import kotlin.test.Test
import kotlin.test.assertEquals

class ChordNamesTest {
    private val c = Note(Letter.C)

    @Test
    fun `every chord type with the default symbols`() {
        val expected =
            mapOf(
                ChordType.MAJOR to "C",
                ChordType.MINOR to "Cm",
                ChordType.DOMINANT_SEVENTH to "C7",
                ChordType.MAJOR_SEVENTH to "Cmaj7",
                ChordType.MINOR_SEVENTH to "Cm7",
                ChordType.DIMINISHED to "Cdim",
                ChordType.AUGMENTED to "Caug",
                ChordType.SUSPENDED_SECOND to "Csus2",
                ChordType.SUSPENDED_FOURTH to "Csus4",
                ChordType.SIXTH to "C6",
                ChordType.NINTH to "C9",
                ChordType.ADDED_NINTH to "Cadd9",
                ChordType.HALF_DIMINISHED to "Cm7♭5",
            )

        assertEquals(expected, ChordType.entries.associateWith { Chord(c, it).nameIn(NamingSystem.ENGLISH) })
    }

    @Test
    fun `the alternative symbols of each quality`() {
        val style =
            ChordSymbolStyle(
                majorSeventh = MajorSeventhSymbol.TRIANGLE,
                minor = MinorSymbol.MINUS,
                diminished = DiminishedSymbol.DEGREE,
                augmented = AugmentedSymbol.PLUS,
                halfDiminished = HalfDiminishedSymbol.SLASHED_O,
            )
        val types =
            listOf(
                ChordType.MAJOR_SEVENTH,
                ChordType.MINOR,
                ChordType.MINOR_SEVENTH,
                ChordType.DIMINISHED,
                ChordType.AUGMENTED,
                ChordType.HALF_DIMINISHED,
            )

        val names = types.map { Chord(c, it).nameIn(NamingSystem.ENGLISH, style) }

        assertEquals(listOf("CΔ7", "C−", "C−7", "C°", "C+", "Cø"), names)
    }

    @Test
    fun `the other symbols of the major seventh and the minor`() {
        val style = ChordSymbolStyle(majorSeventh = MajorSeventhSymbol.SEVEN_M, minor = MinorSymbol.MIN)

        assertEquals("C7M", Chord(c, ChordType.MAJOR_SEVENTH).nameIn(NamingSystem.ENGLISH, style))
        assertEquals("Cmin7", Chord(c, ChordType.MINOR_SEVENTH).nameIn(NamingSystem.ENGLISH, style))
    }

    @Test
    fun `solfège separates the root from the symbol with a space`() {
        val dFlat = Note(Letter.D, Accidental.FLAT)

        assertEquals("Do m7", Chord(c, ChordType.MINOR_SEVENTH).nameIn(NamingSystem.SOLFEGE))
        assertEquals("Re♭ maj7", Chord(dFlat, ChordType.MAJOR_SEVENTH).nameIn(NamingSystem.SOLFEGE))
    }

    @Test
    fun `a major chord in solfège has no trailing space`() {
        assertEquals("Do", Chord(c, ChordType.MAJOR).nameIn(NamingSystem.SOLFEGE))
    }

    @Test
    fun `German joins its root names and the symbol`() {
        val fSharp = Note(Letter.F, Accidental.SHARP)
        val bFlat = Note(Letter.B, Accidental.FLAT)

        assertEquals("Fism7", Chord(fSharp, ChordType.MINOR_SEVENTH).nameIn(NamingSystem.GERMAN))
        assertEquals("B7", Chord(bFlat, ChordType.DOMINANT_SEVENTH).nameIn(NamingSystem.GERMAN))
        assertEquals("H", Chord(Note(Letter.B), ChordType.MAJOR).nameIn(NamingSystem.GERMAN))
    }
}
