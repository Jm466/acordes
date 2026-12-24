// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

import org.acordes.chords.domain.Chord
import org.acordes.instruments.domain.Instrument
import org.acordes.instruments.domain.Tuning

/**
 * A voicing that the user marked as a favorite. It belongs to an instrument and a capo, because the same frets sound
 * another chord on another instrument or with the capo on another fret (decision 0061).
 *
 * @property chord the chord that sounds, as in [VoicingQuery.chord].
 * @property instrument the instrument it is played on.
 * @property capo the fret where the capo is placed, or 0 without a capo.
 * @property tuning the open pitch of each course without the capo.
 * @property frets the fret of each course, as in [Voicing.frets].
 */
public data class FavoriteVoicing(
    public val chord: Chord,
    public val instrument: Instrument,
    public val capo: Int,
    public val tuning: Tuning,
    public val frets: List<Int?>,
) {
    public companion object {
        /** Returns the favorite for [voicing], found with [query]. */
        public fun of(
            query: VoicingQuery,
            voicing: Voicing,
        ): FavoriteVoicing =
            FavoriteVoicing(
                chord = query.chord,
                instrument = query.instrument,
                capo = query.capo,
                tuning = query.tuning,
                frets = voicing.frets,
            )
    }
}

/** Whether this favorite is a voicing of the chord, instrument, capo and tuning of [query]. */
public fun FavoriteVoicing.belongsTo(query: VoicingQuery): Boolean =
    chord == query.chord && instrument == query.instrument && capo == query.capo && tuning == query.tuning
