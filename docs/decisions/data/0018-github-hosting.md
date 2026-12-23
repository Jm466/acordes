# 0018. Source code is hosted on GitHub

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0034](0034-ci-github-actions.md), [0055](0055-ci-on-push-to-main.md) |

## Context

The project needs a public repository: F-Droid builds the app from public source ([0015](0015-distribution-channels.md)), and the GPL license ([0016](0016-gpl-3-license.md)) is best served by open source access, issues and contributions.

## Decision

- The source code is hosted in a public repository on **GitHub**.

## Alternatives considered

- **Codeberg**: free-software hosting favoured by part of the F-Droid community, but with a smaller audience of potential contributors.
- **GitLab**: comparable features, smaller Android community.

## Consequences

- F-Droid's build recipe will point to the GitHub repository.
- Issues, pull requests and releases are managed on GitHub.
