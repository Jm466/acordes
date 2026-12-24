// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

/**
 * The ways of writing the half-diminished.
 *
 * @property symbol how it is written after the root.
 */
public enum class HalfDiminishedSymbol(
    public val symbol: String,
) {
    M7_FLAT_FIVE("m7♭5"),
    SLASHED_O("ø"),
}
