// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.adapters

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import org.acordes.chords.adapters.resources.Res
import org.acordes.chords.adapters.resources.chords_placeholder
import org.acordes.chords.adapters.resources.chords_title
import org.acordes.chords.adapters.resources.ic_music_note
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** The chords section, where the user chooses a chord and sees how to play it. It has no content yet. */
@Composable
public fun ChordsScreen(modifier: Modifier = Modifier) {
    SectionPlaceholder(
        title = chordsSectionLabel(),
        description = stringResource(Res.string.chords_placeholder),
        modifier = modifier,
    )
}

/** The name of the chords section in the navigation bar. */
@Composable
public fun chordsSectionLabel(): String = stringResource(Res.string.chords_title)

/** The icon of the chords section in the navigation bar. */
@Composable
public fun chordsSectionIcon(): Painter = painterResource(Res.drawable.ic_music_note)
