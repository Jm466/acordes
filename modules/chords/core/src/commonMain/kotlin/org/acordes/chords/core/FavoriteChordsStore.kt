// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.core

import org.acordes.chords.domain.Chord

/** Keeps the chords that the user marked as favorites, shared by every instrument (decision 0061). */
public interface FavoriteChordsStore {
    /** Returns the favorite chords, in the order they were added. */
    public suspend fun favorites(): List<Chord>

    /** Adds [chord] to the favorites. Adding one that is already there changes nothing. */
    public suspend fun add(chord: Chord)

    /** Removes [chord] from the favorites. Removing one that is not there changes nothing. */
    public suspend fun remove(chord: Chord)
}
