// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.instruments.domain

import org.acordes.music.domain.Accidental.Companion.SHARP
import org.acordes.music.domain.Letter.A
import org.acordes.music.domain.Letter.B
import org.acordes.music.domain.Letter.C
import org.acordes.music.domain.Letter.D
import org.acordes.music.domain.Letter.E
import org.acordes.music.domain.Letter.F
import org.acordes.music.domain.Letter.G
import org.acordes.music.domain.Note
import org.acordes.music.domain.Pitch
import org.acordes.music.domain.PitchClass

/**
 * The supported instruments.
 *
 * @property standardTuning the open pitch of each course.
 * @property stringsPerCourse 1 for single strings, 2 for double courses. The strings of a course sound in unison and
 * are pressed together, so a course counts as one for fingering.
 * @property defaultMaxSpan how many consecutive frets the hand covers without moving, unless the user changes it.
 */
public enum class Instrument(
    public val standardTuning: Tuning,
    public val stringsPerCourse: Int,
    public val defaultMaxSpan: Int,
) {
    GUITAR(
        standardTuning =
            Tuning(
                listOf(
                    Pitch.of(Note(E), octave = 2),
                    Pitch.of(Note(A), octave = 2),
                    Pitch.of(Note(D), octave = 3),
                    Pitch.of(Note(G), octave = 3),
                    Pitch.of(Note(B), octave = 3),
                    Pitch.of(Note(E), octave = 4),
                ),
            ),
        stringsPerCourse = 1,
        defaultMaxSpan = 4,
    ),

    /** The Spanish laúd, not the lute. It shares its shapes with the bandurria, an octave lower. */
    LAUD(
        standardTuning =
            Tuning(
                listOf(
                    Pitch.of(Note(G, SHARP), octave = 2),
                    Pitch.of(Note(C, SHARP), octave = 3),
                    Pitch.of(Note(F, SHARP), octave = 3),
                    Pitch.of(Note(B), octave = 3),
                    Pitch.of(Note(E), octave = 4),
                    Pitch.of(Note(A), octave = 4),
                ),
            ),
        stringsPerCourse = 2,
        defaultMaxSpan = 4,
    ),
    BANDURRIA(
        standardTuning =
            Tuning(
                listOf(
                    Pitch.of(Note(G, SHARP), octave = 3),
                    Pitch.of(Note(C, SHARP), octave = 4),
                    Pitch.of(Note(F, SHARP), octave = 4),
                    Pitch.of(Note(B), octave = 4),
                    Pitch.of(Note(E), octave = 5),
                    Pitch.of(Note(A), octave = 5),
                ),
            ),
        stringsPerCourse = 2,
        defaultMaxSpan = 5,
    ),

    /** The soprano, concert and tenor ukuleles. The baritone has another tuning. */
    UKULELE(
        standardTuning =
            Tuning(
                listOf(
                    Pitch.of(Note(G), octave = 4),
                    Pitch.of(Note(C), octave = 4),
                    Pitch.of(Note(E), octave = 4),
                    Pitch.of(Note(A), octave = 4),
                ),
            ),
        stringsPerCourse = 1,
        defaultMaxSpan = 5,
    ),
    ;

    /** The highest fret in which positions are searched. From here on, the same shapes repeat an octave higher. */
    public val highestFret: Int
        get() = PitchClass.COUNT
}
