---
name: architecture
description: Place Kotlin code in the right capability, layer module and package of the hexagonal architecture, and name ports and adapters. Use this skill before creating, moving or renaming code, or adding a capability, module, entity, use case, port, adapter or screen — even if the user only says "añade X", "implementa Y" or "nueva pantalla".
---

# Architecture

The full rationale is in [0004](../../../docs/decisions/data/0004-hexagonal-screaming-architecture.md), [0051](../../../docs/decisions/data/0051-packages-and-naming-in-modules.md) and [0059](../../../docs/decisions/data/0059-app-code-under-modules.md).

## Modules

All the app's code lives in `modules/`: one folder per capability (`music`, `instruments`, `chords`, `voicings`, `notation`, `diagrams`, `playback`, `settings`, `learning`) plus `app`. `build-logic/` holds build code, not app code, and stays at the root. Gradle project paths include the folder: `modules/chords/domain/` is `:modules:chords:domain`. Each capability has up to three Gradle modules:

| Module | Contains | May depend on |
|---|---|---|
| `:modules:<capability>:domain` | Entities, value objects, pure domain services (`Chord`, `Tuning`, the voicing generator) | `:modules:music:domain`, other capabilities' `domain` |
| `:modules:<capability>:core` | Use cases (inbound ports) and outbound port interfaces | its own `domain`, other capabilities' `domain` and `core` |
| `:modules:<capability>:adapters` | Compose screens and components (driving), DataStore and audio (driven). Kotlin Multiplatform with an Android target: shared code in `commonMain`, Android APIs in `androidMain` | its own `core` and `domain`, other capabilities' `domain`, Compose, platform APIs |
| `:modules:app` | Composition root: manual wiring, navigation, Android entry point | everything |

## Rules

- `domain` and `core` are pure Kotlin in `commonMain`: no Android, Compose or other framework types, and no user-visible texts. They report results with return values and their own types.
- Dependencies point inwards: adapters → core → domain. A capability never depends on another capability's `adapters`.
- Only `:modules:app` creates adapters and use cases and connects them, by hand (no Hilt or Koin). Adapters receive use cases and ports through their constructor. A driven adapter that needs an Android `Context` exposes a factory function in `androidMain` that returns the port, such as `createSettingsStore(context): SettingsStore`, and keeps its class `internal`.
- What lives as long as the process (stores, the scope that runs saves) is held by `AcordesApplication`; `MainActivity` creates the use cases and passes them to the UI.
- Technology types stay in their adapter. Ports take and return domain types only.
- Packages are `org.acordes.<capability>.<layer>`, without `modules` ([0017](../../../docs/decisions/data/0017-application-id.md)).
- Outbound ports are named after what they provide (`PreferencesStore`, `AudioOutput`); implementations `<Technology><Port>` (`DataStorePreferencesStore`). Use cases are verb phrases without a suffix (`FindVoicings`, `PlayChord`).

## Package split

- A package holds at most **15 Kotlin files** directly in it; past that, split it into subpackages by use case or topic (`org.acordes.voicings.domain.ranking`). The same limit applies to each subpackage.
- A package may split earlier. A split package keeps at its root the files its subpackages share.

## Steps

1. Work inside out: domain type → port and use case in `core` → port implementation in `adapters` → screen or adapter that calls the use case → wiring in `:modules:app`.
2. Add the tests the `writing-tests` skill requires, including a hand-written `Fake<Port>` for every new port.
3. Run the tests the `tests` skill requires. Konsist architecture tests fail on violations of these rules.

Report the files added per module and any package split.
