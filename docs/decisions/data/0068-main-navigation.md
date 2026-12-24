# 0068. Four sections in an adaptive navigation bar: Chords, Identify, Learn and Settings

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | [0065](0065-learning-section.md) |
| Extended by | — |

## Context

The app has several areas: viewing chords, identifying a chord from a fretting ([0011](0011-reverse-chord-lookup.md)), the learning section ([0065](0065-learning-section.md)), which left open how it is reached, and the settings. It runs on phones and tablets, in portrait and landscape ([0022](0022-tablets-and-landscape.md)), often on a music stand, so the chord diagram needs as much room as possible.

## Decision

- The app has four sections, in this order: **Chords**, **Identify**, **Learn** and **Settings**.
- They are reached through Material 3's **adaptive navigation**: a bottom navigation bar on compact windows (a phone in portrait) and a navigation rail at the side on wider ones (landscape and tablets).
- The app opens on Chords. The back button on another section returns to Chords.
- Identifying a chord is its own section, not a mode of the Chords section.
- The learning section is also reached from the links of the concepts it explains ([0065](0065-learning-section.md)).

## Alternatives considered

- **Navigation drawer behind a ☰ button**: gives the diagram the whole screen, but hides the sections and needs two taps; discarded for only four sections.
- **A single chord screen with icons for Learn and Settings in the top bar**: the simplest, but makes the other areas secondary screens instead of sections.
- **Identifying as a mode inside the Chords section**: keeps three tabs, but adds a row to the chord screen and makes identification harder to discover.

## Consequences

- Each section label must fit in the navigation bar in the six languages ([0013](0013-ui-languages.md)).
- The bar takes vertical room on phones in portrait; in landscape the rail takes horizontal room instead.
