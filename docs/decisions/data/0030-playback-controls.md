# 0030. Playback controls: strum/arpeggio selector and per-string buttons

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Audio |
| Supersedes | — |
| Superseded by | — |
| Extends | [0012](0012-chord-playback.md) |
| Extended by | — |

## Context

[0012](0012-chord-playback.md) decided that chords can be played with on-device synthesis. A strum plays all strings almost at once (about 20 ms apart); an arpeggio plays them one by one (about 200 ms apart), which helps check that each string sounds clean. Players also want to hear a single string.

## Decision

- A **segmented button** (Material 3) selects the playback mode: **strum** or **arpeggio**.
- A **play button (▶)** next to the segmented button plays the whole voicing in the selected mode.
- Below the strings of the diagram there is a **semi-transparent button per string** that plays only that string, at the fretted position of the current voicing. Muted strings have no button or a disabled one.
- Each instrument has its own synthesis parameters; double courses are synthesized as two slightly detuned strings.

## Consequences

- The per-string buttons must stay out of the way of the diagram and meet the 48 dp touch target of [0027](0027-accessibility.md), which constrains the diagram's minimum width.
