// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.chords.domain.ChordType

/**
 * The symbol the user chose for each chord quality that is written in several ways (decisions 0042 and 0062). By
 * default, the most widely used ones.
 *
 * @property majorSeventh the symbol of the major seventh.
 * @property minor the symbol of the minor, also used in the minor seventh: m7, min7, −7.
 * @property diminished the symbol of the diminished.
 * @property augmented the symbol of the augmented.
 * @property halfDiminished the symbol of the half-diminished.
 */
public data class ChordSymbolStyle(
    public val majorSeventh: MajorSeventhSymbol = MajorSeventhSymbol.MAJ7,
    public val minor: MinorSymbol = MinorSymbol.M,
    public val diminished: DiminishedSymbol = DiminishedSymbol.DIM,
    public val augmented: AugmentedSymbol = AugmentedSymbol.AUG,
    public val halfDiminished: HalfDiminishedSymbol = HalfDiminishedSymbol.M7_FLAT_FIVE,
)

/** Returns the symbol of [type] in this style: empty for the major, which is written with its root alone. */
public fun ChordSymbolStyle.symbolOf(type: ChordType): String =
    when (type) {
        ChordType.MAJOR -> ""
        ChordType.MINOR -> minor.symbol
        ChordType.DOMINANT_SEVENTH -> "7"
        ChordType.MAJOR_SEVENTH -> majorSeventh.symbol
        ChordType.MINOR_SEVENTH -> minor.symbol + "7"
        ChordType.DIMINISHED -> diminished.symbol
        ChordType.AUGMENTED -> augmented.symbol
        ChordType.SUSPENDED_SECOND -> "sus2"
        ChordType.SUSPENDED_FOURTH -> "sus4"
        ChordType.SIXTH -> "6"
        ChordType.NINTH -> "9"
        ChordType.ADDED_NINTH -> "add9"
        ChordType.HALF_DIMINISHED -> halfDiminished.symbol
    }
