// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.domain

import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.ChordSymbolStyle
import org.acordes.notation.domain.NamingSystem

/**
 * The choices of the user that change the whole app (decisions 0066 and 0067).
 *
 * @property instrument the instrument the app opens on, the last one used.
 * @property namingSystem how notes and chords are named.
 * @property handedness whether diagrams are drawn for the right or the left hand.
 * @property diagramOrientation how diagrams are drawn.
 * @property chordSymbolStyle the symbol of each chord quality written in several ways.
 */
public data class Settings(
    public val instrument: Instrument,
    public val namingSystem: NamingSystem,
    public val handedness: Handedness,
    public val diagramOrientation: DiagramOrientation = DiagramOrientation.FOLLOW_SCREEN,
    public val chordSymbolStyle: ChordSymbolStyle = ChordSymbolStyle(),
) {
    public companion object {
        /**
         * Returns the settings the first-launch setup starts from with the device language [languageTag], such as "es"
         * or "pt-PT": the guitar, the naming system of that language and the right hand.
         */
        public fun defaultsFor(languageTag: String): Settings =
            Settings(
                instrument = Instrument.GUITAR,
                namingSystem = NamingSystem.defaultFor(languageTag),
                handedness = Handedness.RIGHT_HANDED,
            )
    }
}
