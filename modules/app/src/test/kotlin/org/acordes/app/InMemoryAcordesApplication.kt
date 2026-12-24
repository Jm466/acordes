// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

/** The app with its settings kept in memory instead of a DataStore file. */
internal class InMemoryAcordesApplication : AcordesApplication() {
    override val settingsStore: FakeSettingsStore = FakeSettingsStore()
}
