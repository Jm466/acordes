// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class VoicingFilterTest {
    private val open = voicing("x32010")
    private val barre = voicing("x35553")
    private val partial = voicing("xxx558")

    @Test
    fun `by default every voicing is accepted`() {
        assertEquals(listOf(open, barre, partial), acceptedBy(VoicingFilter()))
    }

    @Test
    fun `each filter accepts only what it asks for`() {
        assertEquals(listOf(open), acceptedBy(VoicingFilter(isOpenRequired = true)))
        assertEquals(listOf(open, partial), acceptedBy(VoicingFilter(isBarreExcluded = true)))
        assertEquals(listOf(barre), acceptedBy(VoicingFilter(region = 3..7)))
    }

    @Test
    fun `a voicing must meet every condition when several are set`() {
        assertEquals(listOf(partial), acceptedBy(VoicingFilter(isBarreExcluded = true, region = 5..12)))
        assertEquals(emptyList(), acceptedBy(VoicingFilter(isOpenRequired = true, region = 5..12)))
    }

    @Test
    fun `a voicing without pressed courses fits in any region`() {
        assertTrue(VoicingFilter(region = 5..7).accepts(voicing("0000")))
    }

    private fun acceptedBy(filter: VoicingFilter): List<Voicing> = listOf(open, barre, partial).filter(filter::accepts)

    private fun voicing(shape: String): Voicing {
        val frets = fretsOf(shape)
        return Voicing(frets, checkNotNull(assignFingers(frets)), isComplete = true)
    }
}
