// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.core

import kotlin.coroutines.Continuation
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.startCoroutine

/**
 * Runs [block] and returns its result, without a coroutines library. It only works when nothing in [block] really
 * suspends, which holds for the in-memory fakes.
 */
internal fun <T> runSuspending(block: suspend () -> T): T {
    var outcome: Result<T>? = null
    block.startCoroutine(Continuation(EmptyCoroutineContext) { outcome = it })
    return checkNotNull(outcome) { "The block suspended, which runSuspending cannot wait for" }.getOrThrow()
}
