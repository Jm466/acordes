// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note
import org.acordes.music.domain.PitchClass

/** How the five notes between natural notes are spelled when they are the root of a chord (decision 0062). */
public enum class RootSpelling(
    private val notes: List<Note>,
) {
    /** The most usual spelling of each note: C♯, E♭, F♯, A♭ and B♭. */
    COMMON(
        listOf(
            Note(Letter.C),
            Note(Letter.C, Accidental.SHARP),
            Note(Letter.D),
            Note(Letter.E, Accidental.FLAT),
            Note(Letter.E),
            Note(Letter.F),
            Note(Letter.F, Accidental.SHARP),
            Note(Letter.G),
            Note(Letter.A, Accidental.FLAT),
            Note(Letter.A),
            Note(Letter.B, Accidental.FLAT),
            Note(Letter.B),
        ),
    ),

    /** The other spelling of the five altered notes: D♭, D♯, G♭, G♯ and A♯. */
    ALTERNATIVE(
        listOf(
            Note(Letter.C),
            Note(Letter.D, Accidental.FLAT),
            Note(Letter.D),
            Note(Letter.D, Accidental.SHARP),
            Note(Letter.E),
            Note(Letter.F),
            Note(Letter.G, Accidental.FLAT),
            Note(Letter.G),
            Note(Letter.G, Accidental.SHARP),
            Note(Letter.A),
            Note(Letter.A, Accidental.SHARP),
            Note(Letter.B),
        ),
    ),
    ;

    /** Returns the note that spells [pitchClass] in this spelling. */
    public fun noteOf(pitchClass: PitchClass): Note = notes[pitchClass.semitones]
}
