// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.PitchClass
import kotlin.test.Test
import kotlin.test.assertEquals

class RootSpellingTest {
    @Test
    fun `the common spelling uses the usual name of each note`() {
        val expected =
            listOf(
                Note(Letter.C),
                Note(Letter.C, Accidental.SHARP),
                Note(Letter.D),
                Note(Letter.E, Accidental.FLAT),
                Note(Letter.E),
                Note(Letter.F),
                Note(Letter.F, Accidental.SHARP),
                Note(Letter.G),
                Note(Letter.A, Accidental.FLAT),
                Note(Letter.A),
                Note(Letter.B, Accidental.FLAT),
                Note(Letter.B),
            )

        assertEquals(expected, allPitchClasses().map(RootSpelling.COMMON::noteOf))
    }

    @Test
    fun `the alternative spelling changes only the five altered notes`() {
        val common = allPitchClasses().map(RootSpelling.COMMON::noteOf)
        val alternative = allPitchClasses().map(RootSpelling.ALTERNATIVE::noteOf)

        val changed = common.zip(alternative).filter { (first, second) -> first != second }

        assertEquals(
            listOf(
                Note(Letter.C, Accidental.SHARP) to Note(Letter.D, Accidental.FLAT),
                Note(Letter.E, Accidental.FLAT) to Note(Letter.D, Accidental.SHARP),
                Note(Letter.F, Accidental.SHARP) to Note(Letter.G, Accidental.FLAT),
                Note(Letter.A, Accidental.FLAT) to Note(Letter.G, Accidental.SHARP),
                Note(Letter.B, Accidental.FLAT) to Note(Letter.A, Accidental.SHARP),
            ),
            changed,
        )
    }

    @Test
    fun `both spellings name each pitch class with a note that sounds it`() {
        for (spelling in RootSpelling.entries) {
            assertEquals(allPitchClasses(), allPitchClasses().map { spelling.noteOf(it).pitchClass })
        }
    }

    private fun allPitchClasses(): List<PitchClass> = (0..<PitchClass.COUNT).map(::PitchClass)
}
