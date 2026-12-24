# 0009. Note naming system is a setting independent of the UI language

| Field | Value |
|---|---|
| Status | Superseded |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | [0062](0062-note-naming-and-chord-names.md) |
| Extends | — |
| Extended by | [0025](0025-root-selector-sharp-flat.md) |

## Context

The specification requires the main music naming systems: solfège, English and German. The system a musician uses depends on where they learnt music, not always on the language of their phone.

## Decision

- Supported systems:
  - **Solfège**: Do Re Mi Fa Sol La Si.
  - **English**: C D E F G A B.
  - **German**: C D E F G A H, where B is B♭ and accidentals are suffixes (Fis, Es, As…).
- The naming system is a **user setting**, separate from the UI language.
- Its default depends on the device language: Spanish, Portuguese, French and Italian default to solfège, German to the German system, and English to the English system.
- Notes are stored internally with letter and accidental (see [0005](0005-compute-voicings.md)); naming is applied only when displaying them.

## Consequences

- Chord symbols must be composed per system (e.g. "Do m7", "Cm7", "Cm7"; "Si♭" / "B♭" / "B").
- The German system's special cases (H, B, Es, As) need dedicated tests.
