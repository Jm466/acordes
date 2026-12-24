// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.adapters")
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":modules:settings:core"))
            api(project(":modules:settings:domain"))
            api(libs.compose.foundation)
            api(libs.compose.runtime)
            api(libs.compose.runtime.saveable)
            api(libs.compose.ui)
            implementation(project(":modules:instruments:domain"))
            implementation(project(":modules:notation:domain"))
            implementation(libs.compose.components.resources)
            implementation(libs.compose.material3)
            implementation(libs.datastore.preferences)
            implementation(libs.kotlinx.coroutines.core)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.compose.runtime.saveable)
            implementation(libs.compose.ui.test.junit4)
            implementation(libs.datastore.preferences)
            implementation(libs.junit)
            implementation(libs.kotlin.test)
            implementation(libs.robolectric)
            implementation(libs.roborazzi)
            // Declares the activity that the Compose tests launch.
            runtimeOnly(libs.compose.ui.test.manifest)
        }
    }
}
