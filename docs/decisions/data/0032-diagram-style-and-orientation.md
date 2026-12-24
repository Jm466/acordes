# 0032. Schematic vector style; vertical diagram by default, rotatable to horizontal

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | [0010](0010-chord-diagram.md) |
| Extended by | [0067](0067-diagram-orientation-setting.md) |

## Context

[0010](0010-chord-diagram.md) left open the visual style of the hand and whether the diagram can be shown horizontally. Method books usually draw chord diagrams with the strings vertical; some players prefer the view they see when looking down at the neck, with the strings horizontal.

## Decision

- The diagram and the hand drawing use a **schematic, modern vector style**: straight lines, simple geometric shapes, flat colors from the theme ([0021](0021-material-3.md)); no realistic or hand-drawn outlines.
- By default the diagram is **vertical**: strings vertical, frets horizontal, nut at the top.
- A setting **rotates the diagram 90°** to show it **horizontally**. The hand, finger numbers, per-string buttons ([0030](0030-playback-controls.md)) and left-handed mirroring rotate with it.

## Consequences

- The layout in `diagrams:domain` is computed in an orientation-independent way and transformed for vertical, horizontal and left-handed views, so the three settings combine without special cases.
- The prototype must show both orientations.
