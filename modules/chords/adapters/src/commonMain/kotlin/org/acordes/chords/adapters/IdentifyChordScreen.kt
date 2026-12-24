// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.adapters

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import org.acordes.chords.adapters.resources.Res
import org.acordes.chords.adapters.resources.ic_search
import org.acordes.chords.adapters.resources.identify_placeholder
import org.acordes.chords.adapters.resources.identify_title
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/**
 * The identify section, where the user marks a fretting and the app names the chord (decisions 0011 and 0068). It has
 * no content yet.
 */
@Composable
public fun IdentifyChordScreen(modifier: Modifier = Modifier) {
    SectionPlaceholder(
        title = identifySectionLabel(),
        description = stringResource(Res.string.identify_placeholder),
        modifier = modifier,
    )
}

/** The name of the identify section in the navigation bar. */
@Composable
public fun identifySectionLabel(): String = stringResource(Res.string.identify_title)

/** The icon of the identify section in the navigation bar. */
@Composable
public fun identifySectionIcon(): Painter = painterResource(Res.drawable.ic_search)
