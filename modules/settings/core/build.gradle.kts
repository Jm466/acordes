// SPDX-License-Identifier: GPL-3.0-or-later

plugins {
    id("acordes.pure")
}

kotlin {
    sourceSets.commonMain.dependencies {
        api(project(":modules:settings:domain"))
    }
    sourceSets.commonTest.dependencies {
        implementation(project(":modules:instruments:domain"))
        implementation(project(":modules:notation:domain"))
    }
}
