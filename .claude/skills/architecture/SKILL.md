---
name: architecture
description: Place Kotlin code in the right capability, layer module and package of the hexagonal architecture, and name ports and adapters. Use this skill before creating, moving or renaming code, or adding a capability, module, entity, use case, port, adapter or screen — even if the user only says "añade X", "implementa Y" or "nueva pantalla".
---

# Architecture

The full rationale is in [0004](../../../docs/decisions/data/0004-hexagonal-screaming-architecture.md) and [0051](../../../docs/decisions/data/0051-packages-and-naming-in-modules.md).

## Modules

Top-level folders are capabilities (`music`, `instruments`, `chords`, `voicings`, `notation`, `diagrams`, `playback`) plus `app`. Each capability has up to three Gradle modules:

| Module | Contains | May depend on |
|---|---|---|
| `:<capability>:domain` | Entities, value objects, pure domain services (`Chord`, `Tuning`, the voicing generator) | `:music:domain`, other capabilities' `domain` |
| `:<capability>:core` | Use cases (inbound ports) and outbound port interfaces | its own `domain`, other capabilities' `domain` and `core` |
| `:<capability>:adapters` | Compose screens and components (driving), DataStore and audio (driven) | its own `core` and `domain`, Compose, platform APIs |
| `:app` | Composition root: manual wiring, navigation, Android entry point | everything |

## Rules

- `domain` and `core` are pure Kotlin in `commonMain`: no Android, Compose or other framework types, and no user-visible texts. They report results with return values and their own types.
- Dependencies point inwards: adapters → core → domain. A capability never depends on another capability's `adapters`.
- Only `:app` creates adapters and use cases and connects them, by hand (no Hilt or Koin). Adapters receive use cases and ports through their constructor.
- Technology types stay in their adapter. Ports take and return domain types only.
- Packages are `org.acordes.<capability>.<layer>` ([0017](../../../docs/decisions/data/0017-application-id.md)).
- Outbound ports are named after what they provide (`PreferencesStore`, `AudioOutput`); implementations `<Technology><Port>` (`DataStorePreferencesStore`). Use cases are verb phrases without a suffix (`FindVoicings`, `PlayChord`).

## Package split

- A package holds at most **15 Kotlin files** directly in it; past that, split it into subpackages by use case or topic (`org.acordes.voicings.domain.ranking`). The same limit applies to each subpackage.
- A package may split earlier. A split package keeps at its root the files its subpackages share.

## Steps

1. Work inside out: domain type → port and use case in `core` → port implementation in `adapters` → screen or adapter that calls the use case → wiring in `:app`.
2. Add the tests the `writing-tests` skill requires, including a hand-written `Fake<Port>` for every new port.
3. Run the tests the `tests` skill requires. Konsist architecture tests fail on violations of these rules.

Report the files added per module and any package split.
