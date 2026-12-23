// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.music.domain.Pitch
import org.acordes.music.domain.PitchClass

/**
 * Returns every playable voicing of the query's chord, the ones a player would expect first.
 *
 * Only the outermost courses are muted, because a muted course between others is hard to strum over.
 */
public fun findVoicings(query: VoicingQuery): List<Voicing> {
    val openPitches = query.tuning.withCapo(query.capo).courses
    val fretboard = Fretboard(openPitches, query)
    val notes = ChordNotes(query.chord, courseCount = openPitches.size)
    // The usual shape can leave out notes that the search does not, such as the fifth of C7 in x32310.
    val usual = usualShape(query)?.takeIf(fretboard::isWithinReach)
    val candidates = fretboard.playableFrets().toSet() + setOfNotNull(usual)
    val voicings =
        candidates.mapNotNull { frets ->
            val missing = notes.missingFrom(frets.sounds(openPitches))
            val isAccepted = frets == usual || notes.canOmit(missing)
            if (isAccepted) voicingOf(frets, isComplete = missing.isEmpty()) else null
        }
    return rank(voicings = voicings, usual = usual, chord = query.chord, openPitches = openPitches)
}

/** Returns the pitch of each course that is not muted, given the pitches of the open courses. */
internal fun List<Int?>.soundingPitches(openPitches: List<Pitch>): List<Pitch> =
    zip(openPitches).mapNotNull { (fret, openPitch) -> fret?.let { openPitch + it } }

private fun List<Int?>.sounds(openPitches: List<Pitch>): Set<PitchClass> {
    val pitches = soundingPitches(openPitches)
    return pitches.mapTo(mutableSetOf()) { it.pitchClass }
}

private fun voicingOf(
    frets: List<Int?>,
    isComplete: Boolean,
): Voicing? {
    val fingering = assignFingers(frets) ?: return null
    return Voicing(frets, fingering, isComplete)
}
