# 0067. Diagram orientation is a setting: always vertical, always horizontal, or following the screen by default

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | UI |
| Supersedes | — |
| Superseded by | — |
| Extends | [0032](0032-diagram-style-and-orientation.md) |
| Extended by | — |

## Context

[0032](0032-diagram-style-and-orientation.md) draws the diagram vertically by default and offers a setting to rotate it horizontally. Musicians often place the phone or tablet on a music stand in landscape ([0022](0022-tablets-and-landscape.md)), where a horizontal diagram uses the space better, while in portrait a vertical one fits best.

## Decision

- The settings offer three diagram orientations:
  - **Follow the screen** (the default): vertical when the screen is in portrait, horizontal when it is in landscape.
  - **Always vertical**: strings vertical, frets horizontal, nut at the top.
  - **Always horizontal**: the vertical diagram rotated 90°.
- The orientation is chosen only in the settings; the first-launch setup does not ask for it ([0066](0066-first-run-setup-three-steps.md)).
- Everything else in [0032](0032-diagram-style-and-orientation.md) stays: the schematic style, and the hand, finger numbers, per-string buttons and left-handed mirroring rotating with the diagram.

## Consequences

- The orientation of a diagram depends on the setting and on the orientation of the window, so it can change while the app is open.
