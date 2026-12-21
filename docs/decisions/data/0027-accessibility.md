# 0027. Accessibility is built in from the start, including spoken chord diagrams

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Blind and low-vision users rely on TalkBack, which reads the screen aloud. A diagram drawn on a canvas is only pixels: without a text description, TalkBack says nothing about it. Since the diagram layout is computed in pure code ([0010](0010-chord-diagram.md)), producing a description is cheap now and expensive to retrofit.

## Decision

- Every chord diagram has a **spoken description** generated from its layout, e.g. "C major. String 5, fret 3, finger 3. String 4, fret 2, finger 2. String 2, fret 1, finger 1. Strings 3 and 1 open. String 6 not played." It is translated like any other text and uses the active naming system.
- The UI respects the system font size, meets WCAG AA contrast in light and dark themes, uses touch targets of at least 48 dp, and never conveys information through color alone.
- All interactive elements (including per-string play buttons and the reverse-lookup diagram) have accessible labels and work with TalkBack.

## Consequences

- The description generator lives in `diagrams:domain` and is unit-tested.
- Accessibility checks (Compose UI tests with semantics, Android Lint accessibility rules) become part of the quality gate.
