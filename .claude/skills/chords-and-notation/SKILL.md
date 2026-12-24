---
name: chords-and-notation
description: Change how chords are spelled, identified from a fretting, named in the three naming systems, written with their symbols, or searched by typed name, and how favorite chords are stored. Use this skill before touching `chords` or `notation` — chord types, root spelling, `identifyChords`, `IdentifyChord`, note and chord names, `ChordSymbolStyle`, `searchChord`, `FavoriteChordsStore` — even if the user only says "este acorde sale mal escrito", "no reconoce esta posición" or "no encuentra Dom7".
---

# Chords and notation

The full rationale is in [0008](../../../docs/decisions/data/0008-initial-chord-types.md), [0011](../../../docs/decisions/data/0011-reverse-chord-lookup.md), [0042](../../../docs/decisions/data/0042-chord-symbol-style.md), [0060](../../../docs/decisions/data/0060-identify-chords-without-fifth.md), [0061](../../../docs/decisions/data/0061-favorites-scope.md), [0062](../../../docs/decisions/data/0062-note-naming-and-chord-names.md) and [0063](../../../docs/decisions/data/0063-search-chords-by-name.md).

## Rules

- Notes are stored as letter and accidental. A name is only produced when shown, with `nameIn` in `notation:domain`; never store or compare names.
- Roots are spelled with `RootSpelling` (`chords:domain`): the common spelling by default, the alternative one with the ♯/♭ toggle.
- Identification accepts exact matches, or a chord of four or more notes without its perfect fifth, marked `isComplete = false`. It never accepts a missing third, a missing altered fifth or an extra note. Order: root in the bass, then complete, then the order of `ChordType`.
- The bass is the lowest sound, not the first course.
- In solfège a space separates root and symbol ("Do m7"); in English and German they are joined. Double accidentals are written ♯♯ and ♭♭.
- The minor symbol also applies to the minor seventh; the half-diminished has its own.
- `searchChord` must find every name that `nameIn` writes, in every system and style; `ChordSearchTest` checks it. When a name is ambiguous across systems, the chosen system wins, then any but German.
- A new chord type needs its formula in `ChordType`, its symbol in `symbolOf`, and its symbols in the search.
- Favorite chords are shared by every instrument. The favorites ports use `suspend` functions only; tests call them through a small `runSuspending` helper of the standard library, since there is no coroutines library.

Report the chord types, symbols or names changed and the tests added.
