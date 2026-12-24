// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.pure")
}

kotlin {
    sourceSets.commonMain.dependencies {
        api(project(":modules:instruments:domain"))
        api(project(":modules:notation:domain"))
    }
}
