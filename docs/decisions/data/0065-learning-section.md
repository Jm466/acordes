# 0065. The app has a learning section that explains the musical concepts it uses

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0068](0068-main-navigation.md) |

## Context

The app shows concepts that a beginner may not know. Examples are a chord "without fifth" ([0060](0060-identify-chords-without-fifth.md)), the root of a chord, a capo, and the many ways of writing a chord name that the search accepts ([0063](0063-search-chords-by-name.md)). Without an explanation, these marks and options are confusing.

## Decision

- The app has a **learning section** with pages that explain the musical concepts it uses, written for beginners.
- Where the app shows one of those concepts, it **links to its page**. The first link is the "without fifth" mark of chord identification.
- One page explains **every option of the chord search**: naming systems, spaces, sharp and flat signs, case, and the alternative symbols.

## Consequences

- Its texts are localized like every other text ([0013](0013-ui-languages.md)), and the note names in them follow the chosen naming system ([0062](0062-note-naming-and-chord-names.md)).

## Open questions

- Which concepts it covers besides the ones above, and how the section is reached from the main screen.
