// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordType
import org.acordes.instruments.domain.Instrument
import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note

internal val ALL_ROOTS = listOf("C", "C#", "D", "Eb", "E", "F", "F#", "G", "Ab", "A", "Bb", "B")

private val TYPES_BY_SUFFIX =
    mapOf(
        "" to ChordType.MAJOR,
        "m" to ChordType.MINOR,
        "7" to ChordType.DOMINANT_SEVENTH,
        "maj7" to ChordType.MAJOR_SEVENTH,
        "m7" to ChordType.MINOR_SEVENTH,
        "aug" to ChordType.AUGMENTED,
        "sus2" to ChordType.SUSPENDED_SECOND,
        "sus4" to ChordType.SUSPENDED_FOURTH,
        "6" to ChordType.SIXTH,
        "9" to ChordType.NINTH,
        "add9" to ChordType.ADDED_NINTH,
        "m7b5" to ChordType.HALF_DIMINISHED,
    )

/** Parses a chord such as "F#m7". */
internal fun chordOf(name: String): Chord {
    val accidental =
        when (name.getOrNull(1)) {
            '#' -> Accidental.SHARP
            'b' -> Accidental.FLAT
            else -> Accidental.NATURAL
        }
    val rootLength = if (accidental == Accidental.NATURAL) 1 else 2
    val root = Note(Letter.valueOf(name.take(1)), accidental)
    return Chord(root, TYPES_BY_SUFFIX.getValue(name.drop(rootLength)))
}

internal fun guitar(chord: String): VoicingQuery = VoicingQuery(chordOf(chord), Instrument.GUITAR)

/** Parses frets below 10 written as a player would, such as "x32010". */
internal fun fretsOf(shape: String): List<Int?> = shape.map { if (it == 'x') null else it.digitToInt() }

/** Writes frets as [fretsOf] reads them, with the ones from 10 in parentheses. */
internal fun Voicing.shape(): String =
    frets.joinToString("") { fret ->
        when {
            fret == null -> "x"
            fret < 10 -> fret.toString()
            else -> "($fret)"
        }
    }

/** Every combination of instrument, root and chord type, with the default span. */
internal fun allQueries(): List<VoicingQuery> =
    Instrument.entries.flatMap { instrument ->
        ALL_ROOTS.flatMap { root ->
            ChordType.entries.map { VoicingQuery(Chord(chordOf(root).root, it), instrument) }
        }
    }
