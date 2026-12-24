// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.core

import org.acordes.voicings.domain.FavoriteVoicing

/** Keeps the favorite voicings in memory. */
internal class FakeFavoriteVoicingsStore : FavoriteVoicingsStore {
    private val voicings = LinkedHashSet<FavoriteVoicing>()

    override suspend fun favorites(): List<FavoriteVoicing> = voicings.toList()

    override suspend fun add(voicing: FavoriteVoicing) {
        voicings += voicing
    }

    override suspend fun remove(voicing: FavoriteVoicing) {
        voicings -= voicing
    }
}
