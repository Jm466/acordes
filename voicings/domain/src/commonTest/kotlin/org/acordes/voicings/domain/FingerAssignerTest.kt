// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class FingerAssignerTest {
    @Test
    fun `open shapes use the usual fingers`() {
        val expected =
            mapOf(
                "x32010" to "-32-1-",
                "320003" to "21---3",
                "022100" to "-231--",
                "xx0232" to "---132",
                "x02210" to "--231-",
                "x21202" to "-213-4",
                "x02220" to "--123-",
            )

        assertEquals(expected, expected.mapValues { (shape, _) -> fingersOf(shape) })
        assertEquals(setOf(null), expected.keys.map { fingeringOf(it).barre }.toSet())
    }

    @Test
    fun `the index makes the barre and the other fingers press above it`() {
        assertEquals("134211", fingersOf("133211"))
        assertEquals(Barre(fret = 1, courses = 0..5), fingeringOf("133211").barre)
        assertEquals("-12341", fingersOf("x35553"))
        assertEquals(Barre(fret = 3, courses = 1..5), fingeringOf("x35553").barre)
        assertEquals("--3211", fingersOf("xx3211"))
        assertEquals(4, fingeringOf("133211").fingerCount)
    }

    @Test
    fun `a higher finger makes the barre when the index cannot`() {
        val fingering = fingeringOf("x32333")

        assertEquals("-21333", fingersOf("x32333"))
        assertEquals(Barre(fret = 3, courses = 3..5), fingering.barre)
        assertEquals(3, fingering.fingerCount)
    }

    @Test
    fun `a stretch leaves the fingers in between unused`() {
        assertEquals("1--3", fingersOf("1003"))
        assertEquals("1--4", fingersOf("1005"))
        assertEquals("1234", fingersOf("1555"))
    }

    @Test
    fun `an open strum needs no fingers`() {
        val fingering = fingeringOf("0000")

        assertEquals("----", fingersOf("0000"))
        assertEquals(0, fingering.fingerCount)
        assertNull(fingering.barre)
    }

    @Test
    fun `a barre never stops a course that sounds lower`() {
        assertNull(assignFingers(fretsOf("222220")))
        assertNull(assignFingers(fretsOf("232320")))
        assertNull(assignFingers(fretsOf("333332")))
    }

    @Test
    fun `a barre lies only over the courses past the last one that sounds lower`() {
        assertEquals("12-333", fingersOf("220222"))
        assertEquals(Barre(fret = 2, courses = 3..5), fingeringOf("220222").barre)
    }

    @Test
    fun `positions that need five fingers are rejected`() {
        assertNull(assignFingers(fretsOf("123123")))
        assertNull(assignFingers(fretsOf("132321")))
    }

    private fun fingeringOf(shape: String): Fingering = assertNotNull(assignFingers(fretsOf(shape)), shape)

    private fun fingersOf(shape: String): String = fingeringOf(shape).fingers.joinToString("") { it?.toString() ?: "-" }
}
