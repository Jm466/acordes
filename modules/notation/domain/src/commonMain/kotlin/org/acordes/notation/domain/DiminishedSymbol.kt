// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

/**
 * The ways of writing the diminished.
 *
 * @property symbol how it is written after the root.
 */
public enum class DiminishedSymbol(
    public val symbol: String,
) {
    DIM("dim"),

    /** The degree sign, not the masculine ordinal º. */
    DEGREE("°"),
}
