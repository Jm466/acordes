// SPDX-License-Identifier: GPL-3.0-or-later

pluginManagement {
    includeBuild("build-logic")
    // The plugins' own dependencies are resolved from here, not from build-logic's repositories.
    repositories {
        google {
            content {
                includeGroupByRegex("androidx\\..*")
                includeGroupByRegex("com\\.android(\\..*)?")
                includeGroupByRegex("com\\.google\\.testing\\.platform")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google {
            content {
                includeGroupByRegex("androidx\\..*")
                includeGroupByRegex("com\\.android(\\..*)?")
                includeGroupByRegex("com\\.google\\.testing\\.platform")
            }
        }
        mavenCentral()
    }
}

rootProject.name = "acordes"

include(":modules:app")
include(":modules:chords:adapters")
include(":modules:chords:core")
include(":modules:chords:domain")
include(":modules:instruments:domain")
include(":modules:learning:adapters")
include(":modules:music:domain")
include(":modules:notation:domain")
include(":modules:settings:adapters")
include(":modules:settings:core")
include(":modules:settings:domain")
include(":modules:voicings:core")
include(":modules:voicings:domain")
