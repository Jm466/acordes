// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

/**
 * The ways of writing the major seventh.
 *
 * @property symbol how it is written after the root.
 */
public enum class MajorSeventhSymbol(
    public val symbol: String,
) {
    MAJ7("maj7"),
    TRIANGLE("Δ7"),
    SEVEN_M("7M"),
}
