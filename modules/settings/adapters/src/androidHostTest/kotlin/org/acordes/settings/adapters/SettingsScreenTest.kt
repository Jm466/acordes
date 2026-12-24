// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureRoboImage
import com.github.takahirom.roborazzi.captureScreenRoboImage
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.MinorSymbol
import org.acordes.settings.domain.DiagramOrientation
import org.acordes.settings.domain.Settings
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-port")
class SettingsScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val settings = Settings.defaultsFor("en")
    private var changedTo: Settings? = null

    @Test
    fun `shows every setting with its current value`() {
        showSettings()

        composeRule.onNodeWithText("Guitar").assertExists()
        composeRule.onNodeWithText("Follow the screen").assertExists()
        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/settings.png")
    }

    @OptIn(ExperimentalRoborazziApi::class)
    @Test
    fun `changes the instrument chosen in its dialog`() {
        showSettings()

        composeRule.onNodeWithText("Instrument").performClick()
        // The dialog is a window of its own, so the whole screen is captured.
        captureScreenRoboImage("src/androidHostTest/screenshots/settings_instrument_dialog.png")
        composeRule.onNodeWithText("Laúd").performClick()

        assertEquals(settings.copy(instrument = Instrument.LAUD), changedTo)
        composeRule.onNodeWithText("Laúd").assertDoesNotExist()
    }

    @Test
    fun `changes the diagram orientation`() {
        showSettings()

        composeRule.onNodeWithText("Diagram orientation").performClick()
        composeRule.onNodeWithText("Always horizontal").performClick()

        assertEquals(settings.copy(diagramOrientation = DiagramOrientation.HORIZONTAL), changedTo)
    }

    @Test
    fun `changes the symbol of a chord quality`() {
        showSettings()

        composeRule.onNode(hasScrollAction()).performScrollToNode(hasText("Minor"))
        composeRule.onNodeWithText("Minor").performClick()
        composeRule.onNodeWithText("min").performClick()

        assertEquals(
            settings.copy(chordSymbolStyle = settings.chordSymbolStyle.copy(minor = MinorSymbol.MIN)),
            changedTo,
        )
    }

    @Test
    fun `leaves the settings unchanged when a dialog is cancelled`() {
        showSettings()

        composeRule.onNodeWithText("Handedness").performClick()
        composeRule.onNodeWithText("Cancel").performClick()

        assertNull(changedTo)
        composeRule.onNodeWithText("For left-handed players").assertDoesNotExist()
    }

    private fun showSettings() {
        composeRule.setContent {
            MaterialTheme {
                SettingsScreen(settings = settings, onSettingsChange = { changedTo = it })
            }
        }
    }
}
