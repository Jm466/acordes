// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import org.acordes.settings.adapters.createSettingsStore
import org.acordes.settings.core.SettingsStore

/** Holds what must live as long as the process, not as long as a screen. Open so that tests can replace the store. */
public open class AcordesApplication : Application() {
    /** Runs the saves, which a screen rotation must not cancel half done. DataStore moves its own work off the UI. */
    internal val scope: CoroutineScope = CoroutineScope(SupervisorJob())

    internal open val settingsStore: SettingsStore by lazy { createSettingsStore(this) }
}
