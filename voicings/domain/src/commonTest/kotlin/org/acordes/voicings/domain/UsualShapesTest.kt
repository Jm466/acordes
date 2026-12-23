// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.instruments.domain.Instrument
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class UsualShapesTest {
    @Test
    fun `the usual guitar shapes come first`() {
        val expected =
            mapOf(
                "C" to "x32010",
                "D" to "xx0232",
                "E" to "022100",
                "F" to "133211",
                "G" to "320003",
                "A" to "x02220",
                "Am" to "x02210",
                "Em" to "022000",
                "Dm" to "xx0231",
                "B7" to "x21202",
                "D7" to "xx0212",
                "E7" to "020100",
                "G7" to "320001",
                "A7" to "x02020",
                "Cmaj7" to "x32000",
                "Fmaj7" to "xx3210",
                "Amaj7" to "x02120",
                "Dmaj7" to "xx0222",
                "Am7" to "x02010",
                "Em7" to "020000",
                "Dm7" to "xx0211",
                "Bm" to "x24432",
                "B" to "x24442",
                "Bb" to "x13331",
                "F#m" to "244222",
                "Dsus4" to "xx0233",
                "Dsus2" to "xx0230",
                "Asus2" to "x02200",
                "Asus4" to "x02230",
                "Esus4" to "022200",
                "Cadd9" to "x32030",
                "Cm" to "x35543",
                "Gm" to "355333",
                "Caug" to "x32110",
                "Bm7b5" to "x2323x",
                "C9" to "x32333",
                "F#" to "244322",
                "Ab" to "466544",
                "C#" to "x46664",
                "Eb" to "x68886",
                "Fm" to "133111",
                "Abm" to "466444",
                "C#m" to "x46654",
                "Bbm" to "x13321",
                "Ebm" to "x68876",
            )

        assertEquals(expected, expected.mapValues { (chord, _) -> firstShape(chord, Instrument.GUITAR) })
    }

    @Test
    fun `the usual ukulele shapes come first`() {
        val expected =
            mapOf(
                "C" to "0003",
                "F" to "2010",
                "G" to "0232",
                "Am" to "2000",
                "G7" to "0212",
                "D" to "2220",
                "Dm" to "2210",
                "Em" to "0432",
                "A" to "2100",
                "C7" to "0001",
                "A7" to "0100",
                "E7" to "1202",
                "Bb" to "3211",
                "Cm" to "0333",
                "Gm" to "0231",
                "Bm" to "4222",
                "Cmaj7" to "0002",
                "Am7" to "0000",
                "F7" to "2313",
                "B7" to "2322",
                "Fm" to "1013",
                "Eb" to "0331",
            )

        assertEquals(expected, expected.mapValues { (chord, _) -> firstShape(chord, Instrument.UKULELE) })
    }

    @Test
    fun `usual guitar shapes without the fifth come first and are the only incomplete ones`() {
        val expected = mapOf("C7" to "x32310", "C6" to "x32210")

        expected.forEach { (chord, shape) ->
            val voicings = findVoicings(guitar(chord))

            assertEquals(shape, voicings.first().shape())
            assertEquals(listOf(shape), voicings.filterNot { it.isComplete }.map { it.shape() })
        }
    }

    @Test
    fun `a usual shape out of reach is not shown`() {
        val narrow = findVoicings(guitar("C7").copy(maxSpan = 2))
        val soundsAb = findVoicings(VoicingQuery(chordOf("Ab"), Instrument.GUITAR, capo = 5))

        assertFalse(narrow.any { it.shape() == "x32310" })
        assertFalse(soundsAb.any { it.shape() == "x68886" })
    }

    @Test
    fun `enharmonic roots share their usual shape`() {
        assertEquals("x46664", firstShape("Db", Instrument.GUITAR))
        assertEquals("466544", firstShape("G#", Instrument.GUITAR))
    }

    @Test
    fun `with a capo the usual shape is that of the chord the hand plays`() {
        val soundsA = VoicingQuery(chordOf("A"), Instrument.GUITAR, capo = 2)

        assertEquals("320003", findVoicings(soundsA).first().shape())
    }

    private fun firstShape(
        chord: String,
        instrument: Instrument,
    ): String = findVoicings(VoicingQuery(chordOf(chord), instrument)).first().shape()
}
