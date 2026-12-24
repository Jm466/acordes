// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.music.domain.Pitch
import org.acordes.music.domain.PitchClass

private const val MIN_SOUNDING_COURSES = 3

/** Searches the fretboard for the positions within reach of the hand whose courses all sound notes of the chord. */
internal class Fretboard(
    openPitches: List<Pitch>,
    query: VoicingQuery,
) {
    private val maxSpan = query.maxSpan
    private val highestFret = query.highestFret
    private val chordFretsByCourse = openPitches.map { chordFrets(it, query.chord.pitchClasses) }

    fun playableFrets(): List<List<Int?>> {
        val found = mutableListOf<List<Int?>>()
        for (firstSounding in chordFretsByCourse.indices) {
            val mutedCourses = List(firstSounding) { null }
            extend(mutedCourses, found)
        }
        return found.filterNot { it.repeatsOpenShape() }
    }

    /** Whether the hand can press [frets] without going past the span or the highest fret. */
    fun isWithinReach(frets: List<Int?>): Boolean =
        frets.isWithinSpan() && frets.filterNotNull().all { it <= highestFret }

    private fun chordFrets(
        openPitch: Pitch,
        chordSounds: Set<PitchClass>,
    ): List<Int> = (0..highestFret).filter { (openPitch + it).pitchClass in chordSounds }

    // Adds to found every position that starts with these frets, followed by at least one more sounding course.
    private fun extend(
        frets: List<Int?>,
        found: MutableList<List<Int?>>,
    ) {
        if (frets.size == chordFretsByCourse.size) return
        val extended = chordFretsByCourse[frets.size].map { frets + it }
        for (next in extended.filter { it.isWithinSpan() }) {
            val soundingCourses = next.count { it != null }
            if (soundingCourses >= MIN_SOUNDING_COURSES) found += next.withRemainingMuted()
            extend(next, found)
        }
    }

    private fun List<Int?>.withRemainingMuted(): List<Int?> = this + List(chordFretsByCourse.size - size) { null }

    private fun List<Int?>.isWithinSpan(): Boolean {
        val pressed = filterNotNull().filter { it > 0 }
        return pressed.isEmpty() || pressed.max() - pressed.min() < maxSpan
    }

    // An octave above the open courses, the shape is the open one again.
    private fun List<Int?>.repeatsOpenShape(): Boolean = filterNotNull().all { it == PitchClass.COUNT }
}
