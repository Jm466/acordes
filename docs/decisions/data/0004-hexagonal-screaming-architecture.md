# 0004. Hexagonal architecture with a screaming structure

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Architecture |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0051](0051-packages-and-naming-in-modules.md), [0059](0059-app-code-under-modules.md) |

## Context

Most of the app's value is in pure logic: music theory, voicing generation, fingering, note naming and diagram layout. That logic must be testable without Android, reusable on other platforms (see [0003](0003-kotlin-compose-multiplatform.md)), and protected from framework details such as Compose, DataStore or audio APIs. The owner wants a hexagonal architecture (ports and adapters) whose top-level structure "screams" what the app does, rather than technical layers such as `ui/`, `data/` or `domain/`.

## Decision

**Top level by capability (screaming).** The repository's top-level modules are named after what the app does:

```
acordes/
├── music/          shared kernel: Note, PitchClass, Interval, Accidental
├── instruments/    instruments, courses and tunings; instrument selection
├── chords/         chord types and formulas; reverse chord lookup
├── voicings/       generating, filtering and ranking playable voicings; finger assignment
├── notation/       note naming systems (solfège, English, German) and spelling
├── diagrams/       chord diagram layout (frets, fingers, barre, hand) and left-handed mirroring
├── playback/       playing a chord as sound
└── app/            composition root: wiring, navigation, Android entry point
```

**Hexagon inside each capability.** Each capability has three folders, each one a Gradle module:

```
chords/
├── domain/      :chords:domain
├── core/        :chords:core
└── adapters/    :chords:adapters
```

| Module | Contents | May depend on |
|---|---|---|
| `<capability>:domain` | Entities, value objects and pure domain services (e.g. `Chord`, `ChordType`, `Tuning`, the voicing generator) | `music`, other capabilities' `domain` |
| `<capability>:core` | Application layer: use cases (inbound ports) and the interfaces of outbound ports | its own `domain`, other capabilities' `domain` and `core` |
| `<capability>:adapters` | Driving adapters (Compose screens and components) and driven adapters (DataStore, audio output) | its own `core` and `domain`, Compose, platform APIs |

- `domain` and `core` modules are **pure Kotlin in `commonMain`**: no Android, Compose or other framework dependencies.
- The dependency direction is **adapters → core → domain**, never the reverse. The compiler enforces every rule in the table, because each module only sees what its build script declares.
- **Ports** live in `core`: inbound ports are use cases (e.g. `FindVoicings`, `IdentifyChord`, `PlayChord`); outbound ports are what the application needs from the outside (e.g. `PreferencesStore`, `AudioOutput`).
- `music` is a shared kernel with only a `domain` module.
- **Adapters** implement outbound ports (DataStore preferences, platform audio) or call inbound ports (Compose UI with ViewModel + StateFlow, unidirectional data flow).
- A capability never depends on another capability's `adapters`.
- `app` is the **composition root**: it wires adapters to ports with manual dependency injection (no Hilt or Koin) and holds navigation.
- A capability can omit a module it has no use for (e.g. `core` or `adapters` when there is nothing to put in them).

## Alternatives considered

- **Layered by technical type (`ui/`, `domain/`, `data/`)**: hides what the app does and lets framework code leak into logic.
- **One Gradle module per capability, with layers only as packages**: fewer modules, but nothing stops Compose or Android from entering the domain except discipline and tests.
- **Two modules per capability (`core` with domain and application as packages, plus `adapters`)**: fewer modules, but the domain/application boundary would rest on architecture tests instead of the compiler. The owner chose three explicit folders.
- **Hilt or Koin for dependency injection**: extra startup cost and dependencies for a graph small enough to wire by hand.

## Consequences

- All music logic is unit-testable on the JVM with no emulator, and reusable on any Kotlin Multiplatform target.
- Adding an instrument, chord type or naming system touches only the relevant `domain`.
- About 20 Gradle modules to maintain; a convention plugin in `build-logic/` keeps their build scripts short, and Gradle's configuration cache and parallel builds offset the build-time cost.
- Cross-capability flows (e.g. reverse lookup needs instruments, voicings and chords) go through `domain` and `core` APIs, which have to be designed with care.

## Open questions

- Whether `diagrams` and `voicings` stay separate or merge once the code exists.
