// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.app")
}

dependencies {
    implementation(project(":modules:chords:adapters"))
    implementation(project(":modules:learning:adapters"))
    implementation(project(":modules:settings:adapters"))
    implementation(project(":modules:settings:core"))
    implementation(project(":modules:settings:domain"))
    implementation(libs.androidx.activity.compose)
    implementation(libs.compose.animation)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.material3.adaptiveNavigationSuite)
    implementation(libs.compose.navigation)
    implementation(libs.compose.runtime)
    implementation(libs.compose.ui)
    implementation(libs.kotlinx.coroutines.core)

    // Robolectric reads the app's merged manifest, so the activity the Compose tests launch must be in the debug build.
    debugRuntimeOnly(libs.compose.ui.test.manifest)

    testImplementation(project(":modules:instruments:domain"))
    testImplementation(libs.androidx.test.core)
    testImplementation(project(":modules:notation:domain"))
    testImplementation(libs.compose.ui.test.junit4)
    testImplementation(libs.junit)
    testImplementation(libs.konsist)
    testImplementation(libs.kotlin.test)
    testImplementation(libs.kotlin.test.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.roborazzi)
}
