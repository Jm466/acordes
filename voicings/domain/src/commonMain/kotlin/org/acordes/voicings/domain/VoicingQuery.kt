// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.Chord
import org.acordes.instruments.domain.Instrument
import org.acordes.instruments.domain.Tuning

/**
 * What to search voicings for.
 *
 * @property chord the chord that must sound, whatever the capo.
 * @property instrument the instrument to play it on.
 * @property capo the fret where the capo is placed, or 0 without a capo.
 * @property tuning the open pitch of each course without the capo.
 * @property maxSpan how many consecutive frets the hand may cover, counting both ends. Open courses do not count.
 */
public data class VoicingQuery(
    public val chord: Chord,
    public val instrument: Instrument,
    public val capo: Int = 0,
    public val tuning: Tuning = instrument.standardTuning,
    public val maxSpan: Int = instrument.defaultMaxSpan,
) {
    init {
        require(capo in 0..<instrument.highestFret) {
            "The capo must be from fret 0 to ${instrument.highestFret - 1}, but was $capo"
        }
        require(maxSpan >= 1) { "The span must be at least 1 fret, but was $maxSpan" }
    }

    /** The highest fret to search, counted from the capo, so that no position goes past the instrument's limit. */
    internal val highestFret: Int
        get() = instrument.highestFret - capo
}
