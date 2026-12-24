// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

import org.acordes.chords.domain.Chord
import org.acordes.chords.domain.ChordType
import org.acordes.music.domain.Accidental
import org.acordes.music.domain.Letter
import org.acordes.music.domain.Note

/**
 * Returns the chord that [text] names, or null if it names none (decision 0063).
 *
 * It accepts the three naming systems, with or without spaces, ♯ or # and ♭ or b, in any case, and every symbol of
 * [ChordSymbolStyle]. When a name means a different chord in several systems, such as B, the meaning in [system] wins,
 * and otherwise the one outside the German system.
 */
public fun searchChord(
    text: String,
    system: NamingSystem,
): Chord? {
    val normalized = normalize(text)
    val rootsAtStart = ROOTS.filter { normalized.startsWith(it.text) }
    val matches =
        rootsAtStart.mapNotNull { root ->
            val type = QUALITIES[normalized.removePrefix(root.text)]
            type?.let { root to Chord(root.note, it) }
        }
    val best = matches.minByOrNull { (root, _) -> priority(rootSystem = root.system, chosen = system) }
    return best?.second
}

private data class RootName(
    val text: String,
    val note: Note,
    val system: NamingSystem,
)

private val SIGNS = mapOf("" to Accidental.NATURAL, "#" to Accidental.SHARP, "b" to Accidental.FLAT)

private val ROOTS: List<RootName> =
    signedRoots(NamingSystem.SOLFEGE) + signedRoots(NamingSystem.ENGLISH) + germanRoots()

private val QUALITIES: Map<String, ChordType> = qualities()

// The names of every note with at most one accidental, written with signs: Do, Do#, Dob…
private fun signedRoots(system: NamingSystem): List<RootName> =
    Letter.entries.flatMap { letter ->
        val letterName = normalize(Note(letter).nameIn(system))
        SIGNS.map { (sign, accidental) -> RootName(letterName + sign, Note(letter, accidental), system) }
    }

// The German names of every note with at most one accidental, as nameIn writes them.
private fun germanRoots(): List<RootName> =
    Letter.entries.flatMap { letter ->
        listOf(Accidental.NATURAL, Accidental.SHARP, Accidental.FLAT).map { accidental ->
            val note = Note(letter, accidental)
            RootName(normalize(note.nameIn(NamingSystem.GERMAN)), note, NamingSystem.GERMAN)
        }
    }

private fun qualities(): Map<String, ChordType> {
    val minors = MinorSymbol.entries.map { it.symbol } + "-"
    val symbols =
        listOf("" to ChordType.MAJOR) +
            minors.map { it to ChordType.MINOR } +
            listOf("7" to ChordType.DOMINANT_SEVENTH) +
            (MajorSeventhSymbol.entries.map { it.symbol } + "Δ").map { it to ChordType.MAJOR_SEVENTH } +
            minors.map { "${it}7" to ChordType.MINOR_SEVENTH } +
            // º, the masculine ordinal, is often typed for the degree sign.
            (DiminishedSymbol.entries.map { it.symbol } + "º").map { it to ChordType.DIMINISHED } +
            AugmentedSymbol.entries.map { it.symbol to ChordType.AUGMENTED } +
            listOf("sus2" to ChordType.SUSPENDED_SECOND, "sus4" to ChordType.SUSPENDED_FOURTH) +
            listOf("6" to ChordType.SIXTH, "9" to ChordType.NINTH, "add9" to ChordType.ADDED_NINTH) +
            (minors.map { "${it}7♭5" } + "ø" + "ø7").map { it to ChordType.HALF_DIMINISHED }
    return symbols.associate { (symbol, type) -> normalize(symbol) to type }
}

private fun normalize(text: String): String =
    text
        .filterNot(Char::isWhitespace)
        .lowercase()
        .replace(oldChar = '♯', newChar = '#')
        .replace(oldChar = '♭', newChar = 'b')

// The lower, the more likely: the chosen system first, then any other but the German one.
private fun priority(
    rootSystem: NamingSystem,
    chosen: NamingSystem,
): Int =
    when {
        rootSystem == chosen -> 0
        rootSystem == NamingSystem.GERMAN -> 2
        else -> 1
    }
