// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.settings.domain.Settings

/**
 * Loads the settings the app starts with.
 *
 * @param store where the settings are kept.
 * @param languageTag the device language, such as "es" or "pt-PT", which chooses the default naming system.
 */
public class LoadSettings(
    private val store: SettingsStore,
    private val languageTag: String,
) {
    /**
     * Returns the saved settings or, before the first-launch setup has been finished, the defaults it starts from
     * (decision 0066).
     */
    public suspend operator fun invoke(): LoadedSettings {
        val saved = store.load()
        return if (saved == null) {
            LoadedSettings(Settings.defaultsFor(languageTag), isFirstRun = true)
        } else {
            LoadedSettings(saved, isFirstRun = false)
        }
    }
}
