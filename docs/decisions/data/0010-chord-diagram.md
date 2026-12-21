# 0010. Chord diagram shows fingers, a vector hand and supports left-handed mode

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0032](0032-diagram-style-and-orientation.md) |

## Context

The specification asks for a chart, rendered by the phone, showing how to place the fingers for each chord, including the fret and the hand. Since voicings are computed ([0005](0005-compute-voicings.md)), the diagram must be drawn at runtime for any fretting.

## Decision

- The diagram is drawn at runtime as vector graphics (Compose `Canvas`), with no bitmap images.
- It shows the nut or the starting fret number, the frets, each pressed position with the **number of the finger** (1 index, 2 middle, 3 ring, 4 little), barres, and open (○) and muted (×) courses.
- It includes a **vector drawing of the fretting hand** that shows which finger goes where.
- **Left-handed mode** mirrors the diagram and the hand. It is a user setting.
- The diagram layout (positions, finger assignment, mirroring) is computed in pure code in `diagrams:domain`; the Compose adapter only draws it.

## Consequences

- Diagrams scale to any screen density and any instrument with no extra assets.
- The hand drawing is the hardest visual piece: it must adapt to any finger combination and still read clearly at small sizes.
