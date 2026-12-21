# 0022. Tablets and landscape orientation are supported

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

Musicians often place a tablet or phone on a music stand, frequently in landscape.

## Decision

- The app supports phones and tablets, in portrait and landscape.
- Layouts adapt to the window size classes (compact, medium, expanded) instead of stretching the phone layout; on wide screens, selection and diagrams can be shown side by side.

## Consequences

- Each screen needs at least a compact and an expanded layout, and the prototype must show both.
- Google Play's large-screen quality guidelines apply.
