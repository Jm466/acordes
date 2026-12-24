// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.domain

import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.ChordSymbolStyle
import org.acordes.notation.domain.NamingSystem
import kotlin.test.Test
import kotlin.test.assertEquals

class SettingsTest {
    @Test
    fun `defaults to the guitar, the right hand, a diagram that follows the screen and common symbols`() {
        val expected =
            Settings(
                instrument = Instrument.GUITAR,
                namingSystem = NamingSystem.SOLFEGE,
                handedness = Handedness.RIGHT_HANDED,
                diagramOrientation = DiagramOrientation.FOLLOW_SCREEN,
                chordSymbolStyle = ChordSymbolStyle(),
            )

        assertEquals(expected, Settings.defaultsFor("es-ES"))
    }

    @Test
    fun `takes the default naming system from the device language`() {
        assertEquals(NamingSystem.GERMAN, Settings.defaultsFor("de").namingSystem)
        assertEquals(NamingSystem.ENGLISH, Settings.defaultsFor("en-US").namingSystem)
    }
}
