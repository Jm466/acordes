// SPDX-License-Identifier: GPL-3.0-or-later

import org.acordes.buildlogic.AppVersion
import org.acordes.buildlogic.catalogVersion
import org.acordes.buildlogic.strict
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// The Android application: the composition root of decision 0004.
plugins {
    id("com.android.application")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    id("io.github.takahirom.roborazzi")
    id("app.cash.licensee")
    id("acordes.quality")
}

private val appVersion = AppVersion(providers.gradleProperty("acordes.version").get())
private val javaVersion = JavaVersion.toVersion(catalogVersion("jvmTarget"))

android {
    namespace = "org.acordes.app"
    compileSdk {
        version =
            release(catalogVersion("compileSdk").toInt()) {
                minorApiLevel = catalogVersion("compileSdkMinor").toInt()
            }
    }

    defaultConfig {
        applicationId = "org.acordes.app"
        minSdk = catalogVersion("minSdk").toInt()
        targetSdk = catalogVersion("targetSdk").toInt()
        versionCode = appVersion.code
        versionName = appVersion.name
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
        }
    }

    compileOptions {
        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }

    // This block is encrypted with a Google key, which F-Droid rejects (decision 0015).
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    testOptions.unitTests.isIncludeAndroidResources = true

    lint {
        abortOnError = true
        checkAllWarnings = true
        checkDependencies = true
        warningsAsErrors = true
        lintConfig = rootProject.file("config/android/lint.xml")
    }
}

kotlin {
    explicitApi()
    compilerOptions {
        strict()
        jvmTarget = JvmTarget.fromTarget(catalogVersion("jvmTarget"))
    }
}

// Konsist reads the sources of every module, so a change in any of them must run the architecture tests again.
private val allSources =
    rootProject.fileTree(rootProject.projectDir) {
        include("**/src/**/*.kt")
        exclude("**/build/**")
    }
tasks.withType<Test>().configureEach {
    inputs.files(allSources).withPathSensitivity(PathSensitivity.RELATIVE).withPropertyName("allSources")
}

roborazzi {
    outputDir = layout.projectDirectory.dir("src/test/screenshots")
}

// GPLv3-compatible licenses only (decision 0016).
licensee {
    allow("Apache-2.0")
    allow("MIT")
    allow("BSD-3-Clause")
}

kover {
    reports {
        verify {
            rule {
                minBound(90)
            }
        }
    }
}
