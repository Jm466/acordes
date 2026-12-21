# 0017. Application id and package root are org.acordes.app

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Architecture |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Android identifies an app by its application id. Once the app is published on Google Play, the id can never change; F-Droid also uses it as the app's identity. The Kotlin package root of the code is usually derived from it.

## Decision

- The application id is **`org.acordes.app`**.
- Kotlin packages start with `org.acordes`, followed by the capability and layer of [0004](0004-hexagonal-screaming-architecture.md), e.g. `org.acordes.chords.domain`, `org.acordes.chords.core`, `org.acordes.chords.adapters`.

## Consequences

- The id is fixed for the life of the app from the first publication.
- By convention the id is a reversed domain the developer controls; the project does not need to own `acordes.org` to publish, but owning it would avoid confusion.
