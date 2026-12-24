// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.core

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordType
import org.acordes.instruments.domain.Instrument
import org.acordes.instruments.domain.Tuning
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.Pitch
import org.acordes.voicings.domain.FavoriteVoicing
import org.acordes.voicings.domain.Voicing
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
    private val favorites = FakeFavoriteVoicingsStore()
    private val searches = mutableListOf<VoicingQuery>()

    @Test
    fun `it returns the voicings that the filter accepts, in order`() {
        val filter = VoicingFilter(isOpenRequired = true)
        val found = search(CachedFindVoicings(favorites), cMajor, filter)

        assertEquals(listOf(null, 3, 2, 0, 1, 0), found.first().frets)
        assertTrue(found.all(filter::accepts))
        assertEquals(findVoicings(cMajor).filter(filter::accepts), found)
    }

    @Test
    fun `favorite voicings come first, in the order of the ranking`() {
        val ranked = findVoicings(cMajor)
        val third = ranked[2]
        val fifth = ranked[4]
        favorite(cMajor, fifth)
        favorite(cMajor, third)

        val found = search(CachedFindVoicings(favorites), cMajor)

        assertEquals(listOf(third, fifth) + (ranked - setOf(third, fifth)), found)
    }

    @Test
    fun `a favorite of another chord, capo, instrument or tuning is not put first`() {
        val ranked = findVoicings(cMajor)
        val standard = Instrument.GUITAR.standardTuning
        val dropD = Tuning(listOf(Pitch.of(Note(Letter.D), octave = 2)) + standard.courses.drop(1))
        val others =
            listOf(
                cMajor.copy(chord = Chord(Note(Letter.C), ChordType.MINOR)),
                cMajor.copy(capo = 1),
                VoicingQuery(cMajor.chord, Instrument.LAUD, tuning = standard),
                cMajor.copy(tuning = dropD),
            )
        others.forEach { favorite(it, ranked.last()) }

        assertEquals(ranked, search(CachedFindVoicings(favorites), cMajor))
    }

    @Test
    fun `the filter also applies to favorites`() {
        val ranked = findVoicings(cMajor)
        val withBarre = ranked.first { it.fingering.barre != null }
        favorite(cMajor, withBarre)

        val found = search(CachedFindVoicings(favorites), cMajor, VoicingFilter(isBarreExcluded = true))

        assertEquals(ranked.filter { it.fingering.barre == null }, found)
    }

    @Test
    fun `a repeated query is computed once, even with another filter`() {
        val cached = recording(capacity = 2)

        val all = search(cached, cMajor)
        val withoutBarre = search(cached, cMajor, VoicingFilter(isBarreExcluded = true))

        assertEquals(findVoicings(cMajor), all)
        assertEquals(all.filter { it.fingering.barre == null }, withoutBarre)
        assertEquals(listOf(cMajor), searches)
    }

    @Test
    fun `a query with another span is computed again`() {
        val narrow = cMajor.copy(maxSpan = 3)
        val cached = recording(capacity = 2)

        assertNotEquals(search(cached, cMajor), search(cached, narrow))
        assertEquals(listOf(cMajor, narrow), searches)
    }

    @Test
    fun `when full it forgets the query used longest ago`() {
        val second = cMajor.copy(capo = 1)
        val third = cMajor.copy(capo = 2)
        val cached = recording(capacity = 2)

        val queries = listOf(cMajor, second, cMajor, third, cMajor, second)

        assertEquals(queries.map(::findVoicings), queries.map { search(cached, it) })
        assertEquals(listOf(cMajor, second, third, second), searches)
    }

    @Test
    fun `a cache without room is rejected`() {
        assertFailsWith<IllegalArgumentException> { CachedFindVoicings(favorites, capacity = 0) }
    }

    private fun recording(capacity: Int): FindVoicings =
        CachedFindVoicings(favorites, capacity) { query ->
            searches += query
            findVoicings(query)
        }

    private fun favorite(
        query: VoicingQuery,
        voicing: Voicing,
    ) = runSuspending { favorites.add(FavoriteVoicing.of(query, voicing)) }

    private fun search(
        findVoicings: FindVoicings,
        query: VoicingQuery,
        filter: VoicingFilter = VoicingFilter(),
    ): List<Voicing> = runSuspending { findVoicings(query, filter) }
}
