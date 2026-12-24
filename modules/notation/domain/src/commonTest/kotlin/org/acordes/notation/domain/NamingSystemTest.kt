// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import kotlin.test.Test
import kotlin.test.assertEquals

class NamingSystemTest {
    @Test
    fun `Spanish, Portuguese, French and Italian default to solfège`() {
        val languages = listOf("es", "pt-PT", "fr_FR", "IT")

        assertEquals(List(languages.size) { NamingSystem.SOLFEGE }, languages.map(NamingSystem::defaultFor))
    }

    @Test
    fun `German defaults to the German system`() {
        assertEquals(NamingSystem.GERMAN, NamingSystem.defaultFor("de-AT"))
    }

    @Test
    fun `English and any other language default to the English system`() {
        assertEquals(NamingSystem.ENGLISH, NamingSystem.defaultFor("en-GB"))
        assertEquals(NamingSystem.ENGLISH, NamingSystem.defaultFor("ja"))
    }
}
