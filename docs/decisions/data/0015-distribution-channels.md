# 0015. Distribution through Google Play and F-Droid with reproducible builds

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Distribution |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0029](0029-signing-key.md), [0038](0038-fastlane-metadata.md) |

## Context

The specification sets Google Play and F-Droid as the initial distribution channels. F-Droid builds apps from source; if the build is reproducible, it can publish the APK signed by the developer, so users can move between channels without reinstalling.

## Decision

- The app is published on **Google Play** and **F-Droid**.
- Builds are **reproducible**, so F-Droid can distribute the developer-signed APK.
- Everything needed to build is free software and available from public repositories.

## Consequences

- Build inputs must be pinned (toolchain, dependency versions) and free of timestamps or other non-deterministic content.
- The same signing key must be used for both channels.
