// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.acordes.settings.adapters.FirstRunSetup
import org.acordes.settings.core.LoadSettings
import org.acordes.settings.core.LoadedSettings
import org.acordes.settings.domain.Settings

/**
 * The root of the UI: the first-launch setup until it has been finished, and the app's sections afterwards.
 *
 * @param loadSettings loads the settings the app starts with.
 * @param onSettingsChange saves the settings each time the user chooses or changes them.
 * @param modifier the modifier applied to the screen shown.
 */
@Composable
internal fun AcordesApp(
    loadSettings: LoadSettings,
    onSettingsChange: (Settings) -> Unit,
    modifier: Modifier = Modifier,
) {
    var loaded by remember { mutableStateOf<LoadedSettings?>(null) }
    LaunchedEffect(loadSettings) {
        loaded = loadSettings()
    }
    AcordesTheme {
        val current = loaded
        when {
            // Loading takes a moment, so an empty surface avoids showing the setup to someone who finished it.
            current == null -> {
                Surface(modifier = modifier.fillMaxSize()) {}
            }

            current.isFirstRun -> {
                FirstRunSetup(
                    initialSettings = current.settings,
                    onFinish = { settings ->
                        onSettingsChange(settings)
                        loaded = LoadedSettings(settings, isFirstRun = false)
                    },
                    modifier = modifier,
                )
            }

            else -> {
                MainNavigation(
                    settings = current.settings,
                    onSettingsChange = { settings ->
                        onSettingsChange(settings)
                        loaded = current.copy(settings = settings)
                    },
                    modifier = modifier,
                )
            }
        }
    }
}
