// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.core

import org.acordes.voicings.domain.Voicing
import org.acordes.voicings.domain.VoicingFilter
import org.acordes.voicings.domain.VoicingQuery
import org.acordes.voicings.domain.accepts
import org.acordes.voicings.domain.findVoicings

/**
 * Computes voicings on demand and keeps the last [capacity] results in memory.
 *
 * It is not thread-safe: call it from one thread or coroutine at a time.
 */
public class CachedFindVoicings(
    private val capacity: Int = DEFAULT_CAPACITY,
    private val find: (VoicingQuery) -> List<Voicing> = ::findVoicings,
) : FindVoicings {
    private val cache = LinkedHashMap<VoicingQuery, List<Voicing>>()

    init {
        require(capacity >= 1) { "The cache needs room for at least 1 result, but its capacity was $capacity" }
    }

    override fun invoke(
        query: VoicingQuery,
        filter: VoicingFilter,
    ): List<Voicing> = allVoicings(query).filter(filter::accepts)

    private fun allVoicings(query: VoicingQuery): List<Voicing> {
        // Removing and adding the result again keeps the least recently used one at the front.
        val voicings = cache.remove(query) ?: find(query)
        cache[query] = voicings
        if (cache.size > capacity) {
            val oldest = cache.keys.first()
            cache.remove(oldest)
        }
        return voicings
    }

    private companion object {
        const val DEFAULT_CAPACITY = 32
    }
}
