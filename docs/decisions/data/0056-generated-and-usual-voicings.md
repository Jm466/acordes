# 0056. Each chord shows all its playable voicings up to fret 12, ranked, with the usual shapes first

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Domain |
| Supersedes | [0006](0006-multiple-ranked-voicings.md), [0024](0024-fret-range-and-span.md) |
| Superseded by | — |
| Extends | [0005](0005-compute-voicings.md) |
| Extended by | — |

## Context

A chord can be played in many ways on a fretted instrument. On guitar, C major can be played open (x32010), as an A-shape barre on the 3rd fret (x35553), as an E-shape barre on the 8th fret (8 10 10 9 8 8), as partial shapes on the top strings, or with another chord tone in the bass. Showing only one would hide useful options; showing all of them unordered would be overwhelming.

How far the hand reaches depends on the instrument and the player: closer frets allow a wider span, and players with small or large hands, or beginners, may want a different limit. From fret 12 on, the same shapes repeat an octave higher.

[0006](0006-multiple-ranked-voicings.md) set how voicings are chosen and ranked, and [0024](0024-fret-range-and-span.md) extended it with the fret range and the span. Building the generator showed a gap: a voicing could omit a note only when the instrument had fewer courses than the chord has notes, which excludes some of the guitar's most usual shapes. C7 as x32310 and C6 as x32210 sound every note of the chord except the fifth. This decision restates everything in force on the topic and settles that case.

## Decision

**What is shown**

- For each chord, the app shows **all playable voicings**, one diagram at a time, browsable (e.g. by swiping), with an indicator such as "1 / 14" and the starting fret.
- Optional filters: only open voicings, no barre, region of the neck.

**What the generator finds**

- It searches **frets 0 to 12**. With a capo, frets count from the capo, and the search still ends at the neck's fret 12.
- The span is how many consecutive frets the hand covers without moving. Open courses do not count. Default maximum per instrument:

  | Instrument | Default span |
  |---|---|
  | Guitar | 4 frets |
  | Laúd | 4 frets |
  | Bandurria | 5 frets |
  | Ukulele | 5 frets |

- The app settings let the user change the maximum span **per instrument**. The setting includes a short explanation of what the span is, and its first option is **"Instrument default"**. The value is stored per instrument in DataStore.
- When the instrument has fewer courses than the chord has notes (e.g. 9th chords on ukulele), voicings may **omit the fifth** first and then the root. In any other case the generator omits no note.
- Equivalent voicings are deduplicated, and a shape on fret 12 that repeats an open one is left out.

**How they are ordered**

- Each instrument can have a hand-written **table of usual shapes**. The usual shape of a chord comes first.
- The rest are ranked by a score that favours: root in the bass, open strings, fewer fingers, smaller fret span, lower position on the neck and complete chords.
- A usual shape can omit the fifth even if the generator would not. It is then added to the generated voicings. The first ones are x32310 for C7 and x32210 for C6, on guitar.
- A usual shape is shown only if it respects the maximum span and the highest fret in force.
- Every voicing that omits a note is **marked as incomplete**.

## Rationale

- The fifth contributes least to the character of a chord of four or more notes, so players often leave it out. Writing those shapes by hand brings in the ones they know without filling the lists with incomplete voicings that nobody asked for.

## Alternatives considered

- **Only one voicing per chord**: simpler, but hides alternatives that players rely on (different neck regions, easier fingerings).
- **Unranked list**: complete but hard to use.
- **The generator omits the fifth in every chord of four or more notes**: it finds the usual shapes, but also many other incomplete voicings.
- **Never show usual shapes without the fifth**: every guitar voicing would be complete, but well-known shapes could not be found in the app.

## Consequences

- The score needs tuning against real players' expectations, instrument by instrument. Laúd and bandurria have no table yet, so only the score orders their voicings.
- Each usual shape has to be added by hand to the table of its instrument.
- Changing the span changes which voicings appear and their count, so the cache of computed voicings is keyed by span too.
- The diagram must show the starting fret clearly, since many voicings are not in the first position.
- Chords with an explicit bass note (slash chords) are not a chord type of their own for now (see [0008](0008-initial-chord-types.md)); inversions only appear as voicings of a normal chord.
- The explanation of the span needs translation and ideally a small illustration.
