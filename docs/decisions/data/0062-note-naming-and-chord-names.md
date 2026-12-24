# 0062. Note naming systems, root spelling and how note and chord names are written

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | Domain |
| Supersedes | [0009](0009-note-naming-systems.md), [0025](0025-root-selector-sharp-flat.md) |
| Superseded by | — |
| Extends | [0042](0042-chord-symbol-style.md) |
| Extended by | — |

## Context

[0009](0009-note-naming-systems.md) set the three naming systems, and [0025](0025-root-selector-sharp-flat.md) extended it with the root selector and its ♯/♭ toggle. Writing the names in code raised details that neither settled:

- whether solfège separates the root from the chord symbol;
- how double sharps and flats are written;
- how the alternative symbols of [0042](0042-chord-symbol-style.md) combine with the minor seventh;
- which character the diminished symbol uses.

Since 0009 already has an extension, this decision restates both and settles those details ([0049](0049-rules-in-area-skills.md)).

## Decision

**Naming systems**

- Supported systems:
  - **Solfège**: Do Re Mi Fa Sol La Si.
  - **English**: C D E F G A B.
  - **German**: C D E F G A H, where B is B♭ and accidentals are suffixes: Fis, Cis, Es, As, Des. E♭ and A♭ drop the e of the suffix (Es, As), B♭ is B, B♯ is His, and B𝄫 is Heses.
- The naming system is a **user setting**, separate from the UI language. Its default depends on the device language: Spanish, Portuguese, French and Italian default to solfège, German to the German system, and English and any other language to the English system.
- Notes are stored with letter and accidental ([0005](0005-compute-voicings.md)); the naming system is applied only when they are shown.
- In solfège and English, double accidentals repeat the sign, **♯♯** and **♭♭**, instead of 𝄪 and 𝄫, which many Android fonts lack. In German they repeat the suffix: Cisis, Geses.

**Root selector**

- The root selector shows **12 notes**, with the most common spelling by default: C, C♯, D, E♭, E, F, F♯, G, A♭, A, B♭, B, shown in the active naming system (Do, Do♯, Re, Mi♭…).
- A **♯/♭ toggle** switches the five altered notes to their other spelling: D♭, D♯, G♭, G♯, A♯.
- The chord's notes are spelled from the chosen root spelling, including uncommon results such as E♯, B♯ or F♭.

**Chord names**

- A chord name is its root in the naming system followed by its symbol in the style of [0042](0042-chord-symbol-style.md).
- In **solfège**, a space separates root and symbol: "Do m7", "Re♭ maj7". A major chord is the root alone: "Do". In **English** and **German** they are joined: "Cm7", "Fism7", "B7" (B♭7 in German).
- The minor symbol chosen in [0042](0042-chord-symbol-style.md) is also used in the minor seventh: m7, min7, −7. The half-diminished keeps its own setting.
- The alternative symbols are written as follows:
  - major seventh: "CΔ7" and "C7M";
  - minor: "C−", with the minus sign, not a hyphen;
  - diminished: "C°", with the degree sign, not the ordinal º that [0042](0042-chord-symbol-style.md) shows;
  - augmented: "C+";
  - half-diminished: "Cø".

## Alternatives considered

- **Solfège joined like the others ("Dom7")**: common in songbooks, but "Do m7" is easier to read, and the search accepts both forms ([0063](0063-search-chords-by-name.md)).
- **𝄪 and 𝄫 for double accidentals**: correct notation, but they may show as empty boxes on Android.
- **Seventeen buttons with both spellings** in the root selector: complete but crowded.

## Consequences

- Note and chord names are composed in `notation:domain` from separate parts, never stored as fixed strings.
- The German special cases need dedicated tests.
- The root spelling lives in `chords:domain`, so that chord identification ([0060](0060-identify-chords-without-fifth.md)) spells its roots like the selector.
