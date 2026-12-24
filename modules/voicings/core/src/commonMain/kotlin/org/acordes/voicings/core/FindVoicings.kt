// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.core

import org.acordes.voicings.domain.Voicing
import org.acordes.voicings.domain.VoicingFilter
import org.acordes.voicings.domain.VoicingQuery

/** Finds the voicings of a chord: the user's favorites first, then the most usual. */
public fun interface FindVoicings {
    /** Returns the voicings for [query] that [filter] accepts: the favorites first, then the most usual. */
    public suspend operator fun invoke(
        query: VoicingQuery,
        filter: VoicingFilter,
    ): List<Voicing>
}
