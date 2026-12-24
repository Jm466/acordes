# 0061. Favorite chords are shared by every instrument; favorite voicings belong to an instrument, capo and tuning

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | [0028](0028-favorites-datastore.md) |
| Extended by | — |

## Context

[0028](0028-favorites-datastore.md) lets the user mark chords and voicings as favorites, stored in DataStore behind a port, but leaves open two questions. The first is whether a favorite belongs to an instrument. The second is how the port is called. DataStore is asynchronous, and the project has no coroutines library yet.

A chord is the same chord on any instrument. A voicing is not: the frets x32310 sound C7 on a guitar, another chord on a laúd, and another chord on the guitar with a capo.

## Decision

- **Favorite chords** are shared by every instrument: a chord marked on the guitar is also a favorite on the ukulele.
- **Favorite voicings** belong to the chord, instrument, capo and tuning they were marked with. They come first only when the same chord is opened with the same instrument, capo and tuning, and only if the generator still finds them with the span in force. Among themselves they keep the ranking order.
- Each favorites store is a port in the `core` of its capability: `FavoriteChordsStore` in `chords:core` and `FavoriteVoicingsStore` in `voicings:core`.
- The ports use **`suspend` functions only**: read the favorites, add one, remove one. There is no stream of changes. After a change, the screen reads the favorites again. No coroutines library is added for now.

## Alternatives considered

- **Favorite chords per instrument**: keeps each list short, but marking the same chord again on each instrument is tedious.
- **Ports that return a `Flow`**: the screen would see changes as they happen, but it needs kotlinx-coroutines in the `core` modules.

## Consequences

- `FindVoicings` becomes a `suspend` function that reads the favorite voicings before ordering the results.
- Tests of the `core` modules run `suspend` code with a small helper of the standard library, because there is no coroutines test library.
- If the screens later need to observe changes, the ports can move to `Flow` with a new decision and the coroutines dependency.
