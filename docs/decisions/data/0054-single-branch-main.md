# 0054. Development happens on a single branch, main

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | [0033](0033-strict-quality-tooling.md) |
| Extended by | — |

## Context

The project has a single developer, its owner, helped by AI agents, and does not accept external pull requests ([0037](0037-closed-to-contributions.md)). No decision said how branches are used. [0033](0033-strict-quality-tooling.md) requires GitHub branch protection before merging and [0034](0034-ci-github-actions.md) runs CI on pull requests, which assume feature branches, while in practice every commit has gone directly to `main`.

## Decision

- All development happens on **`main`**. No other branch is created, not even a short-lived local one; commits are made and pushed directly to `main`.
- There are no merges or pull requests within the project. The "Merging" row of [0033](0033-strict-quality-tooling.md) is replaced by: the quality checks run before each commit (pre-commit hook and [0040](0040-local-test-policy.md)) and again in CI on every push to `main` ([0055](0055-ci-on-push-to-main.md)).
- GitHub branch protection on `main` only forbids force pushes and deleting the branch.
- Releases are still marked with `vX.Y.Z` tags on `main` ([0036](0036-semantic-versioning.md)).

## Rationale

- With one developer, branches and pull requests add steps without adding review.
- A linear history on `main` keeps the log simple and fits the `git-compact` skill, which only rewrites unpushed commits.

## Alternatives considered

- **A branch and a pull request per task**: CI would check every change before it reached `main`, but with no reviewer it only adds ceremony.
- **A `develop` branch with `main` for releases (Git Flow)**: designed for parallel releases and teams; releases already come from tags.

## Consequences

- A change that breaks CI reaches `main` before CI catches it; the local tests of [0040](0040-local-test-policy.md) are the barrier before pushing, and a broken `main` is fixed with the next commit.
- Pushed commits are never rewritten, so a mistake on `main` is fixed with a new commit or a revert, not with a force push.
- If the project opens to contributions, this decision has to be revisited.
