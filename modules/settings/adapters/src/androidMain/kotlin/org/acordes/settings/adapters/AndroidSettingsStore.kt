// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import org.acordes.settings.core.SettingsStore

// The delegate keeps one DataStore per process: two instances on the same file would corrupt it.
private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/** Returns the store that keeps the settings in the app's private files. */
public fun createSettingsStore(context: Context): SettingsStore =
    DataStoreSettingsStore(context.applicationContext.settingsDataStore)
