// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

/**
 * The ways of writing the minor.
 *
 * @property symbol how it is written after the root.
 */
public enum class MinorSymbol(
    public val symbol: String,
) {
    M("m"),
    MIN("min"),

    /** The minus sign, not a hyphen. */
    MINUS("−"),
}
