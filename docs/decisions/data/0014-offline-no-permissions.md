# 0014. Offline by design: no permissions, no network, no trackers

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Security |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Security and offline use are the third and fourth priorities. Everything the app does (computing voicings, drawing diagrams, synthesizing sound) can run on the device. F-Droid flags apps with trackers or proprietary services as having "anti-features".

## Decision

- The app requests **no Android permissions**, including `INTERNET`.
- No Google Play Services, analytics, crash reporting, ads or any other tracker or proprietary library.
- Release builds are minified and obfuscated with R8.
- Gradle dependency verification is enabled, so every dependency is checked against known checksums.
- Settings are stored locally with DataStore; there is no database and no account.

## Consequences

- The app works the same with or without a connection, and cannot leak user data over the network.
- No remote crash reports: bugs must come from users' reports.
- Any future feature needing the network would require superseding this decision.
