# 0026. The model supports capo and alternative tunings; the UI offers only the capo

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | [0007](0007-supported-instruments.md) |
| Extended by | — |

## Context

A capo is a clamp placed across the neck at a fret: every string then sounds that many semitones higher, and the capo's fret acts as the open position. Players use it to play easy shapes (e.g. a G shape) that sound as another chord (A). Alternative tunings change the pitch of some strings (e.g. drop D lowers the guitar's 6th string from E to D; the baritone ukulele is tuned D G B E). Supporting both in the model from the start is cheap; adding them later would change the core types.

## Decision

- The domain model supports a **capo** (a transposition of N semitones with the capo's fret as the new nut) and **alternative tunings** (any pitch per course) from the start.
- The UI offers the **capo**: the user picks the capo fret and the chord that should sound; the app shows the voicings relative to the capo and indicates the shape being played (e.g. "sounds A, shape G").
- The UI does **not** offer alternative tunings for now: each instrument uses its standard tuning from [0007](0007-supported-instruments.md).

## Consequences

- `Tuning` and the voicing generator work with arbitrary pitches per course and an optional capo, and are tested with alternative tunings even though users cannot select them yet.
- Offering alternative tunings later only needs UI and settings work.
