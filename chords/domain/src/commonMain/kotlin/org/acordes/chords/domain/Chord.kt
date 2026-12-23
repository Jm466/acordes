// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Note
import org.acordes.music.domain.PitchClass

/**
 * A chord: a [type] built on a [root]. C♯ major and D♭ major are different chords that sound the same.
 *
 * @property root the note that names the chord and from which its formula is counted.
 * @property type the chord's quality.
 */
public data class Chord(
    public val root: Note,
    public val type: ChordType,
) {
    /** The chord's notes in the order of the type's formula, spelled according to the root. */
    public val notes: List<Note>
        get() = type.intervals.map { root + it }

    /** The sounds that form the chord, regardless of their spelling. */
    public val pitchClasses: Set<PitchClass>
        get() = notes.mapTo(mutableSetOf()) { it.pitchClass }
}
