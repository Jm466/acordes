// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

/**
 * One of the twelve notes of the chromatic scale, regardless of octave and spelling: C♯ and D♭ share it.
 *
 * @property semitones distance from C, from 0 to 11.
 */
public data class PitchClass(
    public val semitones: Int,
) {
    init {
        require(semitones in 0..<COUNT) { "A pitch class must be from 0 to 11, but was $semitones" }
    }

    public companion object {
        /** The number of semitones in an octave. */
        public const val COUNT: Int = 12

        /** Returns the pitch class [semitones] above C, or below it when negative, folding octaves. */
        public fun of(semitones: Int): PitchClass = PitchClass(semitones.mod(COUNT))
    }
}
