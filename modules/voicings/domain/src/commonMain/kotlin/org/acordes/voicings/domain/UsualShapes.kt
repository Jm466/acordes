// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.ChordType
import org.acordes.instruments.domain.Instrument
import org.acordes.music.domain.PitchClass

private const val MUTED = 'x'

// The roots by their distance from C in semitones, as they are written in the tables.
private val ROOTS = listOf("C", "C#", "D", "Eb", "E", "F", "F#", "G", "Ab", "A", "Bb", "B")

/*
 * The shapes that players expect first, in standard tuning and without a capo, one character per course: its fret, or
 * x if muted. Some leave out the fifth, which the generator does not do on its own (decision 0056).
 */
private val GUITAR_SHAPES =
    mapOf(
        ChordType.MAJOR to
            mapOf(
                "C" to "x32010",
                "C#" to "x46664",
                "D" to "xx0232",
                "Eb" to "x68886",
                "E" to "022100",
                "F" to "133211",
                "F#" to "244322",
                "G" to "320003",
                "Ab" to "466544",
                "A" to "x02220",
                "Bb" to "x13331",
                "B" to "x24442",
            ),
        ChordType.MINOR to
            mapOf(
                "C" to "x35543",
                "C#" to "x46654",
                "D" to "xx0231",
                "Eb" to "x68876",
                "E" to "022000",
                "F" to "133111",
                "F#" to "244222",
                "G" to "355333",
                "Ab" to "466444",
                "A" to "x02210",
                "Bb" to "x13321",
                "B" to "x24432",
            ),
        ChordType.DOMINANT_SEVENTH to
            mapOf(
                "C" to "x32310",
                "D" to "xx0212",
                "E" to "020100",
                "G" to "320001",
                "A" to "x02020",
                "B" to "x21202",
            ),
        ChordType.MAJOR_SEVENTH to
            mapOf(
                "C" to "x32000",
                "D" to "xx0222",
                "F" to "xx3210",
                "A" to "x02120",
            ),
        ChordType.MINOR_SEVENTH to
            mapOf(
                "D" to "xx0211",
                "E" to "020000",
                "A" to "x02010",
            ),
        ChordType.AUGMENTED to
            mapOf(
                "C" to "x32110",
            ),
        ChordType.SUSPENDED_SECOND to
            mapOf(
                "D" to "xx0230",
                "A" to "x02200",
            ),
        ChordType.SUSPENDED_FOURTH to
            mapOf(
                "D" to "xx0233",
                "E" to "022200",
                "A" to "x02230",
            ),
        ChordType.SIXTH to
            mapOf(
                "C" to "x32210",
            ),
        ChordType.NINTH to
            mapOf(
                "C" to "x32333",
            ),
        ChordType.ADDED_NINTH to
            mapOf(
                "C" to "x32030",
            ),
        ChordType.HALF_DIMINISHED to
            mapOf(
                "B" to "x2323x",
            ),
    )

private val UKULELE_SHAPES =
    mapOf(
        ChordType.MAJOR to
            mapOf(
                "C" to "0003",
                "D" to "2220",
                "Eb" to "0331",
                "F" to "2010",
                "G" to "0232",
                "A" to "2100",
                "Bb" to "3211",
            ),
        ChordType.MINOR to
            mapOf(
                "C" to "0333",
                "D" to "2210",
                "E" to "0432",
                "F" to "1013",
                "G" to "0231",
                "A" to "2000",
                "B" to "4222",
            ),
        ChordType.DOMINANT_SEVENTH to
            mapOf(
                "C" to "0001",
                "E" to "1202",
                "F" to "2313",
                "G" to "0212",
                "A" to "0100",
                "B" to "2322",
            ),
        ChordType.MAJOR_SEVENTH to
            mapOf(
                "C" to "0002",
            ),
        ChordType.MINOR_SEVENTH to
            mapOf(
                "A" to "0000",
            ),
    )

/**
 * Returns the frets of the usual shape for the query's chord, or null if none is recorded.
 *
 * With a capo, it is the usual shape of the chord that the hand plays, not of the one that sounds.
 */
internal fun usualShape(query: VoicingQuery): List<Int?>? {
    val shapes =
        when (query.instrument) {
            Instrument.GUITAR -> GUITAR_SHAPES
            Instrument.UKULELE -> UKULELE_SHAPES
            Instrument.LAUD, Instrument.BANDURRIA -> emptyMap()
        }
    val playedRoot = PitchClass.of(query.chord.root.pitchClass.semitones - query.capo)
    return shapes[query.chord.type]
        ?.get(ROOTS[playedRoot.semitones])
        ?.takeIf { query.tuning == query.instrument.standardTuning }
        ?.map { if (it == MUTED) null else it.digitToInt() }
}
