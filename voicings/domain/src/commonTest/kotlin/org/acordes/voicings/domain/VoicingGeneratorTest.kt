// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.ChordType
import org.acordes.instruments.domain.Instrument
import org.acordes.instruments.domain.Tuning
import org.acordes.music.domain.Pitch
import org.acordes.music.domain.PitchClass
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VoicingGeneratorTest {
    private val results = allQueries().associateWith { findVoicings(it) }

    @Test
    fun `every chord has voicings on every instrument, without repetitions`() {
        results.forEach { (query, voicings) ->
            assertTrue(voicings.isNotEmpty(), "$query")
            assertEquals(voicings.size, voicings.distinctBy { it.frets }.size, "$query")
        }
    }

    @Test
    fun `no voicing goes past fret 12 or the span of the instrument`() {
        forEachVoicing { query, voicing ->
            val pressed = voicing.pressedFrets
            assertTrue(pressed.all { it <= 12 }, "$query $voicing")
            if (pressed.isNotEmpty()) {
                assertTrue(pressed.max() - pressed.min() + 1 <= query.instrument.defaultMaxSpan, "$query $voicing")
            }
        }
    }

    @Test
    fun `voicings sound only notes of the chord and say whether any is missing`() {
        forEachVoicing { query, voicing ->
            val sounds = soundsOf(voicing, query.tuning)
            assertTrue(query.chord.pitchClasses.containsAll(sounds), "$query $voicing")
            assertEquals(sounds == query.chord.pitchClasses, voicing.isComplete, "$query $voicing")
        }
    }

    @Test
    fun `apart from usual shapes, only ninth chords on the ukulele are incomplete, without the fifth or the root`() {
        val incomplete =
            results.filter { (query, voicings) ->
                voicings.any { !it.isComplete && it.frets != usualShape(query) }
            }

        assertEquals(
            setOf(ChordType.NINTH to Instrument.UKULELE),
            incomplete.keys.map { it.chord.type to it.instrument }.toSet(),
        )
        incomplete.forEach { (query, voicings) ->
            val (root, _, fifth) = query.chord.notes.map { it.pitchClass }
            val missing = voicings.map { query.chord.pitchClasses - soundsOf(it, query.tuning) }.toSet()
            assertTrue(setOf(setOf(root), setOf(fifth)).containsAll(missing), "$query $missing")
        }
    }

    @Test
    fun `fingerings use at most four fingers and barres cover no lower course`() {
        forEachVoicing { query, voicing ->
            assertTrue(voicing.fingering.fingerCount <= 4, "$query $voicing")
            assertTrue(
                voicing.fingering.fingers
                    .filterNotNull()
                    .all { it in 1..4 },
                "$query $voicing",
            )
            voicing.fingering.barre?.let { barre ->
                assertTrue(barre.courses.all { checkNotNull(voicing.frets[it]) >= barre.fret }, "$query $voicing")
            }
        }
    }

    @Test
    fun `only the outermost courses are muted and at least three sound`() {
        forEachVoicing { query, voicing ->
            val sounding = voicing.frets.dropWhile { it == null }.dropLastWhile { it == null }
            assertFalse(null in sounding, "$query $voicing")
            assertTrue(sounding.size >= 3, "$query $voicing")
        }
    }

    @Test
    fun `no shape is repeated an octave higher at fret 12`() {
        forEachVoicing { query, voicing -> assertFalse(voicing.frets.filterNotNull().all { it == 12 }, "$query") }
    }

    @Test
    fun `C major on guitar includes the shapes along the neck`() {
        val shapes = shapesOf(guitar("C"))

        assertEquals("x32010", shapes.first())
        assertTrue(shapes.containsAll(listOf("x35553", "8(10)(10)988", "332010", "xxx010")), "$shapes")
    }

    @Test
    fun `a smaller span only removes voicings`() {
        val narrow = shapesOf(guitar("C").copy(maxSpan = 3))
        val wide = shapesOf(guitar("C"))

        assertTrue(narrow.size < wide.size)
        assertTrue(wide.containsAll(narrow))
        assertEquals(listOf("xxx010"), shapesOf(guitar("C").copy(maxSpan = 1)).filter { it.endsWith("010") })
    }

    @Test
    fun `laud and bandurria share voicings when the span is the same`() {
        ALL_ROOTS.forEach { root ->
            val laud = VoicingQuery(chordOf(root), Instrument.LAUD, maxSpan = 5)
            val bandurria = VoicingQuery(chordOf(root), Instrument.BANDURRIA)

            assertEquals(findVoicings(bandurria), findVoicings(laud))
        }
    }

    @Test
    fun `with a capo the frets count from it and stay within the instrument's limit`() {
        val withCapo = findVoicings(VoicingQuery(chordOf("A"), Instrument.GUITAR, capo = 2))
        val shapesOfG = findVoicings(guitar("G"))

        assertEquals(shapesOfG.filter { voicing -> voicing.pressedFrets.all { it <= 10 } }, withCapo)
    }

    @Test
    fun `alternative tunings are searched and ranked by score`() {
        val dropD =
            Tuning(
                listOf(Pitch(38)) +
                    Instrument.GUITAR.standardTuning.courses
                        .drop(1),
            )
        val baritone = Tuning(listOf(50, 55, 59, 64).map { Pitch(it) })

        assertEquals("000232", shapesOf(guitar("D").copy(tuning = dropD)).first())
        assertEquals(
            "0003",
            shapesOf(VoicingQuery(chordOf("G"), Instrument.UKULELE, tuning = baritone)).first(),
        )
    }

    @Test
    fun `a tuning with fewer courses can leave out both the fifth and the root`() {
        val threeCourses = Tuning(listOf(55, 59, 64).map { Pitch(it) })
        val query = VoicingQuery(chordOf("C9"), Instrument.UKULELE, tuning = threeCourses)
        val missing = findVoicings(query).map { query.chord.pitchClasses - soundsOf(it, threeCourses) }

        assertEquals(setOf(setOf(PitchClass.of(0), PitchClass.of(7))), missing.toSet())
    }

    @Test
    fun `an impossible capo or span is rejected`() {
        assertFailsWith<IllegalArgumentException> { guitar("C").copy(capo = -1) }
        assertFailsWith<IllegalArgumentException> { guitar("C").copy(capo = 12) }
        assertFailsWith<IllegalArgumentException> { guitar("C").copy(maxSpan = 0) }
    }

    private fun forEachVoicing(check: (VoicingQuery, Voicing) -> Unit) {
        results.forEach { (query, voicings) -> voicings.forEach { check(query, it) } }
    }

    private fun shapesOf(query: VoicingQuery): List<String> = findVoicings(query).map { it.shape() }

    private fun soundsOf(
        voicing: Voicing,
        tuning: Tuning,
    ): Set<PitchClass> =
        tuning.courses
            .zip(voicing.frets)
            .mapNotNull { (open, fret) -> fret?.let { (open + it).pitchClass } }
            .toSet()
}
