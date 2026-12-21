# 0008. Initial chord types are the common ones

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0042](0042-chord-symbol-style.md) |

## Context

The number of possible chord types is open-ended. The first release should cover what most players look up, and leave room for more.

## Decision

The first release supports these chord types, each defined by its intervals from the root:

| Chord type | Symbol | Intervals |
|---|---|---|
| Major | C | 1 3 5 |
| Minor | Cm | 1 ♭3 5 |
| Dominant seventh | C7 | 1 3 5 ♭7 |
| Major seventh | Cmaj7 | 1 3 5 7 |
| Minor seventh | Cm7 | 1 ♭3 5 ♭7 |
| Diminished | Cdim | 1 ♭3 ♭5 |
| Augmented | Caug | 1 3 #5 |
| Suspended second | Csus2 | 1 2 5 |
| Suspended fourth | Csus4 | 1 4 5 |
| Sixth | C6 | 1 3 5 6 |
| Ninth | C9 | 1 3 5 ♭7 9 |
| Added ninth | Cadd9 | 1 3 5 9 |
| Half-diminished | Cm7♭5 | 1 ♭3 ♭5 ♭7 |

Chords with an explicit bass note (slash chords such as C/G) are not supported as a separate type for now.

## Consequences

- Chord types are data in `chords:domain`; adding one means adding its formula and symbol.
- Reverse lookup ([0011](0011-reverse-chord-lookup.md)) can only identify chords of these types.
