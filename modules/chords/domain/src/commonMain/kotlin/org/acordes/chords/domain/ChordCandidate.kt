// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.domain

/**
 * A chord that some sounding notes may form.
 *
 * @property chord the chord.
 * @property isComplete whether every note of the chord sounds. Only the fifth can be missing (decision 0060).
 */
public data class ChordCandidate(
    public val chord: Chord,
    public val isComplete: Boolean,
)
