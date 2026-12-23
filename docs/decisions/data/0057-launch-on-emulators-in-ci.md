# 0057. CI launches the app on emulators with the oldest and the target Android version

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | [0055](0055-ci-on-push-to-main.md) |
| Extended by | — |

## Context

The tests of [0033](0033-strict-quality-tooling.md) run on the JVM. They do not show that the installed app starts on a real Android system, and the screenshot tests cannot draw below API 26, while the app supports API 24. [0019](0019-min-sdk-24.md) asks for testing on an Android 7 device or emulator.

## Decision

- On every push to `main`, after the checks pass, CI installs the debug APK on an emulator, launches it and checks that it is still running and showing its screen.
- It does so on **API 24**, the oldest supported version, and on the version of `targetSdk`.
- The screenshot of each run is kept as an artifact of the workflow.

## Alternatives considered

- **Only the JVM tests**: faster, but a crash at startup on an old Android version would reach users.
- **Instrumented UI tests on the emulator**: check more, but are slow, and the JVM tests already cover the behaviour.

## Consequences

- CI takes a few minutes longer.
- When `targetSdk` changes, the emulator version in the workflow changes with it.
- The release build, minified by R8, is built but not launched.
