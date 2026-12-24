// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.runtime.Composable
import org.acordes.instruments.domain.Instrument
import org.acordes.notation.domain.NamingSystem
import org.acordes.settings.adapters.resources.Res
import org.acordes.settings.adapters.resources.handedness_left
import org.acordes.settings.adapters.resources.handedness_right
import org.acordes.settings.adapters.resources.instrument_bandurria
import org.acordes.settings.adapters.resources.instrument_guitar
import org.acordes.settings.adapters.resources.instrument_laud
import org.acordes.settings.adapters.resources.instrument_ukulele
import org.acordes.settings.adapters.resources.naming_system_english
import org.acordes.settings.adapters.resources.naming_system_german
import org.acordes.settings.adapters.resources.naming_system_solfege
import org.acordes.settings.adapters.resources.orientation_follow_screen
import org.acordes.settings.adapters.resources.orientation_horizontal
import org.acordes.settings.adapters.resources.orientation_vertical
import org.acordes.settings.domain.DiagramOrientation
import org.acordes.settings.domain.Handedness
import org.jetbrains.compose.resources.stringResource

/** The name of an instrument in the UI language. */
@Composable
internal fun Instrument.label(): String =
    stringResource(
        when (this) {
            Instrument.GUITAR -> Res.string.instrument_guitar
            Instrument.LAUD -> Res.string.instrument_laud
            Instrument.BANDURRIA -> Res.string.instrument_bandurria
            Instrument.UKULELE -> Res.string.instrument_ukulele
        },
    )

/** The name of a naming system in the UI language, with its first notes as an example. */
@Composable
internal fun NamingSystem.label(): String =
    stringResource(
        when (this) {
            NamingSystem.SOLFEGE -> Res.string.naming_system_solfege
            NamingSystem.ENGLISH -> Res.string.naming_system_english
            NamingSystem.GERMAN -> Res.string.naming_system_german
        },
    )

/** Who the diagrams are drawn for, in the UI language. */
@Composable
internal fun Handedness.label(): String =
    stringResource(
        when (this) {
            Handedness.RIGHT_HANDED -> Res.string.handedness_right
            Handedness.LEFT_HANDED -> Res.string.handedness_left
        },
    )

/** The name of a diagram orientation in the UI language. */
@Composable
internal fun DiagramOrientation.label(): String =
    stringResource(
        when (this) {
            DiagramOrientation.FOLLOW_SCREEN -> Res.string.orientation_follow_screen
            DiagramOrientation.VERTICAL -> Res.string.orientation_vertical
            DiagramOrientation.HORIZONTAL -> Res.string.orientation_horizontal
        },
    )
