# 0043. The screen stays on while the app is in use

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

Musicians often leave the phone or tablet on a music stand while playing, with their hands busy. If the screen turns off, they have to stop playing to wake it.

## Decision

- The app **keeps the screen on** while it is in the foreground, on every screen.
- There is **no setting** to turn this off.

## Consequences

- Uses Android's keep-screen-on window flag, which needs no permission ([0014](0014-offline-no-permissions.md)).
- Battery use rises while the app is open; the system still turns the screen off once the user leaves the app.
