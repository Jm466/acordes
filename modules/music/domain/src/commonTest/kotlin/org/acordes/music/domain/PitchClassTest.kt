// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.music.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class PitchClassTest {
    @Test
    fun `semitones beyond an octave fold into it`() {
        assertEquals(0, PitchClass.of(semitones = 12).semitones)
        assertEquals(2, PitchClass.of(semitones = 26).semitones)
    }

    @Test
    fun `negative semitones count down from C`() {
        assertEquals(11, PitchClass.of(semitones = -1).semitones)
        assertEquals(0, PitchClass.of(semitones = -12).semitones)
    }

    @Test
    fun `values outside the chromatic scale are rejected`() {
        assertFailsWith<IllegalArgumentException> { PitchClass(semitones = -1) }
        assertFailsWith<IllegalArgumentException> { PitchClass(semitones = 12) }
    }
}
