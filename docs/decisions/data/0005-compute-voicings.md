# 0005. Chord voicings are computed from tuning and chord formula, not stored

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0056](0056-generated-and-usual-voicings.md) |

## Context

The specification requires the phone to render the fingering chart for every possible combination of instrument, root and chord type. Storing hand-made diagrams for all of them does not scale across instruments and tunings, and makes the app bigger.

## Decision

- Each instrument is defined by data: its courses (single or double strings), the pitch of each course and the number of frets.
- Each chord type is defined by its formula, as a set of intervals from the root (major = 1-3-5, m7 = 1-♭3-5-♭7…).
- A generator searches the fretboard for every fretting whose sounding notes match the chord, and keeps only the playable ones: at most four fingers plus a barre, and a maximum fret span (4–5 frets, to be tuned).
- The bass note is determined by the real pitch of each sounding course, not by its course number. This matters for re-entrant tunings such as the ukulele's.
- Double courses (laúd, bandurria) count as a single course for fingering.
- Notes are modelled with letter and accidental, not just as a pitch class 0–11, so chords are spelled correctly (C# vs D♭).
- Results are computed on demand and cached in memory.

## Alternatives considered

- **Stored chord database**: fixed coverage, larger download, and every new instrument or tuning needs new data.
- **Precomputing everything at build time**: possible, but computing on demand takes milliseconds and keeps the APK small.

## Consequences

- Adding an instrument means adding its tuning; adding a chord type means adding its formula.
- The ranking must produce the shapes musicians expect first; a small table of canonical shapes for common chords may be needed (see [0006](0006-multiple-ranked-voicings.md)).
- The voicing engine is the core of the app and needs thorough unit tests.
