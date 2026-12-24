// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import androidx.activity.OnBackPressedDispatcher
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import com.github.takahirom.roborazzi.captureRoboImage
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.core.LoadSettings
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class AcordesAppTest {
    @get:Rule
    val composeRule = createComposeRule()

    private lateinit var backDispatcher: OnBackPressedDispatcher
    private val savedSettings = Settings(Instrument.GUITAR, NamingSystem.SOLFEGE, Handedness.RIGHT_HANDED)
    private val changes = mutableListOf<Settings>()

    @Test
    @Config(sdk = [STATIC_COLOR_SDK], qualifiers = PHONE)
    fun `shows the first-launch setup in its own light colors until it is finished`() {
        showApp(savedSettings = null)
        capture("first_run_phone_light_static_color")

        composeRule.onNodeWithText("Next").performClick()
        composeRule.onNodeWithText("Next").performClick()
        composeRule.onNodeWithText("Start").performClick()

        assertEquals(listOf(Settings.defaultsFor("en")), changes)
        composeRule.onNode(hasText("Chords") and isSelectable()).assertIsSelected()
    }

    @Test
    @Config(sdk = [STATIC_COLOR_SDK], qualifiers = "$PHONE-night")
    fun `opens on the chords section in its own dark colors once the setup has been finished`() {
        showApp(savedSettings)

        composeRule.onNode(hasText("Chords") and isSelectable()).assertIsSelected()
        capture("chords_phone_dark_static_color")
    }

    @Test
    @Config(sdk = [DYNAMIC_COLOR_SDK], qualifiers = TABLET_NIGHT)
    fun `shows the sections in a navigation rail with the dark colors of the wallpaper on a tablet`() {
        showApp(savedSettings)

        capture("chords_tablet_dark_dynamic_color")
    }

    @Test
    @Config(sdk = [DYNAMIC_COLOR_SDK], qualifiers = PHONE)
    fun `saves a setting changed in the settings section, shown in the light colors of the wallpaper`() {
        showApp(savedSettings)

        composeRule.onNode(hasText("Settings") and isSelectable()).performClick()
        capture("settings_phone_light_dynamic_color")
        composeRule.onNodeWithText("Instrument").performClick()
        composeRule.onNodeWithText("Ukulele").performClick()

        assertEquals(listOf(savedSettings.copy(instrument = Instrument.UKULELE)), changes)
        composeRule.onNodeWithText("Ukulele").assertExists()
    }

    @Test
    @Config(sdk = [DYNAMIC_COLOR_SDK], qualifiers = PHONE)
    fun `goes back to the chords section from any other section`() {
        showApp(savedSettings)

        composeRule.onNode(hasText("Identify") and isSelectable()).performClick()
        composeRule.onNode(hasText("Learn") and isSelectable()).performClick()
        composeRule.onNode(hasText("Learn") and isSelectable()).assertIsSelected()
        composeRule.runOnUiThread { backDispatcher.onBackPressed() }

        composeRule.onNode(hasText("Chords") and isSelectable()).assertIsSelected()
    }

    private fun showApp(savedSettings: Settings?) {
        val loadSettings = LoadSettings(FakeSettingsStore(savedSettings), languageTag = "en")
        composeRule.setContent {
            backDispatcher = checkNotNull(LocalOnBackPressedDispatcherOwner.current).onBackPressedDispatcher
            AcordesApp(loadSettings = loadSettings, onSettingsChange = { changes += it })
        }
    }

    private fun capture(name: String) {
        composeRule.onRoot().captureRoboImage("src/test/screenshots/$name.png")
    }

    private companion object {
        /** Robolectric draws from API 26 on; CI launches the app on API 24, the oldest supported version. */
        const val STATIC_COLOR_SDK = 26
        const val DYNAMIC_COLOR_SDK = 36
        const val PHONE = "w411dp-h891dp-port"
        const val TABLET_NIGHT = "w1280dp-h800dp-land-night"
    }
}
