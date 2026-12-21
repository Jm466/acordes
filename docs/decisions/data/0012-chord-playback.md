# 0012. Chords can be played as sound, synthesized on the device

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Audio |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0030](0030-playback-controls.md) |

## Context

Hearing a voicing helps to check it is being played correctly. Bundling recorded samples for every instrument and note would make the app much larger, against the top criterion of resource usage.

## Decision

- The user can play the voicing shown, strummed or note by note.
- The sound is **synthesized on the device** with a plucked-string algorithm (e.g. Karplus-Strong), with no audio files.
- The pitches come from the voicing and the instrument's tuning, including double courses.
- Audio output is a port (`AudioOutput`) in `playback:core`; the Android adapter implements it with the platform audio API.

## Consequences

- No size increase from audio assets, and no permissions needed.
- The synthesized timbre is an approximation; each instrument may need its own parameters to sound recognisable.
