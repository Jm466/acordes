# 0041. Release builds are signed in CI with keys kept in GitHub secrets

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Distribution |
| Supersedes | — |
| Superseded by | — |
| Extends | [0029](0029-signing-key.md), [0034](0034-ci-github-actions.md) |
| Extended by | — |

## Context

[0034](0034-ci-github-actions.md) builds releases from tags but left open how they are signed. [0029](0029-signing-key.md) requires the app signing key never to be in the repository. Signing locally keeps the key on the owner's machine; signing in CI is more convenient and repeatable.

## Decision

- Release builds are **signed in GitHub Actions**, in the workflow triggered by `vX.Y.Z` tags.
- The keystores and their passwords are stored as **encrypted GitHub Actions secrets**, never in the repository and never printed in logs:
  - the **app signing key** signs the APK published on GitHub Releases, which F-Droid compares with its reproducible build ([0015](0015-distribution-channels.md));
  - the **upload key** signs the AAB sent to Google Play, which Google re-signs with the app signing key ([0029](0029-signing-key.md)).
- The password manager and the offline backup of [0029](0029-signing-key.md) remain the master copies.

## Alternatives considered

- **Signing locally**: the key never leaves the owner's machine, but every release needs manual steps and the owner's computer.

## Consequences

- Anyone able to change the release workflow could misuse the secrets. Restricting the secrets to a protected GitHub environment used only by the release workflow, and requiring the owner's approval for it, reduces that risk.
- If the secrets leak, the upload key can be reset through Google; the app signing key cannot, so its exposure in CI is the main risk accepted here.
