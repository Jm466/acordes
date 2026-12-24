// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.AugmentedSymbol
import org.acordes.notation.domain.ChordSymbolStyle
import org.acordes.notation.domain.DiminishedSymbol
import org.acordes.notation.domain.HalfDiminishedSymbol
import org.acordes.notation.domain.MajorSeventhSymbol
import org.acordes.notation.domain.MinorSymbol
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.core.SettingsStore
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings

private val INSTRUMENT = stringPreferencesKey("instrument")
private val NAMING_SYSTEM = stringPreferencesKey("naming_system")
private val HANDEDNESS = stringPreferencesKey("handedness")
private val DIAGRAM_ORIENTATION = stringPreferencesKey("diagram_orientation")
private val MAJOR_SEVENTH_SYMBOL = stringPreferencesKey("major_seventh_symbol")
private val MINOR_SYMBOL = stringPreferencesKey("minor_symbol")
private val DIMINISHED_SYMBOL = stringPreferencesKey("diminished_symbol")
private val AUGMENTED_SYMBOL = stringPreferencesKey("augmented_symbol")
private val HALF_DIMINISHED_SYMBOL = stringPreferencesKey("half_diminished_symbol")

/**
 * Keeps the settings in DataStore Preferences, each value under its own key by its enum name.
 *
 * Instrument, naming system and handedness are always saved together by the first-launch setup, so the settings count
 * as saved only when the three are there. The other values fall back to their defaults when missing, so that settings
 * added in later versions need no migration.
 */
internal class DataStoreSettingsStore(
    private val dataStore: DataStore<Preferences>,
) : SettingsStore {
    override suspend fun load(): Settings? {
        val preferences = dataStore.data.first()
        return preferences.toSettings()
    }

    override suspend fun save(settings: Settings) {
        dataStore.edit { it.write(settings) }
    }
}

private fun Preferences.toSettings(): Settings? {
    val instrument = enumOrNull<Instrument>(INSTRUMENT)
    val namingSystem = enumOrNull<NamingSystem>(NAMING_SYSTEM)
    val handedness = enumOrNull<Handedness>(HANDEDNESS)
    if (instrument == null || namingSystem == null || handedness == null) return null
    val defaults = Settings(instrument, namingSystem, handedness)
    return defaults.copy(
        diagramOrientation = enumOrNull(DIAGRAM_ORIENTATION) ?: defaults.diagramOrientation,
        chordSymbolStyle = toChordSymbolStyle(defaults.chordSymbolStyle),
    )
}

private fun Preferences.toChordSymbolStyle(defaults: ChordSymbolStyle): ChordSymbolStyle =
    ChordSymbolStyle(
        majorSeventh = enumOrNull<MajorSeventhSymbol>(MAJOR_SEVENTH_SYMBOL) ?: defaults.majorSeventh,
        minor = enumOrNull<MinorSymbol>(MINOR_SYMBOL) ?: defaults.minor,
        diminished = enumOrNull<DiminishedSymbol>(DIMINISHED_SYMBOL) ?: defaults.diminished,
        augmented = enumOrNull<AugmentedSymbol>(AUGMENTED_SYMBOL) ?: defaults.augmented,
        halfDiminished = enumOrNull<HalfDiminishedSymbol>(HALF_DIMINISHED_SYMBOL) ?: defaults.halfDiminished,
    )

private fun MutablePreferences.write(settings: Settings) {
    val style = settings.chordSymbolStyle
    this[INSTRUMENT] = settings.instrument.name
    this[NAMING_SYSTEM] = settings.namingSystem.name
    this[HANDEDNESS] = settings.handedness.name
    this[DIAGRAM_ORIENTATION] = settings.diagramOrientation.name
    this[MAJOR_SEVENTH_SYMBOL] = style.majorSeventh.name
    this[MINOR_SYMBOL] = style.minor.name
    this[DIMINISHED_SYMBOL] = style.diminished.name
    this[AUGMENTED_SYMBOL] = style.augmented.name
    this[HALF_DIMINISHED_SYMBOL] = style.halfDiminished.name
}

// Null when nothing is saved under the key or it names an entry that no longer exists.
private inline fun <reified T : Enum<T>> Preferences.enumOrNull(key: Preferences.Key<String>): T? {
    val name = this[key]
    return enumValues<T>().firstOrNull { it.name == name }
}
