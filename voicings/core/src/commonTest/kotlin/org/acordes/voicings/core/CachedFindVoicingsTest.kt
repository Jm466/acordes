// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.core

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordType
import org.acordes.instruments.domain.Instrument
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.voicings.domain.VoicingFilter
import org.acordes.voicings.domain.VoicingQuery
import org.acordes.voicings.domain.accepts
import org.acordes.voicings.domain.findVoicings
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class CachedFindVoicingsTest {
    private val cMajor = VoicingQuery(Chord(Note(Letter.C), ChordType.MAJOR), Instrument.GUITAR)
    private val searches = mutableListOf<VoicingQuery>()

    @Test
    fun `it returns the voicings that the filter accepts, in order`() {
        val filter = VoicingFilter(isOpenRequired = true)
        val found = CachedFindVoicings()(cMajor, filter)

        assertEquals(listOf(null, 3, 2, 0, 1, 0), found.first().frets)
        assertTrue(found.all(filter::accepts))
        assertEquals(findVoicings(cMajor).filter(filter::accepts), found)
    }

    @Test
    fun `a repeated query is computed once, even with another filter`() {
        val find = recording(capacity = 2)

        val all = find(cMajor, VoicingFilter())
        val withoutBarre = find(cMajor, VoicingFilter(isBarreExcluded = true))

        assertEquals(findVoicings(cMajor), all)
        assertEquals(all.filter { it.fingering.barre == null }, withoutBarre)
        assertEquals(listOf(cMajor), searches)
    }

    @Test
    fun `a query with another span is computed again`() {
        val narrow = cMajor.copy(maxSpan = 3)
        val find = recording(capacity = 2)

        assertNotEquals(find(cMajor, VoicingFilter()), find(narrow, VoicingFilter()))
        assertEquals(listOf(cMajor, narrow), searches)
    }

    @Test
    fun `when full it forgets the query used longest ago`() {
        val second = cMajor.copy(capo = 1)
        val third = cMajor.copy(capo = 2)
        val find = recording(capacity = 2)

        val queries = listOf(cMajor, second, cMajor, third, cMajor, second)

        assertEquals(queries.map(::findVoicings), queries.map { find(it, VoicingFilter()) })
        assertEquals(listOf(cMajor, second, third, second), searches)
    }

    @Test
    fun `a cache without room is rejected`() {
        assertFailsWith<IllegalArgumentException> { CachedFindVoicings(capacity = 0) }
    }

    private fun recording(capacity: Int): FindVoicings =
        CachedFindVoicings(capacity) { query ->
            searches += query
            findVoicings(query)
        }
}
