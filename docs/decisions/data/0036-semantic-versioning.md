# 0036. Semantic versioning, with versionCode derived from the version

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Android apps carry a human-readable `versionName` and an integer `versionCode` that must increase with every release on both stores.

## Decision

- `versionName` follows **Semantic Versioning**: `MAJOR.MINOR.PATCH`.
- `versionCode` is derived from it: `MAJOR × 10000 + MINOR × 100 + PATCH` (e.g. 1.2.3 → 10203). MINOR and PATCH stay below 100.
- Releases are git tags `vMAJOR.MINOR.PATCH` ([0034](0034-ci-github-actions.md)).
- Conventional Commits ([0020](0020-conventional-commits.md)) determine the bump: `feat` → MINOR, `fix`/`perf` → PATCH, breaking change → MAJOR.

## Consequences

- Both values come from a single source and never get out of step.
- Changelogs per `versionCode` can be generated from the commit history.
