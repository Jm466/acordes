// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

/**
 * A sound at an exact height, as opposed to a [Note], which has no octave, or a [PitchClass].
 *
 * @property midiNumber the pitch in semitones on the MIDI scale, where C4 (middle C) is 60 and A4 is 69.
 */
public data class Pitch(
    public val midiNumber: Int,
) : Comparable<Pitch> {
    /** The note of this pitch, regardless of its octave. */
    public val pitchClass: PitchClass
        get() = PitchClass.of(midiNumber)

    /** Returns the pitch [semitones] above this one, or below it when negative. */
    public operator fun plus(semitones: Int): Pitch = Pitch(midiNumber + semitones)

    override fun compareTo(other: Pitch): Int = midiNumber.compareTo(other.midiNumber)

    public companion object {
        // The octave in which MIDI starts counting.
        private const val FIRST_MIDI_OCTAVE = -1

        /**
         * Returns the pitch of [note] in [octave], in scientific pitch notation.
         *
         * The octave is that of the letter, so C♭4 is a semitone below C4 and sounds the same as B3.
         */
        public fun of(
            note: Note,
            octave: Int,
        ): Pitch {
            val octaveStart = (octave - FIRST_MIDI_OCTAVE) * PitchClass.COUNT
            val semitonesInOctave = note.letter.semitones + note.accidental.semitones
            return Pitch(octaveStart + semitonesInOctave)
        }
    }
}
