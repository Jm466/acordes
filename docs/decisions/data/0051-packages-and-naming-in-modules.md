# 0051. Package split and naming of ports and adapters inside each module

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Architecture |
| Supersedes | — |
| Superseded by | — |
| Extends | [0004](0004-hexagonal-screaming-architecture.md) |
| Extended by | — |

## Context

[0004](0004-hexagonal-screaming-architecture.md) fixes the modules (capability × layer) but not how code is arranged inside a module nor how ports and their implementations are named. The owner's .NET template has rules for both, adapted here to Gradle modules and Kotlin packages ([0017](0017-application-id.md)).

## Decision

- Inside a module, code sits in the module's root package (`org.acordes.<capability>.<layer>`) until it holds more than **15 Kotlin files**; then it is split into subpackages by use case or topic (e.g. `org.acordes.voicings.domain.ranking`). The same limit applies to each subpackage.
- Only files directly in the package count. A package may split earlier. A split package keeps at its root the files its subpackages share.
- Outbound ports are named after what they provide (`PreferencesStore`, `AudioOutput`); their implementations are named `<Technology><Port>` (`DataStorePreferencesStore`).
- Inbound ports (use cases) keep the verb-phrase names of [0004](0004-hexagonal-screaming-architecture.md) (`FindVoicings`, `PlayChord`), without a `UseCase` suffix.

## Consequences

- Packages stay small enough to scan, and a package name says what is inside.
- Konsist tests ([0033](0033-strict-quality-tooling.md)) can enforce the file limit and the naming.
