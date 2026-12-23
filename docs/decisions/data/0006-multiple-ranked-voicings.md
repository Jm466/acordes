# 0006. Each chord shows all its playable voicings, ranked

| Field | Value |
|---|---|
| Status | Superseded |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | [0056](0056-generated-and-usual-voicings.md) |
| Extends | [0005](0005-compute-voicings.md) |
| Extended by | [0024](0024-fret-range-and-span.md) |

## Context

A chord can be played in many ways on a fretted instrument. On guitar, C major can be played open (x32010), as an A-shape barre on the 3rd fret (x35553), as an E-shape barre on the 8th fret (8 10 10 9 8 8), as partial shapes on the top strings, or with another chord tone in the bass (C/E, C/G). The generator in [0005](0005-compute-voicings.md) finds dozens of playable voicings per chord on guitar and fewer on four-course instruments. Showing only one would hide useful options; showing all of them unordered would be overwhelming.

## Decision

- For each chord, the app shows **all playable voicings**, one diagram at a time, browsable (e.g. by swiping), with an indicator such as "1 / 14" and the starting fret.
- Voicings are **ranked** by a score that favours: root in the bass, open strings, fewer fingers, smaller fret span, lower position on the neck and complete chords. The first voicing should be the shape a musician would expect; a small table of canonical shapes for common chords can override the score.
- When the instrument has fewer courses than the chord has notes (e.g. 9th chords on ukulele), voicings may **omit the fifth** first and then the root. Such voicings are marked as incomplete.
- Equivalent voicings are deduplicated. Voicings above the 12th fret are omitted when they repeat a lower shape an octave up.
- Optional filters: only open voicings, no barre, region of the neck.

## Alternatives considered

- **Only one voicing per chord**: simpler, but hides alternatives that players rely on (different neck regions, easier fingerings).
- **Unranked list**: complete but hard to use.

## Consequences

- The ranking function needs tuning against real players' expectations, instrument by instrument.
- The diagram must show the starting fret clearly, since many voicings are not in the first position.
- Chords with an explicit bass note (slash chords) are not a chord type of their own for now (see [0008](0008-initial-chord-types.md)); inversions only appear as voicings of a normal chord.
