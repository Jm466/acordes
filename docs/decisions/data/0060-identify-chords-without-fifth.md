# 0060. Chord identification accepts chords of four or more notes without their perfect fifth

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | [0011](0011-reverse-chord-lookup.md) |
| Extended by | — |

## Context

[0011](0011-reverse-chord-lookup.md) lets the user mark a fretting and see which chords it forms, but does not say whether a chord must sound every note of its formula. Players often leave out the perfect fifth: it is the same in most chord types, so it does not tell them apart, and the root already suggests it. Some of the most usual shapes do this. On guitar, C7 is played as x32310 (C E B♭, without G), and [0056](0056-generated-and-usual-voicings.md) already lists it as a usual shape. If identification required every note, it could not name that shape.

The third, by contrast, decides whether a chord is major or minor. An altered fifth, as in the diminished, augmented and half-diminished chords, is what gives those chords their character.

## Decision

- A fretting is identified as a chord when its notes are exactly the chord's notes, or the chord's notes without its **perfect fifth**. Only the perfect fifth can be missing, and only in chords of **four or more notes**. A triad is never identified without its fifth, and an altered fifth is never left out.
- No note outside the chord may sound.
- A candidate without its fifth is marked as incomplete. In the app, the "without fifth" mark links to the learning section that explains it ([0065](0065-learning-section.md)).
- Candidates are ordered as follows:
  1. those whose root is the lowest sound;
  2. complete before incomplete;
  3. the simpler chord type first, in the order of [0008](0008-initial-chord-types.md).
- Roots are spelled with the root spelling of the selector ([0062](0062-note-naming-and-chord-names.md)): the common spelling by default, the other one with the ♯/♭ toggle.

## Alternatives considered

- **Only exact matches**: simpler, but usual shapes such as x32310 would have no name.
- **Any note may be missing**: finds more chords, but becomes ambiguous. Without the third, C major and C minor cannot be told apart.

## Consequences

- The rule lives in `identifyChords` in `chords:domain`; the use case `IdentifyChord` in `chords:core` turns frets into pitches with the tuning and the capo.
- The identification screen needs a mark for incomplete candidates and a link to the learning section.
