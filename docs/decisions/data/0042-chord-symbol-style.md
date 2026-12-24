# 0042. Chord symbol style is a setting, with common symbols by default

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | [0008](0008-initial-chord-types.md) |
| Extended by | [0062](0062-note-naming-and-chord-names.md) |

## Context

Several chord qualities of [0008](0008-initial-chord-types.md) are written differently depending on tradition, songbook or musical style (pop, jazz, classical).

## Decision

- The app settings let the user choose the symbol for each quality that has variants:

  | Quality | Default | Alternatives |
  |---|---|---|
  | Major seventh | maj7 | Δ, 7M |
  | Minor | m | min, − |
  | Diminished | dim | º |
  | Augmented | aug | + |
  | Half-diminished | m7♭5 | ø |

- The defaults are the most widely used symbols in songbooks and chord sites. Other qualities (7, 6, 9, add9, sus2, sus4) have a single symbol.
- The chosen style applies wherever a chord name is shown, combined with the naming system of [0009](0009-note-naming-systems.md) (e.g. "Do maj7", "CΔ7").

## Consequences

- Chord names are composed from separate parts (root, quality symbol) rather than stored as fixed strings.
- The spoken descriptions of [0027](0027-accessibility.md) use the quality's full name ("major seventh"), not the symbol.
