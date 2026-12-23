---
name: signing-and-secrets
description: Handle signing keys, keystores, passwords and any other secret without committing them. Use this skill when touching release signing, keystores, `keystore.properties`, GitHub Actions secrets, the release workflow, or any value that must stay private.
---

# Signing and secrets

## Rules

- Never write a key, keystore, password or any other secret in code or in a repository file, not even as a default or sample value. `.gitignore` already excludes `*.jks`, `*.keystore`, `*.p12`, `*.pepk`, `keystore.properties` and `signing.properties`.
- The app signing key and the upload key are kept in the password manager and an offline backup, which are the master copies ([0029](../../../docs/decisions/data/0029-signing-key.md)).
- Release builds are signed only in GitHub Actions, from encrypted secrets, in the workflow triggered by `vX.Y.Z` tags ([0041](../../../docs/decisions/data/0041-sign-releases-in-ci.md)). Workflows never print secrets or write them to artifacts.
- Local builds are debug builds and need no secret. A build script that reads signing data reads it from environment variables set by CI, and still builds without them.
- The app itself has no secrets: it has no network access and no accounts ([0014](../../../docs/decisions/data/0014-offline-no-permissions.md)).

## Steps

1. When a new secret is needed in CI, add it as a GitHub Actions secret (the owner does this) and read it as an environment variable in the workflow.
2. Check with `git status` and `git diff --cached` that no secret file or value is staged.

List the secrets referenced and confirm that no real value was committed.
