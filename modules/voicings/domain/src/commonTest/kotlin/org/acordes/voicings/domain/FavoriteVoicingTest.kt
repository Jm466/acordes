// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.instruments.domain.Instrument
import org.acordes.instruments.domain.Tuning
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FavoriteVoicingTest {
    private val query = guitar("C").copy(capo = 2)
    private val voicing = findVoicings(query).first()

    @Test
    fun `a favorite keeps the frets and everything that makes them sound the chord`() {
        val favorite = FavoriteVoicing.of(query, voicing)

        assertEquals(
            FavoriteVoicing(
                chord = query.chord,
                instrument = Instrument.GUITAR,
                capo = 2,
                tuning = Instrument.GUITAR.standardTuning,
                frets = voicing.frets,
            ),
            favorite,
        )
    }

    @Test
    fun `a favorite belongs to the query it was found with, whatever the span`() {
        val favorite = FavoriteVoicing.of(query, voicing)

        assertTrue(favorite.belongsTo(query))
        assertTrue(favorite.belongsTo(query.copy(maxSpan = 3)))
    }

    @Test
    fun `a favorite does not belong to another chord, instrument, capo or tuning`() {
        val favorite = FavoriteVoicing.of(query, voicing)
        val lowered = Tuning(query.tuning.courses.map { it + -1 })

        assertFalse(favorite.belongsTo(query.copy(chord = chordOf("Cm"))))
        assertFalse(favorite.belongsTo(query.copy(instrument = Instrument.LAUD)))
        assertFalse(favorite.belongsTo(query.copy(capo = 0)))
        assertFalse(favorite.belongsTo(query.copy(tuning = lowered)))
    }
}
