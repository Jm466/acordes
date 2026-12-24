// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.adapters.resources.Res
import org.acordes.settings.adapters.resources.setup_change_later
import org.acordes.settings.adapters.resources.setup_finish
import org.acordes.settings.adapters.resources.setup_handedness_question
import org.acordes.settings.adapters.resources.setup_instrument_question
import org.acordes.settings.adapters.resources.setup_naming_system_question
import org.acordes.settings.adapters.resources.setup_next
import org.acordes.settings.adapters.resources.setup_previous
import org.acordes.settings.adapters.resources.setup_step
import org.acordes.settings.adapters.resources.setup_title
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import org.jetbrains.compose.resources.stringResource

private val MAX_CONTENT_WIDTH = 560.dp

/**
 * The setup shown on first launch, which asks one step at a time for the instrument, the naming system and the
 * handedness, each with an answer already chosen (decision 0066).
 *
 * @param initialSettings the answers preselected in each step.
 * @param onFinish called with the chosen settings when the last step is finished.
 * @param modifier the modifier applied to the screen.
 */
@Composable
public fun FirstRunSetup(
    initialSettings: Settings,
    onFinish: (Settings) -> Unit,
    modifier: Modifier = Modifier,
) {
    val state =
        rememberSaveable(saver = FirstRunSetupState.saver(initialSettings)) {
            FirstRunSetupState(initialSettings)
        }
    FirstRunSetup(state = state, onFinish = onFinish, modifier = modifier)
}

@Composable
internal fun FirstRunSetup(
    state: FirstRunSetupState,
    onFinish: (Settings) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(modifier = modifier.fillMaxSize()) {
        Box(contentAlignment = Alignment.TopCenter, modifier = Modifier.safeDrawingPadding()) {
            Column(modifier = Modifier.widthIn(max = MAX_CONTENT_WIDTH).padding(horizontal = 24.dp, vertical = 16.dp)) {
                // The step scrolls when it does not fit, as on a phone in landscape; the buttons stay visible below.
                SetupStepPage(state, Modifier.weight(1f))
                SetupButtons(state, onFinish)
            }
        }
    }
}

@Composable
private fun SetupStepPage(
    state: FirstRunSetupState,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.verticalScroll(rememberScrollState()),
    ) {
        SetupProgress(state.stepNumber)
        SetupQuestion(state.step)
        SetupAnswers(state)
        Text(
            text = stringResource(Res.string.setup_change_later),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun SetupProgress(stepNumber: Int) {
    val stepCount = FirstRunSetupState.STEP_COUNT
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(Res.string.setup_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = stringResource(Res.string.setup_step, stepNumber, stepCount),
            style = MaterialTheme.typography.labelLarge,
        )
        LinearProgressIndicator(
            progress = { stepNumber.toFloat() / stepCount },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun SetupQuestion(step: SetupStep) {
    val question =
        when (step) {
            SetupStep.INSTRUMENT -> Res.string.setup_instrument_question
            SetupStep.NAMING_SYSTEM -> Res.string.setup_naming_system_question
            SetupStep.HANDEDNESS -> Res.string.setup_handedness_question
        }
    Text(
        text = stringResource(question),
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier.semantics { heading() },
    )
}

@Composable
private fun SetupAnswers(state: FirstRunSetupState) {
    val settings = state.settings
    when (state.step) {
        SetupStep.INSTRUMENT -> {
            ChoiceList(
                choice = Choice(Instrument.entries, settings.instrument),
                label = { it.label() },
                onSelect = state::choose,
            )
        }

        SetupStep.NAMING_SYSTEM -> {
            ChoiceList(
                choice = Choice(NamingSystem.entries, settings.namingSystem),
                label = { it.label() },
                onSelect = state::choose,
            )
        }

        SetupStep.HANDEDNESS -> {
            ChoiceList(
                choice = Choice(Handedness.entries, settings.handedness),
                label = { it.label() },
                onSelect = state::choose,
            )
        }
    }
}

@Composable
private fun SetupButtons(
    state: FirstRunSetupState,
    onFinish: (Settings) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
        if (!state.isFirstStep) {
            TextButton(onClick = state::previous) {
                Text(stringResource(Res.string.setup_previous))
            }
        }
        Spacer(Modifier.weight(1f))
        if (state.isLastStep) {
            Button(onClick = { onFinish(state.settings) }) {
                Text(stringResource(Res.string.setup_finish))
            }
        } else {
            Button(onClick = state::next) {
                Text(stringResource(Res.string.setup_next))
            }
        }
    }
}
