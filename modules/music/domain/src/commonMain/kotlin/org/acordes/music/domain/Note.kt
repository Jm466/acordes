// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

/**
 * A spelled note, without octave. C♯ and D♭ are different notes that share a [pitchClass].
 *
 * @property letter the natural note that is altered.
 * @property accidental the alteration of the letter.
 */
public data class Note(
    public val letter: Letter,
    public val accidental: Accidental = Accidental.NATURAL,
) {
    /** The sound of this note, regardless of its spelling. */
    public val pitchClass: PitchClass
        get() = PitchClass.of(letter.semitones + accidental.semitones)

    /**
     * Returns the note [interval] above this one, spelled with the letter that the interval's number requires: a major
     * third above C♯ is E♯, not F.
     */
    public operator fun plus(interval: Interval): Note {
        val steps = letter.ordinal + interval.number - 1
        val octaves = steps / Letter.entries.size
        val target = Letter.entries[steps % Letter.entries.size]
        val naturalDistance = octaves * PitchClass.COUNT + target.semitones - letter.semitones
        return Note(
            letter = target,
            accidental = Accidental(accidental.semitones + interval.semitones - naturalDistance),
        )
    }
}
