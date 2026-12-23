# 0020. Commit messages follow Conventional Commits

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0048](0048-no-ai-attribution-in-commits.md) |

## Context

A consistent commit format makes the history readable and allows changelogs for F-Droid and Google Play to be generated automatically.

## Decision

- Commit messages follow **Conventional Commits 1.0**: `type(scope): description`, in English ([0002](0002-english-for-code.md)).
- Types: `feat`, `fix`, `refactor`, `perf`, `test`, `docs`, `build`, `ci`, `chore`. Breaking changes are marked with `!` or a `BREAKING CHANGE:` footer.
- The scope is the capability when it applies: `chords`, `voicings`, `instruments`, `notation`, `diagrams`, `playback`, `music`, `app`; `decisions` for decision records.

Example: `feat(voicings): rank voicings by playability`.

## Consequences

- Changelogs and version bumps can be derived from the history.
- A commit-message check can be added to CI.

## References

- https://www.conventionalcommits.org/en/v1.0.0/
