// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.domain

/** The hand that presses the strings decides whether diagrams are mirrored (decision 0010). */
public enum class Handedness {
    RIGHT_HANDED,

    /** Diagrams and the hand drawing are mirrored. */
    LEFT_HANDED,
}
