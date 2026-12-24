// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.runtime.Immutable

/**
 * The [options] of a setting and the one [selected]. The options are enum entries, which never change, so Compose can
 * skip redrawing a choice that has not changed.
 */
@Immutable
internal data class Choice<T>(
    val options: List<T>,
    val selected: T,
)
