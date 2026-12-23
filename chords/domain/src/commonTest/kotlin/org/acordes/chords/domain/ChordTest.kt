// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.PitchClass
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class ChordTest {
    @Test
    fun `every chord type is spelled correctly on C`() {
        val expected =
            mapOf(
                ChordType.MAJOR to "C E G",
                ChordType.MINOR to "C Eb G",
                ChordType.DOMINANT_SEVENTH to "C E G Bb",
                ChordType.MAJOR_SEVENTH to "C E G B",
                ChordType.MINOR_SEVENTH to "C Eb G Bb",
                ChordType.DIMINISHED to "C Eb Gb",
                ChordType.AUGMENTED to "C E G#",
                ChordType.SUSPENDED_SECOND to "C D G",
                ChordType.SUSPENDED_FOURTH to "C F G",
                ChordType.SIXTH to "C E G A",
                ChordType.NINTH to "C E G Bb D",
                ChordType.ADDED_NINTH to "C E G D",
                ChordType.HALF_DIMINISHED to "C Eb Gb Bb",
            )

        assertEquals(expected, ChordType.entries.associateWith { spell("C", it) })
    }

    @Test
    fun `major chords follow the spelling of each root in the selector`() {
        val expected =
            mapOf(
                "C" to "C E G",
                "C#" to "C# E# G#",
                "Db" to "Db F Ab",
                "D" to "D F# A",
                "D#" to "D# F## A#",
                "Eb" to "Eb G Bb",
                "E" to "E G# B",
                "F" to "F A C",
                "F#" to "F# A# C#",
                "Gb" to "Gb Bb Db",
                "G" to "G B D",
                "G#" to "G# B# D#",
                "Ab" to "Ab C Eb",
                "A" to "A C# E",
                "A#" to "A# C## E#",
                "Bb" to "Bb D F",
                "B" to "B D# F#",
            )

        assertEquals(expected, expected.keys.associateWith { spell(it, ChordType.MAJOR) })
    }

    @Test
    fun `flat roots can need double flats`() {
        assertEquals("Gb Bbb Dbb", spell("Gb", ChordType.DIMINISHED))
        assertEquals("Db Fb Abb Cb", spell("Db", ChordType.HALF_DIMINISHED))
    }

    @Test
    fun `C sharp and D flat chords of every type differ in spelling but not in sound`() {
        ChordType.entries.forEach { type ->
            val cSharp = Chord(noteOf("C#"), type)
            val dFlat = Chord(noteOf("Db"), type)

            assertNotEquals(cSharp, dFlat)
            assertEquals(emptySet(), cSharp.notes.intersect(dFlat.notes.toSet()), "Shared spelling in $type")
            assertEquals(cSharp.pitchClasses, dFlat.pitchClasses, "Different sound in $type")
        }
    }

    @Test
    fun `chords with the same notes share their pitch classes`() {
        val cSixth = Chord(noteOf("C"), ChordType.SIXTH)
        val aMinorSeventh = Chord(noteOf("A"), ChordType.MINOR_SEVENTH)

        assertEquals(setOf(0, 4, 7, 9).map { PitchClass.of(it) }.toSet(), cSixth.pitchClasses)
        assertEquals(cSixth.pitchClasses, aMinorSeventh.pitchClasses)
    }

    private fun spell(
        root: String,
        type: ChordType,
    ): String =
        Chord(noteOf(root), type).notes.joinToString(" ") { note ->
            val sign = if (note.accidental.semitones > 0) "#" else "b"
            note.letter.name + sign.repeat(abs(note.accidental.semitones))
        }

    private fun noteOf(name: String): Note =
        Note(
            letter = Letter.valueOf(name.take(1)),
            accidental = Accidental(name.count { it == '#' } - name.count { it == 'b' }),
        )
}
