// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.settings.domain.Settings

/** Saves the settings chosen in the first-launch setup or changed in the settings screen. */
public class SaveSettings(
    private val store: SettingsStore,
) {
    /** Saves [settings]. Once saved, the first-launch setup is not shown again. */
    public suspend operator fun invoke(settings: Settings) {
        store.save(settings)
    }
}
