// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.learning.adapters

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
class LearningScreenTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `shows its title and what the section will hold`() {
        composeRule.setContent {
            MaterialTheme {
                LearningScreen()
            }
        }

        composeRule.onNodeWithText("Learn").assertExists()
        composeRule.onRoot().captureRoboImage("src/androidHostTest/screenshots/learning.png")
    }
}
