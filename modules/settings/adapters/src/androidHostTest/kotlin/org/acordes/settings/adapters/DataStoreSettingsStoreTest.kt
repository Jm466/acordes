// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.runBlocking
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.AugmentedSymbol
import org.acordes.notation.domain.ChordSymbolStyle
import org.acordes.notation.domain.DiminishedSymbol
import org.acordes.notation.domain.HalfDiminishedSymbol
import org.acordes.notation.domain.MajorSeventhSymbol
import org.acordes.notation.domain.MinorSymbol
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.domain.DiagramOrientation
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DataStoreSettingsStoreTest {
    private val dataStore = FakePreferencesDataStore()
    private val store = DataStoreSettingsStore(dataStore)

    @Test
    fun `loads nothing before any settings have been saved`() {
        assertNull(runBlocking { store.load() })
    }

    @Test
    fun `loads every value that was saved`() {
        val settings =
            Settings(
                instrument = Instrument.BANDURRIA,
                namingSystem = NamingSystem.GERMAN,
                handedness = Handedness.LEFT_HANDED,
                diagramOrientation = DiagramOrientation.HORIZONTAL,
                chordSymbolStyle =
                    ChordSymbolStyle(
                        majorSeventh = MajorSeventhSymbol.entries.last(),
                        minor = MinorSymbol.MINUS,
                        diminished = DiminishedSymbol.entries.last(),
                        augmented = AugmentedSymbol.entries.last(),
                        halfDiminished = HalfDiminishedSymbol.entries.last(),
                    ),
            )

        val loaded =
            runBlocking {
                store.save(settings)
                store.load()
            }

        assertEquals(settings, loaded)
    }

    @Test
    fun `uses the defaults for the values that were not saved, such as those added by a later version`() {
        val loaded =
            runBlocking {
                dataStore.edit { preferences ->
                    preferences[stringPreferencesKey("instrument")] = "UKULELE"
                    preferences[stringPreferencesKey("naming_system")] = "ENGLISH"
                    preferences[stringPreferencesKey("handedness")] = "RIGHT_HANDED"
                    preferences[stringPreferencesKey("diagram_orientation")] = "DIAGONAL"
                }
                store.load()
            }

        assertEquals(Settings(Instrument.UKULELE, NamingSystem.ENGLISH, Handedness.RIGHT_HANDED), loaded)
    }

    @Test
    fun `loads nothing when the first-launch answers are incomplete`() {
        val loaded =
            runBlocking {
                dataStore.edit { it[stringPreferencesKey("instrument")] = "GUITAR" }
                store.load()
            }

        assertNull(loaded)
    }
}
