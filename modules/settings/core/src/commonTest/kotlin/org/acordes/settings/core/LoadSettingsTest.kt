// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import kotlin.test.Test
import kotlin.test.assertEquals

class LoadSettingsTest {
    @Test
    fun `returns the defaults of the device language as a first run when nothing has been saved`() {
        val loadSettings = LoadSettings(FakeSettingsStore(), languageTag = "it-IT")

        val loaded = runSuspending { loadSettings() }

        assertEquals(LoadedSettings(Settings.defaultsFor("it-IT"), isFirstRun = true), loaded)
    }

    @Test
    fun `returns the saved settings once the first run has been finished`() {
        val saved = Settings(Instrument.UKULELE, NamingSystem.GERMAN, Handedness.LEFT_HANDED)
        val loadSettings = LoadSettings(FakeSettingsStore(saved), languageTag = "es")

        val loaded = runSuspending { loadSettings() }

        assertEquals(LoadedSettings(saved, isFirstRun = false), loaded)
    }
}
