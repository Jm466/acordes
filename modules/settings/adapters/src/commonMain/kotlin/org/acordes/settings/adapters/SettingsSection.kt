// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import org.acordes.settings.adapters.resources.Res
import org.acordes.settings.adapters.resources.ic_settings
import org.acordes.settings.adapters.resources.settings_title
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** The name of the settings section in the navigation bar. */
@Composable
public fun settingsSectionLabel(): String = stringResource(Res.string.settings_title)

/** The icon of the settings section in the navigation bar. */
@Composable
public fun settingsSectionIcon(): Painter = painterResource(Res.drawable.ic_settings)
