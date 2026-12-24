// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.domain

/** How chord diagrams are drawn (decision 0067). */
public enum class DiagramOrientation {
    /** Vertical when the screen is in portrait, horizontal when it is in landscape. */
    FOLLOW_SCREEN,

    /** Strings vertical, frets horizontal and the nut at the top. */
    VERTICAL,

    /** The vertical diagram rotated 90°. */
    HORIZONTAL,
}
