// SPDX-License-Identifier: GPL-3.0-or-later

import kotlinx.kover.gradle.plugin.dsl.CoverageUnit
import org.acordes.buildlogic.catalogLibrary
import org.acordes.buildlogic.catalogVersion
import org.acordes.buildlogic.strict
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// A `domain` or `core` module: pure Kotlin in commonMain, with no Android or Compose (decision 0004).
plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("acordes.quality")
}

kotlin {
    explicitApi()
    compilerOptions { strict() }

    jvm {
        compilerOptions { jvmTarget = JvmTarget.fromTarget(catalogVersion("jvmTarget")) }
    }

    sourceSets {
        commonTest.dependencies {
            implementation(catalogLibrary("kotlin-test"))
        }
    }
}

kover {
    reports {
        verify {
            rule {
                minBound(100, CoverageUnit.LINE)
                minBound(100, CoverageUnit.BRANCH)
            }
        }
    }
}
