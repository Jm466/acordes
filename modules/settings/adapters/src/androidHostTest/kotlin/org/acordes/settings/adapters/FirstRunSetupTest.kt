// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import com.github.takahirom.roborazzi.captureRoboImage
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.domain.Handedness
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
class FirstRunSetupTest {
    @get:Rule
    val composeRule = createComposeRule()

    private var finishedWith: Settings? = null

    @Test
    fun `asks first for the instrument, with the guitar chosen`() {
        showSetup(Settings.defaultsFor("en"))

        composeRule.onNodeWithText("Which instrument do you play?").assertExists()
        composeRule.onNodeWithText("Guitar").assertIsSelected()
        composeRule.onNodeWithText("Previous").assertDoesNotExist()
        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/first_run_instrument.png")
    }

    @Test
    fun `finishes with the defaults after three taps on next`() {
        val defaults = Settings.defaultsFor("es")
        showSetup(defaults)

        composeRule.onNodeWithText("Next").performClick()
        composeRule.onNodeWithText("Solfège (Do Re Mi)").assertIsSelected()
        composeRule.onNodeWithText("Next").performClick()
        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/first_run_handedness.png")
        composeRule.onNodeWithText("Start").performClick()

        assertEquals(defaults, finishedWith)
    }

    @Test
    fun `finishes with the answers chosen in each step, going back when needed`() {
        showSetup(Settings.defaultsFor("en"))

        composeRule.onNodeWithText("Ukulele").performClick()
        composeRule.onNodeWithText("Next").performClick()
        composeRule.onNodeWithText("Previous").performClick()
        composeRule.onNodeWithText("Ukulele").assertIsSelected()
        composeRule.onNodeWithText("Next").performClick()
        composeRule.onNodeWithText("German (C D E … H)").performClick()
        composeRule.onNodeWithText("Next").performClick()
        composeRule.onNodeWithText("For left-handed players").performClick()
        assertNull(finishedWith)
        composeRule.onNodeWithText("Start").performClick()

        assertEquals(Settings(Instrument.UKULELE, NamingSystem.GERMAN, Handedness.LEFT_HANDED), finishedWith)
    }

    @Test
    @Config(qualifiers = "w891dp-h411dp-land")
    fun `scrolls its options above the buttons on a phone in landscape`() {
        showSetup(Settings.defaultsFor("en"))

        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/first_run_landscape.png")
    }

    private fun showSetup(initialSettings: Settings) {
        composeRule.setContent {
            MaterialTheme {
                FirstRunSetup(initialSettings = initialSettings, onFinish = { finishedWith = it })
            }
        }
    }
}
