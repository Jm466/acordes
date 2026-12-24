# 0025. Root selector shows 12 notes with common spellings and a sharp/flat toggle

| Field | Value |
|---|---|
| Status | Superseded |
| Date | 2026-12-21 |
| Area | UI |
| Supersedes | — |
| Superseded by | [0062](0062-note-naming-and-chord-names.md) |
| Extends | [0009](0009-note-naming-systems.md) |
| Extended by | — |

## Context

There are 12 notes but 7 letter names: the five notes between natural notes have two names each (C# = D♭). Both sound the same, but the chord is spelled differently (C# major = C# E# G#; D♭ major = D♭ F A♭). Musicians use the spelling that fits the key, and some are far more common than others (B♭ rather than A#).

## Decision

- The root selector shows **12 notes**, using the most common spelling by default: C, C#, D, E♭, E, F, F#, G, A♭, A, B♭, B (displayed in the active naming system of [0009](0009-note-naming-systems.md), e.g. Do, Do#, Re, Mi♭…).
- A **♯/♭ toggle** switches the five altered notes to their other spelling (D♭, D#, G♭, G#, A#).
- The chord's notes are spelled according to the chosen root spelling.

## Alternatives considered

- **12 notes with fixed spellings, no toggle**: simpler, but wrong for songs in keys that use the other spelling.
- **17 buttons with both spellings**: complete but crowded, especially on phones.

## Consequences

- The domain needs correct spelling rules per root spelling, including uncommon results (E#, B#, F♭) that the German system names differently.
