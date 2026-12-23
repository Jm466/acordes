// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.pure")
}

kotlin {
    sourceSets.commonMain.dependencies {
        api(project(":chords:domain"))
        api(project(":instruments:domain"))
        implementation(project(":music:domain"))
    }
}
