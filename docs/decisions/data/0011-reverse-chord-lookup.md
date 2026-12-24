# 0011. The app identifies a chord from a fretting (reverse lookup)

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0060](0060-identify-chords-without-fifth.md) |

## Context

Besides looking up how to play a chord, players often have a shape under their fingers and want to know its name.

## Decision

- The user marks positions on an interactive diagram of the selected instrument, and the app names the chord or chords those notes form.
- When several names fit (e.g. C6 and Am7 share notes), all candidates are shown, the most likely first, with the bass note taken into account.
- Only the chord types in force (see [0008](0008-initial-chord-types.md)) can be identified.

## Consequences

- It reuses the music theory of `chords:domain` and the instrument definitions; the use case `IdentifyChord` lives in `chords:core`.
- Needs an interactive diagram adapter in addition to the display-only one.
