// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.v2.runAndroidComposeUiTest
import androidx.test.core.app.ApplicationProvider
import org.acordes.settings.domain.Settings
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], application = InMemoryAcordesApplication::class, qualifiers = "es-w411dp-h891dp-port")
class MainActivityTest {
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun `saves the answers of the first-launch setup, preselected for the device language`() {
        val store = ApplicationProvider.getApplicationContext<InMemoryAcordesApplication>().settingsStore

        runAndroidComposeUiTest<MainActivity> {
            onNodeWithText("Siguiente").performClick()
            onNodeWithText("Siguiente").performClick()
            onNodeWithText("Empezar").performClick()
            waitUntil { store.saved != null }
        }

        assertEquals(Settings.defaultsFor("es"), store.saved)
    }
}
