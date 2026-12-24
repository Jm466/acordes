// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.chords.domain.Chord

/**
 * Returns the name of this chord: its root in [system] followed by its symbol in [style]. In solfège a space separates
 * them, "Do m7", and in the other systems they are joined, "Cm7" (decision 0062).
 */
public fun Chord.nameIn(
    system: NamingSystem,
    style: ChordSymbolStyle = ChordSymbolStyle(),
): String {
    val rootName = root.nameIn(system)
    val symbol = style.symbolOf(type)
    val separator = if (system == NamingSystem.SOLFEGE && symbol.isNotEmpty()) " " else ""
    return rootName + separator + symbol
}
