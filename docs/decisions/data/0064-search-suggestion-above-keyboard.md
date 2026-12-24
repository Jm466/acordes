# 0064. While typing a search, a suggestion appears above the keyboard

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | [0063](0063-search-chords-by-name.md) |
| Extended by | — |

## Context

The chord search of [0063](0063-search-chords-by-name.md) accepts many ways of writing a name, but a user who mistypes or does not know the notation may get no result and not know why.

## Decision

- As the user types a chord name, a bar **above the keyboard** shows a **possible suggestion**: the chord that the text most likely means, or a correction of what was typed.
- Tapping the suggestion opens that chord.

## Consequences

- The domain needs a function that proposes a suggestion for incomplete or mistyped text, next to the search in `notation:domain`.

## Open questions

- How the suggestion is chosen: completion of what was typed, correction of typos, or both, and how far a typo may be from a valid name.
- Whether the bar shows only one suggestion or several.
