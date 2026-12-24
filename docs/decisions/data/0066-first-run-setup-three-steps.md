# 0066. First launch asks for instrument, naming system and handedness, with every answer preselected

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | UI |
| Supersedes | [0044](0044-first-run-setup.md) |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

[0044](0044-first-run-setup.md) planned a four-step setup on first launch: instrument, naming system, handedness and diagram orientation. When the setup was designed, the diagram orientation became a setting with three options ([0067](0067-diagram-orientation-setting.md)) whose default, following the screen, suits almost everyone. Asking for it on first launch adds a step that most users do not need.

## Decision

On first launch, a short setup asks, one step at a time:

1. **Which instrument** the user plays ([0007](0007-supported-instruments.md)). Guitar is preselected.
2. **Which naming system** they use: solfège, English or German. The one that matches the device language is preselected, as in [0062](0062-note-naming-and-chord-names.md).
3. Whether they are **right- or left-handed**. Right-handed is preselected.

- Every step opens with its default already chosen, so the user can finish with three taps on **Next**.
- Each step after the first has a **Previous** button. The last step's button finishes the setup.
- There is **no skip button**: the preselected answers make it unnecessary.
- The diagram orientation is not asked; it is only in the settings ([0067](0067-diagram-orientation-setting.md)).
- Every answer can be changed later in the settings. The app then opens on the chosen instrument and remembers the last instrument used.
- The setup is shown only until it has been finished once.

## Alternatives considered

- **Four steps, including the orientation** ([0044](0044-first-run-setup.md)): replaced because the default orientation follows the screen and fits nearly every user.
- **A skip button that accepts every default**: discarded because the defaults are already chosen, so Next does the same with one more tap per step and the user still sees what was chosen.

## Consequences

- The setup must be quick (three taps) and fully accessible ([0027](0027-accessibility.md)).
- The settings are stored only when the setup is finished, so closing the app during the setup shows it again on the next launch.
