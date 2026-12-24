# 0044. First launch asks for instrument, naming system, handedness and diagram orientation

| Field | Value |
|---|---|
| Status | Superseded |
| Date | 2026-12-21 |
| Area | UI |
| Supersedes | — |
| Superseded by | [0066](0066-first-run-setup-three-steps.md) |
| Extends | — |
| Extended by | — |

## Context

Several settings change the whole experience from the first screen: the instrument, the note naming system ([0009](0009-note-naming-systems.md)), left-handed mode ([0010](0010-chord-diagram.md)) and the diagram orientation ([0032](0032-diagram-style-and-orientation.md)). Guessing them wrongly gives a poor first impression and forces the user to hunt through the settings.

## Decision

On first launch, a short setup asks, one step at a time:

1. **Which instrument** the user plays ([0007](0007-supported-instruments.md)).
2. **Which naming system** they use (solfège, English, German), preselected according to the device language as in [0009](0009-note-naming-systems.md).
3. Whether they are **right- or left-handed**.
4. Whether they prefer the diagram **vertical or horizontal**, with a preview of each.

- Every answer can be changed later in the settings.
- The app then opens on the chosen instrument and remembers the last instrument used.

## Consequences

- The setup must be quick (four taps) and fully accessible ([0027](0027-accessibility.md)).
- The prototype must include the setup flow.
