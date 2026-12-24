// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import kotlin.test.Test
import kotlin.test.assertEquals

class NoteNamesTest {
    @Test
    fun `natural notes in each system`() {
        val naturals = Letter.entries.map(::Note)

        assertEquals("Do Re Mi Fa Sol La Si", naturals.namesIn(NamingSystem.SOLFEGE))
        assertEquals("C D E F G A B", naturals.namesIn(NamingSystem.ENGLISH))
        assertEquals("C D E F G A H", naturals.namesIn(NamingSystem.GERMAN))
    }

    @Test
    fun `solfège and English write accidentals as signs, repeated for double ones`() {
        val notes =
            listOf(
                Note(Letter.C, Accidental.SHARP),
                Note(Letter.B, Accidental.FLAT),
                Note(Letter.F, Accidental.DOUBLE_SHARP),
                Note(Letter.B, Accidental.DOUBLE_FLAT),
            )

        assertEquals("Do♯ Si♭ Fa♯♯ Si♭♭", notes.namesIn(NamingSystem.SOLFEGE))
        assertEquals("C♯ B♭ F♯♯ B♭♭", notes.namesIn(NamingSystem.ENGLISH))
    }

    @Test
    fun `German writes accidentals as suffixes`() {
        val notes =
            listOf(
                Note(Letter.F, Accidental.SHARP),
                Note(Letter.C, Accidental.FLAT),
                Note(Letter.D, Accidental.FLAT),
                Note(Letter.E, Accidental.SHARP),
                Note(Letter.C, Accidental.DOUBLE_SHARP),
                Note(Letter.G, Accidental.DOUBLE_FLAT),
            )

        assertEquals("Fis Ces Des Eis Cisis Geses", notes.namesIn(NamingSystem.GERMAN))
    }

    @Test
    fun `German names B flat B, B H, and shortens the flats of E and A`() {
        val notes =
            listOf(
                Note(Letter.B, Accidental.FLAT),
                Note(Letter.B),
                Note(Letter.B, Accidental.SHARP),
                Note(Letter.B, Accidental.DOUBLE_FLAT),
                Note(Letter.E, Accidental.FLAT),
                Note(Letter.A, Accidental.FLAT),
                Note(Letter.E, Accidental.DOUBLE_FLAT),
                Note(Letter.A, Accidental.DOUBLE_FLAT),
            )

        assertEquals("B H His Heses Es As Eses Ases", notes.namesIn(NamingSystem.GERMAN))
    }

    private fun List<Note>.namesIn(system: NamingSystem): String = joinToString(" ") { it.nameIn(system) }
}
