// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import org.acordes.settings.core.SettingsStore
import org.acordes.settings.domain.Settings

/** Keeps the settings in memory. */
internal class FakeSettingsStore(
    saved: Settings? = null,
) : SettingsStore {
    // The app saves from a background thread.
    @Volatile
    var saved: Settings? = saved
        private set

    override suspend fun load(): Settings? = saved

    override suspend fun save(settings: Settings) {
        saved = settings
    }
}
