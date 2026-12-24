// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.core

import org.acordes.voicings.domain.FavoriteVoicing

/** Keeps the voicings that the user marked as favorites (decisions 0028 and 0061). */
public interface FavoriteVoicingsStore {
    /** Returns the favorite voicings, in the order they were added. */
    public suspend fun favorites(): List<FavoriteVoicing>

    /** Adds [voicing] to the favorites. Adding one that is already there changes nothing. */
    public suspend fun add(voicing: FavoriteVoicing)

    /** Removes [voicing] from the favorites. Removing one that is not there changes nothing. */
    public suspend fun remove(voicing: FavoriteVoicing)
}
