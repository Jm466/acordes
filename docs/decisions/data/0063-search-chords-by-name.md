# 0063. Chords can be searched by typing their name in any naming system

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0064](0064-search-suggestion-above-keyboard.md) |

## Context

Choosing a root and a chord type in selectors is slow when the user already knows the chord's name, for example when reading a songbook. Chord names are written in many ways, depending on the naming system, the songbook and the keyboard:

- "Do m7" and "Dom7";
- "Cm7" and "C-7";
- "Bb" and "B♭".

Solfège names are shown with a space ([0062](0062-note-naming-and-chord-names.md)), but many people type them without one.

## Decision

- The user can type a chord's name to open it.
- The search accepts:
  - the **three naming systems**, whatever the one chosen in the settings;
  - names **with or without spaces**;
  - **♯ or #** and **♭ or b**;
  - **any case**;
  - **every symbol** of [0042](0042-chord-symbol-style.md), plus the usual variants: "-" for the minor, "Δ" alone for the major seventh, "º" for the diminished, and "m7b5" or "ø7" for the half-diminished.
- When a name means different chords in different systems, the chosen system wins. Otherwise a system other than German wins. "B" is B♭ only when the chosen system is German.
- Because case is ignored, "M" means minor: "CM7" is C minor seventh, not C major seventh.

## Alternatives considered

- **Only the chosen system and style**: simpler, but rejects names copied from songbooks in another notation.

## Consequences

- The search lives in `notation:domain` (`searchChord`), next to the code that writes names. Every name the app writes is found again by the search, which the tests check.
- The learning section explains every option the search accepts ([0065](0065-learning-section.md)).
