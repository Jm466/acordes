---
name: voicings
description: Change how chord voicings are generated, fingered, ranked or filtered, and add usual shapes to an instrument's table. Use this skill before touching the voicing generator, the finger assignment, the score or the usual shapes — even if the user only says "falta esta posición", "este acorde se toca así" or "sale primero una forma rara".
---

# Voicings

The full rationale is in [0005](../../../docs/decisions/data/0005-compute-voicings.md) and [0056](../../../docs/decisions/data/0056-generated-and-usual-voicings.md).

## Rules

- Voicings are computed, never stored. The generator searches frets 0 to 12, within the maximum span of the query, with at most four fingers, a barre counting as one.
- The bass is the lowest sound, not the first course: the ukulele's tuning is re-entrant.
- The generator omits a note only when the instrument has fewer courses than the chord has notes: the fifth first, then the root.
- The user's favorite voicings come first, before the usual shape, but only those of the same chord, instrument, capo and tuning that the search still finds; `CachedFindVoicings` puts them first, not the generator ([0061](../../../docs/decisions/data/0061-favorites-scope.md)).
- The usual shape of a chord comes next, and the score orders the rest. A usual shape is the only voicing that can omit the fifth on an instrument with enough courses.
- Every voicing that omits a note has `isComplete = false`.
- A usual shape needs a source: the user, or a shape any player of the instrument would recognise. Laúd and bandurria have no table yet; ask the user for their shapes instead of guessing them.
- Anything that changes the result of a search is a property of `VoicingQuery`, which is also the cache key. What only hides results goes in `VoicingFilter`.

## Add a usual shape

1. Add it to its instrument's table in `UsualShapes.kt`: chord type, root, and one character per course, from the first course of the tuning to the last (`x` is muted).
2. Add it to the expected shapes in `UsualShapesTest`.
3. If the test fails because the shape is missing, check the span and the fingering before changing the generator.

## Change the score

1. Change the penalties in `VoicingRanking.kt`. They only affect what comes after the usual shape.
2. Compare the first voicings of several chords on the four instruments before and after, and show the user the differences.

Report the shapes added and the chords whose first voicing changed.
