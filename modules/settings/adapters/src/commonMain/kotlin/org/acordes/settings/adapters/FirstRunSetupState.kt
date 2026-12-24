// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.setValue
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings

/** The step the first-launch setup is on and the answers chosen so far, starting from [initialSettings]. */
@Stable
internal class FirstRunSetupState(
    initialSettings: Settings,
    initialStep: SetupStep = SetupStep.INSTRUMENT,
) {
    var settings by mutableStateOf(initialSettings)
        private set

    var step by mutableStateOf(initialStep)
        private set

    /** The number of the current step, counted from 1. */
    val stepNumber: Int
        get() = step.ordinal + 1

    val isFirstStep: Boolean
        get() = step == SetupStep.entries.first()

    val isLastStep: Boolean
        get() = step == SetupStep.entries.last()

    fun choose(instrument: Instrument) {
        settings = settings.copy(instrument = instrument)
    }

    fun choose(namingSystem: NamingSystem) {
        settings = settings.copy(namingSystem = namingSystem)
    }

    fun choose(handedness: Handedness) {
        settings = settings.copy(handedness = handedness)
    }

    fun next() {
        check(!isLastStep) { "The last step has no next step" }
        step = SetupStep.entries[step.ordinal + 1]
    }

    fun previous() {
        check(!isFirstStep) { "The first step has no previous step" }
        step = SetupStep.entries[step.ordinal - 1]
    }

    companion object {
        val STEP_COUNT: Int = SetupStep.entries.size

        /**
         * Keeps the step and the answers when the activity is recreated, for example when the screen rotates. The
         * values the setup does not ask for are taken again from [initialSettings].
         */
        fun saver(initialSettings: Settings): Saver<FirstRunSetupState, Any> =
            listSaver(
                save = { state ->
                    listOf(
                        state.step.ordinal,
                        state.settings.instrument.ordinal,
                        state.settings.namingSystem.ordinal,
                        state.settings.handedness.ordinal,
                    )
                },
                restore = { (step, instrument, namingSystem, handedness) ->
                    val settings =
                        initialSettings.copy(
                            instrument = Instrument.entries[instrument],
                            namingSystem = NamingSystem.entries[namingSystem],
                            handedness = Handedness.entries[handedness],
                        )
                    FirstRunSetupState(settings, SetupStep.entries[step])
                },
            )
    }
}
