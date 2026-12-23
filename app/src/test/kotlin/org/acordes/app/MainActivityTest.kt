// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import androidx.test.core.app.ActivityScenario
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureScreenRoboImage
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode
import kotlin.test.Test

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class MainActivityTest {
    @Test
    @Config(sdk = [STATIC_COLOR_SDK], qualifiers = PHONE)
    fun `shows its own light colors when the system has no dynamic color`() {
        captureApp("phone_light_static_color")
    }

    @Test
    @Config(sdk = [STATIC_COLOR_SDK], qualifiers = "$PHONE-night")
    fun `shows its own dark colors in dark mode when the system has no dynamic color`() {
        captureApp("phone_dark_static_color")
    }

    @Test
    @Config(sdk = [DYNAMIC_COLOR_SDK], qualifiers = PHONE)
    fun `shows the light colors of the wallpaper when the system has dynamic color`() {
        captureApp("phone_light_dynamic_color")
    }

    @Test
    @Config(sdk = [DYNAMIC_COLOR_SDK], qualifiers = TABLET_NIGHT)
    fun `shows the dark colors of the wallpaper on a tablet in dark mode`() {
        captureApp("tablet_dark_dynamic_color")
    }

    @OptIn(ExperimentalRoborazziApi::class)
    private fun captureApp(name: String) {
        ActivityScenario.launch(MainActivity::class.java).use {
            captureScreenRoboImage("src/test/screenshots/$name.png")
        }
    }

    private companion object {
        /** Robolectric draws from API 26 on; CI launches the app on API 24, the oldest supported version. */
        const val STATIC_COLOR_SDK = 26
        const val DYNAMIC_COLOR_SDK = 36
        const val PHONE = "w411dp-h891dp-port"
        const val TABLET_NIGHT = "w1280dp-h800dp-land-night"
    }
}
