// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.Chord
import org.acordes.music.domain.Pitch

/*
 * Penalties in the score of a voicing: the lower the score, the earlier it is shown. They were fitted to the usual
 * shapes of guitar and ukulele. The usual shape of a common chord comes first regardless, see UsualShapes.
 */
private const val ROOT_NOT_IN_BASS = 14
private const val FINGER = 2
private const val STRETCHED_FRET = 5
private const val FRET_UP_THE_NECK = 3
private const val BARRE = 1
private const val MUTED_BEFORE = 10
private const val MUTED_AFTER = 15
private const val INCOMPLETE = 18
private const val OPEN_BETWEEN_PRESSED = 5
private const val OPEN_WITH_HIGH_FRET = 4
private const val OPEN_COURSE = -1

// The highest fret that combines well with open courses.
private const val FIRST_POSITION_END = 3

/** Sorts the [voicings] of [chord]: the [usual] shape first, if there is one, and the rest by score. */
internal fun rank(
    voicings: List<Voicing>,
    usual: List<Int?>?,
    chord: Chord,
    openPitches: List<Pitch>,
): List<Voicing> {
    val order =
        compareByDescending<Voicing> { it.frets == usual }
            .thenBy { score(it, chord, openPitches) }
            .thenBy { it.frets.joinToString(",") }
    return voicings.sortedWith(order)
}

private fun score(
    voicing: Voicing,
    chord: Chord,
    openPitches: List<Pitch>,
): Int =
    soundPenalty(voicing, chord, openPitches) +
        handPenalty(voicing) +
        mutedPenalty(voicing) +
        openPenalty(voicing)

private fun soundPenalty(
    voicing: Voicing,
    chord: Chord,
    openPitches: List<Pitch>,
): Int {
    // The bass is the lowest sound, which on re-entrant tunings is not the first course.
    val bass = voicing.frets.soundingPitches(openPitches).min()
    val bassPenalty = if (bass.pitchClass == chord.root.pitchClass) 0 else ROOT_NOT_IN_BASS
    val missingPenalty = if (voicing.isComplete) 0 else INCOMPLETE
    return bassPenalty + missingPenalty
}

private fun handPenalty(voicing: Voicing): Int {
    val lowestFret = voicing.pressedFrets.minOrNull() ?: 1
    val highestFret = voicing.pressedFrets.maxOrNull() ?: 1
    val fingersPenalty = voicing.fingering.fingerCount * FINGER
    val barrePenalty = if (voicing.fingering.barre == null) 0 else BARRE
    val stretchPenalty = (highestFret - lowestFret) * STRETCHED_FRET
    val positionPenalty = (lowestFret - 1) * FRET_UP_THE_NECK
    return fingersPenalty + barrePenalty + stretchPenalty + positionPenalty
}

private fun mutedPenalty(voicing: Voicing): Int {
    val frets = voicing.frets
    val coursesBefore = frets.indexOfFirst { it != null }
    val coursesAfter = frets.lastIndex - frets.indexOfLast { it != null }
    val beforePenalty = coursesBefore * MUTED_BEFORE
    val afterPenalty = coursesAfter * MUTED_AFTER
    return beforePenalty + afterPenalty
}

private fun openPenalty(voicing: Voicing): Int {
    if (!voicing.hasOpenCourses) return 0

    val sounding = voicing.frets.filterNotNull()
    val betweenPressed = sounding.dropWhile { it == 0 }.dropLastWhile { it == 0 }
    val fretsPastFirstPosition = (sounding.max() - FIRST_POSITION_END).coerceAtLeast(0)
    val openPenalty = sounding.count { it == 0 } * OPEN_COURSE
    val betweenPenalty = betweenPressed.count { it == 0 } * OPEN_BETWEEN_PRESSED
    val highFretPenalty = fretsPastFirstPosition * OPEN_WITH_HIGH_FRET
    return openPenalty + betweenPenalty + highFretPenalty
}
