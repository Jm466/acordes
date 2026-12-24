// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

/**
 * The ways of writing the augmented.
 *
 * @property symbol how it is written after the root.
 */
public enum class AugmentedSymbol(
    public val symbol: String,
) {
    AUG("aug"),
    PLUS("+"),
}
