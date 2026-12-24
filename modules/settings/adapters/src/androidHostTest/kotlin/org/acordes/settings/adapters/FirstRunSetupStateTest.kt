// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.runtime.saveable.SaverScope
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.domain.DiagramOrientation
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FirstRunSetupStateTest {
    private val defaults = Settings.defaultsFor("es")

    @Test
    fun `starts on the first step with the defaults chosen`() {
        val state = FirstRunSetupState(defaults)

        assertEquals(SetupStep.INSTRUMENT, state.step)
        assertEquals(1, state.stepNumber)
        assertTrue(state.isFirstStep)
        assertFalse(state.isLastStep)
        assertEquals(defaults, state.settings)
    }

    @Test
    fun `goes forward to the last step and back to the first one`() {
        val state = FirstRunSetupState(defaults)

        state.next()
        state.next()
        val lastStep = state.step
        state.previous()
        state.previous()

        assertEquals(SetupStep.HANDEDNESS, lastStep)
        assertEquals(SetupStep.INSTRUMENT, state.step)
    }

    @Test
    fun `has no step before the first one or after the last one`() {
        val state = FirstRunSetupState(defaults, SetupStep.HANDEDNESS)

        assertTrue(state.isLastStep)
        assertFailsWith<IllegalStateException> { state.next() }
        assertFailsWith<IllegalStateException> { FirstRunSetupState(defaults).previous() }
    }

    @Test
    fun `keeps the step and the answers when the activity is recreated`() {
        val initial = defaults.copy(diagramOrientation = DiagramOrientation.VERTICAL)
        val state = FirstRunSetupState(initial)
        state.choose(Instrument.LAUD)
        state.choose(NamingSystem.GERMAN)
        state.choose(Handedness.LEFT_HANDED)
        state.next()
        val saver = FirstRunSetupState.saver(initial)

        val saved = with(saver) { SaverScope { true }.save(state) }
        val restored = saver.restore(checkNotNull(saved))

        assertEquals(SetupStep.NAMING_SYSTEM, restored?.step)
        assertEquals(state.settings, restored?.settings)
    }
}
