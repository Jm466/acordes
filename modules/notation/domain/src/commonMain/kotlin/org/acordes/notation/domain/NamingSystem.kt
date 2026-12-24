// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.notation.domain

/** How notes are named, a setting independent of the UI language (decision 0062). */
public enum class NamingSystem {
    /** Do Re Mi Fa Sol La Si. */
    SOLFEGE,

    /** C D E F G A B. */
    ENGLISH,

    /** C D E F G A H, where B is B♭ and accidentals are suffixes: Fis, Es, As. */
    GERMAN,
    ;

    public companion object {
        private val SOLFEGE_LANGUAGES = setOf("es", "pt", "fr", "it")
        private const val GERMAN_LANGUAGE = "de"

        /**
         * Returns the system used by default with the device language [languageTag], such as "es" or "pt-PT": solfège
         * for Spanish, Portuguese, French and Italian, German for German and English for any other language.
         */
        public fun defaultFor(languageTag: String): NamingSystem {
            val language = languageTag.substringBefore('-').substringBefore('_').lowercase()
            return when (language) {
                in SOLFEGE_LANGUAGES -> SOLFEGE
                GERMAN_LANGUAGE -> GERMAN
                else -> ENGLISH
            }
        }
    }
}
