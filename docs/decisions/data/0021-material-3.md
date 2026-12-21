# 0021. Material 3 visual style with dark mode and dynamic color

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

The app needs a visual style that feels at home on Android, is available in Compose Multiplatform without extra dependencies, and is comfortable in low light (rehearsals, stages).

## Decision

- The UI follows **Material 3** (Material You).
- Light and **dark mode**, following the system setting.
- **Dynamic color** (palette from the user's wallpaper) on Android 12+, with the app's own palette on older versions.

## Consequences

- The chord diagram must stay legible in both themes and with any dynamic palette; its colors are derived from the theme, never hard-coded.
