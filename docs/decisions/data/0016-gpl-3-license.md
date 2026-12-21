# 0016. License GPL-3.0-or-later; iOS support is dropped if it conflicts

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Licensing |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

The specification sets a GPL license. The Apple App Store terms have been found incompatible with the GPL in the past (e.g. VLC was removed in 2011). The structure chosen in [0003](0003-kotlin-compose-multiplatform.md) keeps an iOS version possible.

## Decision

- The app is licensed under **GPL-3.0-or-later**.
- Every dependency must have a license compatible with GPLv3 (e.g. Apache-2.0, MIT, BSD, LGPL).
- If the GPL conflicts with distributing an iOS version, **iOS support is dropped**; the license does not change.

## Alternatives considered

- **GPL-2.0**: incompatible with Apache-2.0, the license of AndroidX and Kotlin libraries.
- **Changing the license to allow the App Store**: rejected; the license takes priority over iOS.

## Consequences

- A `LICENSE` file with the GPLv3 text is needed at the repository root, and source files should carry an SPDX header (`SPDX-License-Identifier: GPL-3.0-or-later`).
- New dependencies must have their license checked before being added.
