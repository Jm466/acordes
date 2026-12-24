// SPDX-License-Identifier: GPL-3.0-or-later

import dev.detekt.gradle.Detekt
import org.acordes.buildlogic.catalogLibrary
import org.acordes.buildlogic.catalogVersion

// Static analysis and coverage, common to every module.
plugins {
    base
    id("com.autonomousapps.dependency-analysis")
    id("dev.detekt")
    id("org.jetbrains.kotlinx.kover")
}

// Modules of different capabilities share their name, so the group tells them apart in dependency resolution.
private val capabilityPath = project.path.removePrefix(":modules").substringBeforeLast(':')
group = "org.acordes" + capabilityPath.replace(':', '.')

detekt {
    allRules = true
    buildUponDefaultConfig = true
    config.setFrom(rootProject.layout.projectDirectory.file("config/detekt/detekt.yml"))
    basePath = rootProject.layout.projectDirectory
}

dependencies {
    detektPlugins(catalogLibrary("composeRules-detekt"))
}

tasks.withType<Detekt>().configureEach {
    jvmTarget = catalogVersion("jvmTarget")
    // Read outside the lambda, which the configuration cache could not store if it captured the project.
    val generatedCode = layout.buildDirectory.get().asFile
    exclude { it.file.startsWith(generatedCode) }
}

// The plain `detekt` task skips the rules that need type resolution; the task of each compilation runs them all.
tasks.check {
    dependsOn(tasks.withType<Detekt>().matching { !it.name.endsWith("SourceSet") })
}
