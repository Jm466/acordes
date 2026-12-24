// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import kotlinx.coroutines.launch
import org.acordes.settings.core.LoadSettings
import org.acordes.settings.core.SaveSettings

/** The app's only activity, which connects the use cases and adapters and shows [AcordesApp]. */
public class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val application = application as AcordesApplication
        val deviceLanguage = resources.configuration.locales[0].toLanguageTag()
        val loadSettings = LoadSettings(application.settingsStore, deviceLanguage)
        val saveSettings = SaveSettings(application.settingsStore)
        setContent {
            AcordesApp(
                loadSettings = loadSettings,
                onSettingsChange = { settings -> application.scope.launch { saveSettings(settings) } },
            )
        }
    }
}
