// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.buildlogic

import org.jetbrains.kotlin.gradle.dsl.KotlinCommonCompilerOptions

/** The strict compiler settings of decision 0033, shared by every module. */
internal fun KotlinCommonCompilerOptions.strict() {
    allWarningsAsErrors.set(true)
    extraWarnings.set(true)
    progressiveMode.set(true)
    freeCompilerArgs.add("-Xreturn-value-checker=full")
}
