# 0003. Kotlin with Compose Multiplatform, Android first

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

The technology was chosen against these criteria, in priority order: resource usage, speed, security, offline use, modern tooling, cross-platform. The app must also build cleanly on F-Droid, which requires a fully free toolchain and dependencies.

## Decision

- The app is written in **Kotlin** (2.x, K2 compiler).
- The UI uses **Compose Multiplatform**; on Android this is Jetpack Compose itself.
- The project is structured as **Kotlin Multiplatform**: domain and UI code live in common source sets.
- **Android is the only target** for now. iOS is not planned, but the structure keeps it possible without a rewrite.

## Alternatives considered

- **Java with XML views**: same runtime performance, but it cannot use Compose or Kotlin Multiplatform, it is more verbose, and Google's tooling and documentation are Kotlin-first.
- **Flutter**: strong cross-platform support, but larger APKs (about 8–15 MB versus 2–4 MB), more memory use, and a more involved F-Droid build.
- **React Native**: ships a JavaScript engine, has a heavy dependency tree, and makes F-Droid builds hard.
- **PWA or WebView**: weakest on speed and offline use, and not a native app on the stores.

## Consequences

- Smallest footprint and native speed on Android, which matches the top two criteria.
- An iOS target would add 10–20 MB of rendering engine to that build and would need the licensing issue in [0016](0016-gpl-3-license.md) resolved.
- Contributors need to know Kotlin and Compose.
