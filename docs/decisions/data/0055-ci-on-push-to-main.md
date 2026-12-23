# 0055. CI with GitHub Actions: all checks on every push to main, releases from tags

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | [0034](0034-ci-github-actions.md) |
| Superseded by | — |
| Extends | [0018](0018-github-hosting.md) |
| Extended by | [0057](0057-launch-on-emulators-in-ci.md) |

## Context

[0034](0034-ci-github-actions.md) ran CI on pull requests. [0054](0054-single-branch-main.md) sets that all development happens on `main` with no pull requests, so CI would never run. [0034](0034-ci-github-actions.md) already had an extension ([0041](0041-sign-releases-in-ci.md)), so this decision restates everything still in force on CI and supersedes it ([0049](0049-rules-in-area-skills.md)). [0041](0041-sign-releases-in-ci.md) stays in force unchanged.

## Decision

- CI runs on **GitHub Actions**.
- On every **push to `main`**: all quality checks of [0033](0033-strict-quality-tooling.md) and the complete test suite.
- On every **tag `vX.Y.Z`** ([0036](0036-semantic-versioning.md)): build the release APK and AAB, signed as [0041](0041-sign-releases-in-ci.md) describes.

## Consequences

- CI checks changes after they reach `main`, not before; the local tests of [0040](0040-local-test-policy.md) are what keeps failures out of `main`.
- Release builds in CI must stay reproducible ([0015](0015-distribution-channels.md)).
- The app signing key must never reach CI logs or the repository ([0029](0029-signing-key.md)).
