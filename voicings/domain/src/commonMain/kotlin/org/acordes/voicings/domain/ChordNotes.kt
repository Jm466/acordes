// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.Chord
import org.acordes.music.domain.PitchClass

private const val FIFTH = 5

/** The chord's notes, and which of them a voicing may leave out when the instrument has too few courses. */
internal class ChordNotes(
    chord: Chord,
    courseCount: Int,
) {
    private val all = chord.pitchClasses
    private val maxOmitted = (all.size - courseCount).coerceAtLeast(0)
    private val omittable =
        chord.type.intervals
            .filter { it.number == FIFTH }
            .mapTo(mutableSetOf(chord.root.pitchClass)) { (chord.root + it).pitchClass }

    fun missingFrom(sounds: Set<PitchClass>): Set<PitchClass> = all - sounds

    fun canOmit(missing: Set<PitchClass>): Boolean = missing.size <= maxOmitted && omittable.containsAll(missing)
}
