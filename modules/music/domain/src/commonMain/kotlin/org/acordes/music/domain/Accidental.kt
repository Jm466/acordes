// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

/**
 * The alteration of a natural note, in semitones: positive for sharps, negative for flats.
 *
 * It is not limited to double accidentals, so that every interval above every note can be spelled.
 *
 * @property semitones how far the note moves from its natural position.
 */
public data class Accidental(
    public val semitones: Int,
) {
    public companion object {
        /** 𝄫: two semitones down. */
        public val DOUBLE_FLAT: Accidental = Accidental(semitones = -2)

        /** ♭: one semitone down. */
        public val FLAT: Accidental = Accidental(semitones = -1)

        /** No alteration. */
        public val NATURAL: Accidental = Accidental(semitones = 0)

        /** ♯: one semitone up. */
        public val SHARP: Accidental = Accidental(semitones = 1)

        /** 𝄪: two semitones up. */
        public val DOUBLE_SHARP: Accidental = Accidental(semitones = 2)
    }
}
