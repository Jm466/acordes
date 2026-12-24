// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import org.acordes.settings.domain.Settings

/**
 * The settings the app starts with.
 *
 * @property settings the saved settings, or the defaults on the first run.
 * @property isFirstRun whether the first-launch setup has to be shown, because no settings have been saved yet.
 */
public data class LoadedSettings(
    public val settings: Settings,
    public val isFirstRun: Boolean,
)
