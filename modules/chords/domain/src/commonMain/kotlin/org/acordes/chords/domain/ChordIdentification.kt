// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Interval
import org.acordes.music.domain.Pitch
import org.acordes.music.domain.PitchClass

// The fewest notes a chord needs for its fifth to be left out: never in a triad.
private const val MIN_NOTES_TO_OMIT_FIFTH = 4

/**
 * Returns the chords that [pitches] form, the most likely first: those whose root is the lowest sound, then the
 * complete ones, then the simplest types (decisions 0011 and 0060).
 *
 * A chord of four or more notes is also found when only its perfect fifth is missing. Roots are spelled with
 * [spelling].
 */
public fun identifyChords(
    pitches: List<Pitch>,
    spelling: RootSpelling = RootSpelling.COMMON,
): List<ChordCandidate> {
    val bass = pitches.minOrNull() ?: return emptyList()
    val sounds = pitches.mapTo(mutableSetOf()) { it.pitchClass }
    val candidates =
        sounds.flatMap { root ->
            ChordType.entries.mapNotNull { type -> candidateOf(Chord(spelling.noteOf(root), type), sounds) }
        }
    val order =
        compareByDescending<ChordCandidate> { it.chord.root.pitchClass == bass.pitchClass }
            .thenByDescending { it.isComplete }
            .thenBy { it.chord.type.ordinal }
    return candidates.sortedWith(order)
}

private fun candidateOf(
    chord: Chord,
    sounds: Set<PitchClass>,
): ChordCandidate? {
    val chordSounds = chord.pitchClasses
    val missing = chordSounds - sounds
    return when {
        !chordSounds.containsAll(sounds) -> null
        missing.isEmpty() -> ChordCandidate(chord, isComplete = true)
        missing == setOfNotNull(chord.omittableFifth()) -> ChordCandidate(chord, isComplete = false)
        else -> null
    }
}

// An altered fifth gives the chord its character, as in the diminished or augmented chords, so it cannot be omitted.
private fun Chord.omittableFifth(): PitchClass? {
    val hasPerfectFifth = Interval.PERFECT_FIFTH in type.intervals
    val isOmittable = hasPerfectFifth && type.intervals.size >= MIN_NOTES_TO_OMIT_FIFTH
    return if (isOmittable) (root + Interval.PERFECT_FIFTH).pitchClass else null
}
