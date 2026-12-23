# 0058. CI downloads dependencies from Google's mirror of Maven Central

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Maven Central limits the requests of each address, and GitHub's runners share theirs with many projects. The first CI run ([0055](0055-ci-on-push-to-main.md)) failed with HTTP 429 (Too Many Requests), also through the Gradle plugin portal, which redirects to Maven Central.

## Decision

- CI downloads from Google's mirror of Maven Central, `maven-central.storage-download.googleapis.com`, through a Gradle init script in `.github/gradle/`.
- The build itself keeps declaring Maven Central, so local builds and F-Droid ([0015](0015-distribution-channels.md)) do not depend on the mirror.

## Rationale

- The source of a file does not affect security: the dependency verification of [0014](0014-offline-no-permissions.md) checks every download against its known checksum.

## Alternatives considered

- **Retrying until Maven Central answers**: slow, and still fails at busy times.
- **Declaring the mirror in the build**: would impose it on every machine and on F-Droid, which only needs the standard repositories.

## Consequences

- CI depends on a mirror that can lag behind Maven Central, so a version published very recently may be missing for a while.
- The same script can be copied to `~/.gradle/init.d/` on any other machine that gets the same error.
