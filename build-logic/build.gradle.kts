// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.plugin.agp)
    implementation(libs.plugin.compose)
    implementation(libs.plugin.composeCompiler)
    implementation(libs.plugin.dependencyAnalysis)
    implementation(libs.plugin.detekt)
    implementation(libs.plugin.kotlin)
    implementation(libs.plugin.kover)
    implementation(libs.plugin.licensee)
    implementation(libs.plugin.roborazzi)
    implementation(libs.plugin.spotless)
}
