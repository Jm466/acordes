// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

/**
 * Restricts which voicings are shown. By default it accepts them all.
 *
 * @property isOpenRequired accept only voicings with some open course.
 * @property isBarreExcluded accept only voicings without a barre.
 * @property region the frets where the hand may press, counted from the capo, or null for the whole neck.
 */
public data class VoicingFilter(
    public val isOpenRequired: Boolean = false,
    public val isBarreExcluded: Boolean = false,
    public val region: IntRange? = null,
)

/** Whether [voicing] meets every condition of the filter. */
public fun VoicingFilter.accepts(voicing: Voicing): Boolean =
    (!isOpenRequired || voicing.hasOpenCourses) &&
        (!isBarreExcluded || voicing.fingering.barre == null) &&
        (region == null || voicing.pressedFrets.all { it in region })
