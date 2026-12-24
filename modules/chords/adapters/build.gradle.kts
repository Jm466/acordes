// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.adapters")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.runtime)
            api(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.compose.ui.test.junit4)
            implementation(libs.junit)
            implementation(libs.kotlin.test)
            implementation(libs.robolectric)
            implementation(libs.roborazzi)
            // Declares the activity that the Compose tests launch.
            runtimeOnly(libs.compose.ui.test.manifest)
        }
    }
}
