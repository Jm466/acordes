// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

/**
 * The seven natural note names, in ascending order from C.
 *
 * @property semitones distance in semitones from C up to this natural note.
 */
public enum class Letter(
    public val semitones: Int,
) {
    C(semitones = 0),
    D(semitones = 2),
    E(semitones = 4),
    F(semitones = 5),
    G(semitones = 7),
    A(semitones = 9),
    B(semitones = 11),
}
