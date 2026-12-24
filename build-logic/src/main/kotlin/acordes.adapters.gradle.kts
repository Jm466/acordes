// SPDX-License-Identifier: GPL-3.0-or-later

import org.acordes.buildlogic.catalogVersion
import org.acordes.buildlogic.strict
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// An `adapters` module: Compose screens and driven adapters, with an Android target (decisions 0004 and 0069).
plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.kotlin.multiplatform.library")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    id("io.github.takahirom.roborazzi")
    id("acordes.quality")
}

private val capability = project.path.removePrefix(":modules:").substringBefore(':')
private val modulePackage = "org.acordes.$capability.adapters"

kotlin {
    explicitApi()
    compilerOptions { strict() }

    android {
        namespace = modulePackage
        compileSdk {
            version =
                release(catalogVersion("compileSdk").toInt()) {
                    minorApiLevel = catalogVersion("compileSdkMinor").toInt()
                }
        }
        minSdk = catalogVersion("minSdk").toInt()
        compilerOptions { jvmTarget = JvmTarget.fromTarget(catalogVersion("jvmTarget")) }
        // Without Android resources, the Compose resources are left out of the app and fail at runtime.
        androidResources { enable = true }
        withHostTest { isIncludeAndroidResources = true }
        // Linting the host tests of these modules makes the app's lint report MainActivity and AcordesApplication as
        // missing from the manifest, although they are in it.
        lint { ignoreTestSources = true }
    }
}

compose.resources {
    packageOfResClass = "$modulePackage.resources"
}

roborazzi {
    outputDir = layout.projectDirectory.dir("src/androidHostTest/screenshots")
}

kover {
    reports {
        // The accessors that the Compose resources plugin generates for every string and drawable.
        filters { excludes { packages("$modulePackage.resources") } }
        verify {
            rule {
                minBound(90)
            }
        }
    }
}
