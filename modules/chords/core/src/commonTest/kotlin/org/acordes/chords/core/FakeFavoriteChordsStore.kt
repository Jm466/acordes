// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.core

import org.acordes.chords.domain.Chord

/** Keeps the favorite chords in memory. */
internal class FakeFavoriteChordsStore : FavoriteChordsStore {
    private val chords = LinkedHashSet<Chord>()

    override suspend fun favorites(): List<Chord> = chords.toList()

    override suspend fun add(chord: Chord) {
        chords += chord
    }

    override suspend fun remove(chord: Chord) {
        chords -= chord
    }
}
