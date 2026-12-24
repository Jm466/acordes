// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.core

import org.acordes.chords.domain.ChordCandidate
import org.acordes.chords.domain.RootSpelling
import org.acordes.chords.domain.identifyChords
import org.acordes.instruments.domain.Tuning

/** Names the chords that a fretting marked by the user forms (decision 0011). */
public class IdentifyChord {
    /**
     * Returns the chords that sound when [frets] are pressed, the most likely first.
     *
     * @param tuning the open pitch of each course without the capo.
     * @param capo the fret where the capo is placed, or 0 without a capo.
     * @param frets the fret of each course, in the order of the tuning's courses and counted from the capo: 0 for an
     * open course and null for a muted one.
     * @param spelling how the roots of the chords found are spelled.
     */
    public operator fun invoke(
        tuning: Tuning,
        capo: Int,
        frets: List<Int?>,
        spelling: RootSpelling = RootSpelling.COMMON,
    ): List<ChordCandidate> {
        require(frets.size == tuning.courses.size) {
            "Expected a fret for each of the ${tuning.courses.size} courses, but got ${frets.size}"
        }
        require(frets.all { it == null || it >= 0 }) { "Frets must not be negative, but were $frets" }

        val openPitches = tuning.withCapo(capo).courses
        val sounding = frets.zip(openPitches).mapNotNull { (fret, openPitch) -> fret?.let { openPitch + it } }
        return identifyChords(sounding, spelling)
    }
}
