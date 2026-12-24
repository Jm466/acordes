// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.adapters

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [36], qualifiers = "w411dp-h891dp-port")
class ChordsScreensTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `the chords section shows its title and what it will hold`() {
        composeRule.setContent {
            MaterialTheme {
                ChordsScreen()
            }
        }

        composeRule.onNodeWithText("Chords").assertExists()
        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/chords.png")
    }

    @Test
    fun `the identify section shows its title and what it will hold`() {
        composeRule.setContent {
            MaterialTheme {
                IdentifyChordScreen()
            }
        }

        composeRule.onNodeWithText("Identify").assertExists()
        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/identify.png")
    }
}
