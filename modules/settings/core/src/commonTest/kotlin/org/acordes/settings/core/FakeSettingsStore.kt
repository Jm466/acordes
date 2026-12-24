// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.settings.domain.Settings

/** Keeps the settings in memory. */
internal class FakeSettingsStore(
    private var saved: Settings? = null,
) : SettingsStore {
    override suspend fun load(): Settings? = saved

    override suspend fun save(settings: Settings) {
        saved = settings
    }
}
