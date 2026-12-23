# 0024. Voicings are searched up to fret 12, with a per-instrument maximum span the user can change

| Field | Value |
|---|---|
| Status | Superseded |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | [0056](0056-generated-and-usual-voicings.md) |
| Extends | [0006](0006-multiple-ranked-voicings.md) |
| Extended by | — |

## Context

[0006](0006-multiple-ranked-voicings.md) left open the maximum fret span. Each fret raises the pitch a semitone, so from fret 12 on the same shapes repeat an octave higher. The span is how many consecutive frets the hand covers without moving; one finger per fret gives 4. Instruments with shorter scales (closer frets) allow a wider span. Players with small or large hands, or beginners, may want a different limit.

## Decision

- The generator searches **frets 0 to 12**.
- Default maximum span per instrument:

  | Instrument | Default span |
  |---|---|
  | Guitar | 4 frets |
  | Laúd | 4 frets |
  | Bandurria | 5 frets |
  | Ukulele | 5 frets |

- The app settings let the user change the maximum span **per instrument**. The setting includes a short explanation of what the span is, and its first option is **"Instrument default"**, which uses the value above.
- The value is stored per instrument in DataStore.

## Consequences

- Changing the span changes which voicings appear and their count, so the cache of computed voicings is keyed by span too.
- The explanation text needs translation and ideally a small illustration.
