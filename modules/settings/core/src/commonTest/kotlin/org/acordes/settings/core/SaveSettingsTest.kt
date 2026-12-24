// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import kotlin.test.Test
import kotlin.test.assertEquals

class SaveSettingsTest {
    @Test
    fun `saved settings are loaded on the next launch instead of the first-run defaults`() {
        val store = FakeSettingsStore()
        val settings = Settings(Instrument.LAUD, NamingSystem.SOLFEGE, Handedness.LEFT_HANDED)

        val loaded =
            runSuspending {
                SaveSettings(store)(settings)
                LoadSettings(store, languageTag = "en")()
            }

        assertEquals(LoadedSettings(settings, isFirstRun = false), loaded)
    }
}
