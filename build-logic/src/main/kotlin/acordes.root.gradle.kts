// SPDX-License-Identifier: GPL-3.0-or-later

import org.acordes.buildlogic.catalogVersion

// Checks that cover the whole repository: formatting and dependency hygiene.
plugins {
    base
    id("com.autonomousapps.dependency-analysis")
    id("com.diffplug.spotless")
}

val spdxHeader = "// SPDX-License-Identifier: GPL-3.0-or-later\n\n"
// Generated files, and the JDK and Android SDK that scripts/install-dev-environment.sh installs in .tools/.
val notProjectFiles = arrayOf("**/build/**", "**/.gradle/**", "**/.kotlin/**", ".tools/**")

spotless {
    kotlin {
        target("**/*.kt")
        targetExclude(*notProjectFiles)
        ktlint(catalogVersion("ktlint"))
            .customRuleSets(listOf("io.nlopez.compose.rules:ktlint:${catalogVersion("composeRulesKtlint")}"))
        licenseHeader(spdxHeader)
    }
    kotlinGradle {
        target("**/*.gradle.kts")
        targetExclude(*notProjectFiles)
        ktlint(catalogVersion("ktlint"))
        // Scripts have no package statement: the code starts at the first line that is not the header.
        licenseHeader(spdxHeader, "^(?!// SPDX).+$")
    }
    format("markdown") {
        target("**/*.md")
        // Committed decision records must not change (decision 0001).
        targetExclude(*notProjectFiles, "docs/decisions/data/**")
        trimTrailingWhitespace()
        endWithNewline()
    }
    format("yaml") {
        target("**/*.yml", "**/*.yaml")
        targetExclude(*notProjectFiles)
        trimTrailingWhitespace()
        leadingTabsToSpaces(2)
        endWithNewline()
    }
}

dependencyAnalysis {
    structure {
        // On Android, each Compose Multiplatform artifact only redirects to the Jetpack one with the classes.
        listOf("animation", "foundation", "material3", "runtime", "ui").forEach { name ->
            bundle("compose-$name") {
                primary("org.jetbrains.compose.$name:$name")
                includeGroup("org.jetbrains.compose.$name")
                includeGroup("androidx.compose.$name")
            }
        }
        // Libraries published in several artifacts that are declared through their main one.
        bundle("activity") { includeGroup("androidx.activity") }
        bundle("datastore") {
            primary("androidx.datastore:datastore-preferences")
            includeGroup("androidx.datastore")
        }
        bundle("navigation") {
            primary("org.jetbrains.androidx.navigation:navigation-compose")
            includeGroup("org.jetbrains.androidx.navigation")
            includeGroup("androidx.navigation")
        }
        bundle("robolectric") { includeGroup("org.robolectric") }
        bundle("roborazzi") { includeGroup("io.github.takahirom.roborazzi") }
    }
    issues {
        all {
            onAny {
                severity("fail")
            }
            onUsedTransitiveDependencies {
                // The Kotlin plugin adds it to kotlin-test, according to the test framework.
                exclude("org.jetbrains.kotlin:kotlin-test-junit")
            }
        }
    }
}

tasks.check {
    dependsOn(tasks.named("buildHealth"))
}

tasks.register<Exec>("installGitHooks") {
    group = "build setup"
    description = "Makes git run the hooks in config/git-hooks."
    commandLine("git", "config", "core.hooksPath", "config/git-hooks")
}
