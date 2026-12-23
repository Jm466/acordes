# 0034. CI with GitHub Actions: all checks on pull requests, releases from tags

| Field | Value |
|---|---|
| Status | Superseded |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | [0055](0055-ci-on-push-to-main.md) |
| Extends | [0018](0018-github-hosting.md) |
| Extended by | [0041](0041-sign-releases-in-ci.md) |

## Context

[0018](0018-github-hosting.md) left open the CI service. The code is on GitHub, and the quality checks of [0033](0033-strict-quality-tooling.md) must run on every change.

## Decision

- CI runs on **GitHub Actions**.
- On every **pull request**: all quality checks of [0033](0033-strict-quality-tooling.md) and the complete test suite. All are required before merging.
- On every **tag `vX.Y.Z`** ([0036](0036-semantic-versioning.md)): build the release APK and AAB.

## Consequences

- Release builds in CI must stay reproducible ([0015](0015-distribution-channels.md)).
- The app signing key must never reach CI logs or the repository ([0029](0029-signing-key.md)); how releases are signed in CI is still to be defined.
