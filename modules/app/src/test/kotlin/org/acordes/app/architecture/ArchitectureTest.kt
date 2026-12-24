// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app.architecture

import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.api.declaration.KoClassDeclaration
import com.lemonappdev.konsist.api.declaration.KoFileDeclaration
import com.lemonappdev.konsist.api.verify.assertFalse
import com.lemonappdev.konsist.api.verify.assertTrue
import kotlin.test.Test
import kotlin.test.assertEquals

/** The conventions of decisions 0004, 0017 and 0051 that Gradle's module boundaries do not enforce. */
class ArchitectureTest {
    private val sources = Konsist.scopeFromProduction().files.filter { it.projectPath.startsWith(MODULES_FOLDER) }

    @Test
    fun `packages follow the capability and layer of the module`() {
        sources.assertTrue { file ->
            val modulePackage = "org.acordes." + file.moduleDirectory().replace(oldChar = '/', newChar = '.')
            file.packageName() == modulePackage || file.packageName().startsWith("$modulePackage.")
        }
    }

    @Test
    fun `packages hold at most 15 files`() {
        val filesPerPackage = sources.groupingBy { it.packageName() }.eachCount()
        val oversizedPackages = filesPerPackage.filterValues { it > MAX_FILES_PER_PACKAGE }
        assertEquals(emptyMap(), oversizedPackages)
    }

    @Test
    fun `domain and core are pure Kotlin in commonMain`() {
        val pureSources = sources.filter { it.isInLayer("domain") || it.isInLayer("core") }
        pureSources.assertTrue(testName = "commonMain") { it.sourceSetName == "commonMain" }
        pureSources.assertFalse(testName = "frameworks") { file ->
            file.imports.any { it.name.startsWith("android") || it.name.startsWith("org.jetbrains.compose") }
        }
    }

    @Test
    fun `implementations of a port are named after their technology and the port`() {
        val adapters = sources.filter { it.isInLayer("adapters") }.flatMap { it.classes() }
        adapters.assertTrue { adapter ->
            adapter.implementedPorts().all { port -> adapter.name.endsWith(port) && adapter.name != port }
        }
    }

    private fun KoFileDeclaration.moduleDirectory(): String =
        projectPath.substringBefore("/src/").removePrefix(MODULES_FOLDER)

    private fun KoFileDeclaration.isInLayer(layer: String): Boolean = moduleDirectory().endsWith("/$layer")

    private fun KoFileDeclaration.packageName(): String = packagee?.name.orEmpty()

    private fun KoClassDeclaration.implementedPorts(): List<String> {
        // A class may implement other interfaces too; only those of a `core` module are ports.
        val coreImports = containingFile.imports.map { it.name }.filter { CORE_IMPORT.matches(it) }
        val importedFromCore = coreImports.map { it.substringAfterLast('.') }
        return parentInterfaces().map { it.name }.filter { it in importedFromCore }
    }

    private companion object {
        const val MAX_FILES_PER_PACKAGE = 15
        const val MODULES_FOLDER = "/modules/"
        val CORE_IMPORT = Regex("""org\.acordes\.\w+\.core\..+""")
    }
}
