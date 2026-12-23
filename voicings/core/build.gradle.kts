// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.pure")
}

kotlin {
    sourceSets.commonMain.dependencies {
        api(project(":voicings:domain"))
    }
    sourceSets.commonTest.dependencies {
        implementation(project(":chords:domain"))
        implementation(project(":instruments:domain"))
        implementation(project(":music:domain"))
    }
}
