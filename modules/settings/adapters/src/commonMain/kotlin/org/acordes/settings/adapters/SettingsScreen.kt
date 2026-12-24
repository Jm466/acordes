// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.AugmentedSymbol
import org.acordes.notation.domain.ChordSymbolStyle
import org.acordes.notation.domain.DiminishedSymbol
import org.acordes.notation.domain.HalfDiminishedSymbol
import org.acordes.notation.domain.MajorSeventhSymbol
import org.acordes.notation.domain.MinorSymbol
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.adapters.resources.Res
import org.acordes.settings.adapters.resources.settings_diagram_header
import org.acordes.settings.adapters.resources.settings_general_header
import org.acordes.settings.adapters.resources.settings_handedness_title
import org.acordes.settings.adapters.resources.settings_instrument_title
import org.acordes.settings.adapters.resources.settings_naming_system_title
import org.acordes.settings.adapters.resources.settings_orientation_title
import org.acordes.settings.adapters.resources.settings_symbols_header
import org.acordes.settings.adapters.resources.settings_title
import org.acordes.settings.adapters.resources.symbol_augmented_title
import org.acordes.settings.adapters.resources.symbol_diminished_title
import org.acordes.settings.adapters.resources.symbol_half_diminished_title
import org.acordes.settings.adapters.resources.symbol_major_seventh_title
import org.acordes.settings.adapters.resources.symbol_minor_title
import org.acordes.settings.domain.DiagramOrientation
import org.acordes.settings.domain.Handedness
import org.acordes.settings.domain.Settings
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

/**
 * The settings section, where every choice of the first-launch setup and the rest of the settings can be changed.
 *
 * @param settings the current settings.
 * @param onSettingsChange called with the new settings each time one of them changes.
 * @param modifier the modifier applied to the screen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
public fun SettingsScreen(
    settings: Settings,
    onSettingsChange: (Settings) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(Res.string.settings_title)) }) },
        modifier = modifier,
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            generalSettings(settings, onSettingsChange)
            diagramSettings(settings, onSettingsChange)
            symbolSettings(settings.chordSymbolStyle) { style ->
                onSettingsChange(settings.copy(chordSymbolStyle = style))
            }
        }
    }
}

private fun LazyListScope.generalSettings(
    settings: Settings,
    onSettingsChange: (Settings) -> Unit,
) {
    header(Res.string.settings_general_header)
    item {
        ChoiceSetting(
            title = stringResource(Res.string.settings_instrument_title),
            choice = Choice(Instrument.entries, settings.instrument),
            label = { it.label() },
            onSelect = { onSettingsChange(settings.copy(instrument = it)) },
        )
    }
    item {
        ChoiceSetting(
            title = stringResource(Res.string.settings_naming_system_title),
            choice = Choice(NamingSystem.entries, settings.namingSystem),
            label = { it.label() },
            onSelect = { onSettingsChange(settings.copy(namingSystem = it)) },
        )
    }
    item {
        ChoiceSetting(
            title = stringResource(Res.string.settings_handedness_title),
            choice = Choice(Handedness.entries, settings.handedness),
            label = { it.label() },
            onSelect = { onSettingsChange(settings.copy(handedness = it)) },
        )
    }
}

private fun LazyListScope.diagramSettings(
    settings: Settings,
    onSettingsChange: (Settings) -> Unit,
) {
    header(Res.string.settings_diagram_header)
    item {
        ChoiceSetting(
            title = stringResource(Res.string.settings_orientation_title),
            choice = Choice(DiagramOrientation.entries, settings.diagramOrientation),
            label = { it.label() },
            onSelect = { onSettingsChange(settings.copy(diagramOrientation = it)) },
        )
    }
}

private fun LazyListScope.symbolSettings(
    style: ChordSymbolStyle,
    onStyleChange: (ChordSymbolStyle) -> Unit,
) {
    header(Res.string.settings_symbols_header)
    item {
        ChoiceSetting(
            title = stringResource(Res.string.symbol_major_seventh_title),
            choice = Choice(MajorSeventhSymbol.entries, style.majorSeventh),
            label = { it.symbol },
            onSelect = { onStyleChange(style.copy(majorSeventh = it)) },
        )
    }
    item {
        ChoiceSetting(
            title = stringResource(Res.string.symbol_minor_title),
            choice = Choice(MinorSymbol.entries, style.minor),
            label = { it.symbol },
            onSelect = { onStyleChange(style.copy(minor = it)) },
        )
    }
    item {
        ChoiceSetting(
            title = stringResource(Res.string.symbol_diminished_title),
            choice = Choice(DiminishedSymbol.entries, style.diminished),
            label = { it.symbol },
            onSelect = { onStyleChange(style.copy(diminished = it)) },
        )
    }
    item {
        ChoiceSetting(
            title = stringResource(Res.string.symbol_augmented_title),
            choice = Choice(AugmentedSymbol.entries, style.augmented),
            label = { it.symbol },
            onSelect = { onStyleChange(style.copy(augmented = it)) },
        )
    }
    item {
        ChoiceSetting(
            title = stringResource(Res.string.symbol_half_diminished_title),
            choice = Choice(HalfDiminishedSymbol.entries, style.halfDiminished),
            label = { it.symbol },
            onSelect = { onStyleChange(style.copy(halfDiminished = it)) },
        )
    }
}

private fun LazyListScope.header(title: StringResource) {
    item {
        Text(
            text = stringResource(title),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 8.dp).semantics { heading() },
        )
    }
}
