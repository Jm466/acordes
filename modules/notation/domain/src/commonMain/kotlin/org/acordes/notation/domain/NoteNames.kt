// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note

private val SOLFEGE_NAMES =
    mapOf(
        Letter.C to "Do",
        Letter.D to "Re",
        Letter.E to "Mi",
        Letter.F to "Fa",
        Letter.G to "Sol",
        Letter.A to "La",
        Letter.B to "Si",
    )

// Double accidentals repeat the sign instead of using 𝄪 and 𝄫, which many fonts on Android lack (decision 0062).
private const val SHARP_SIGN = "♯"
private const val FLAT_SIGN = "♭"
private const val GERMAN_SHARP = "is"
private const val GERMAN_FLAT = "es"

/** Returns the name of this note in [system], such as "Si♭", "B♭" or "B". */
public fun Note.nameIn(system: NamingSystem): String =
    when (system) {
        NamingSystem.SOLFEGE -> SOLFEGE_NAMES.getValue(letter) + accidentalSigns()
        NamingSystem.ENGLISH -> letter.name + accidentalSigns()
        NamingSystem.GERMAN -> germanName()
    }

private fun Note.accidentalSigns(): String {
    val semitones = accidental.semitones
    return if (semitones >= 0) SHARP_SIGN.repeat(semitones) else FLAT_SIGN.repeat(-semitones)
}

// B♭ is B and B is H; E♭ and A♭ drop the e of the suffix: Es, As. Further flats add the whole suffix: Eses, Heses.
private fun Note.germanName(): String {
    val semitones = accidental.semitones
    val flats = -semitones
    return when {
        letter == Letter.B && flats == 1 -> "B"
        letter == Letter.B -> "H" + germanSuffix(semitones)
        flats > 0 && (letter == Letter.E || letter == Letter.A) -> letter.name + "s" + GERMAN_FLAT.repeat(flats - 1)
        else -> letter.name + germanSuffix(semitones)
    }
}

private fun germanSuffix(semitones: Int): String =
    if (semitones >= 0) GERMAN_SHARP.repeat(semitones) else GERMAN_FLAT.repeat(-semitones)
