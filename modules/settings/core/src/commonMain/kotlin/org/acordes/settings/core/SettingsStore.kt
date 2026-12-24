// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.settings.domain.Settings

/** Keeps the user's settings between launches. */
public interface SettingsStore {
    /** Returns the settings last saved, or null if none have been saved yet. */
    public suspend fun load(): Settings?

    /** Saves [settings], replacing the ones saved before. */
    public suspend fun save(settings: Settings)
}
