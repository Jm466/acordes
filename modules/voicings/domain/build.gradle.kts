// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.pure")
}

kotlin {
    sourceSets.commonMain.dependencies {
        api(project(":modules:chords:domain"))
        api(project(":modules:instruments:domain"))
        implementation(project(":modules:music:domain"))
    }
}
