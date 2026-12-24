// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.voicings.domain

private const val AVAILABLE_FINGERS = 4

// With fewer pressed courses than this, a finger on each is easier than a barre.
private const val MIN_COURSES_FOR_BARRE = 4

/**
 * Returns the fingering of [frets], or null if four fingers cannot press them.
 *
 * The index makes the barre whenever it can. A higher finger does it only when there is no other way.
 */
internal fun assignFingers(frets: List<Int?>): Fingering? {
    val pressed = frets.indices.filter { frets.fretAt(it) > 0 }
    val barre = if (pressed.size < MIN_COURSES_FOR_BARRE) null else findBarre(frets, pressed)
    val placements = fingerPlacements(frets, pressed, barre)
    if (placements.size > AVAILABLE_FINGERS) return null

    val fingerByPlacement = numberFingers(frets, placements)
    val fingers = frets.indices.map { course -> fingerByPlacement[placementOf(course, frets, barre)] }
    return Fingering(fingers, barre)
}

// The courses where a finger is placed, in the order of the fingers. The first course of a barre stands for it.
private fun fingerPlacements(
    frets: List<Int?>,
    pressed: List<Int>,
    barre: Barre?,
): List<Int> {
    val placements = pressed.filter { placementOf(it, frets, barre) == it }
    return placements.sortedBy { frets.fretAt(it) }
}

private fun placementOf(
    course: Int,
    frets: List<Int?>,
    barre: Barre?,
): Int = if (barre != null && barre.presses(course, frets)) barre.courses.first else course

private fun numberFingers(
    frets: List<Int?>,
    placements: List<Int>,
): Map<Int, Int> {
    val fingers = mutableMapOf<Int, Int>()
    var previousFinger = 0
    placements.forEachIndexed { index, course ->
        // One finger per fret, unless a later placement would then be left without a finger.
        val fretsAboveLowest = frets.fretAt(course) - frets.fretAt(placements.first())
        val preferredFinger = maxOf(a = previousFinger + 1, b = fretsAboveLowest + 1)
        val laterPlacements = placements.lastIndex - index
        previousFinger = preferredFinger.coerceAtMost(AVAILABLE_FINGERS - laterPlacements)
        fingers[course] = previousFinger
    }
    return fingers
}

private fun findBarre(
    frets: List<Int?>,
    pressed: List<Int>,
): Barre? {
    val pressedFrets = pressed.map { frets.fretAt(it) }.toSet()
    val barres = pressedFrets.sorted().mapNotNull { widestBarre(frets, it) }
    val playableBarres = barres.filter { fingersNeeded(frets, pressed, it) <= AVAILABLE_FINGERS }
    val isBarreRequired = pressed.size > AVAILABLE_FINGERS
    return playableBarres.firstOrNull { isBarreRequired || it.fret == pressedFrets.min() }
}

private fun fingersNeeded(
    frets: List<Int?>,
    pressed: List<Int>,
    barre: Barre,
): Int = pressed.count { !barre.presses(it, frets) } + 1

// The widest barre stops no course that sounds lower. The finger comes from the side of the last course, so it lies
// over every course from there to the end of the barre.
private fun widestBarre(
    frets: List<Int?>,
    fret: Int,
): Barre? {
    val lastLower = frets.indexOfLast { it != null && it < fret }
    val pressed = frets.indices.filter { it > lastLower && frets[it] == fret }
    return if (pressed.size > 1) Barre(fret, pressed.first()..pressed.last()) else null
}

private fun Barre.presses(
    course: Int,
    frets: List<Int?>,
): Boolean = course in courses && frets.fretAt(course) == fret

// Open and muted courses count as fret 0.
private fun List<Int?>.fretAt(course: Int): Int = this[course] ?: 0
