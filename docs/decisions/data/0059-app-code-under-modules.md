# 0059. The app's code lives under a `modules/` folder

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | Architecture |
| Supersedes | — |
| Superseded by | — |
| Extends | [0004](0004-hexagonal-screaming-architecture.md) |
| Extended by | — |

## Context

[0004](0004-hexagonal-screaming-architecture.md) put each capability (`music`, `chords`, `voicings`…) and `app` at the root of the repository. The root also holds folders that are not app code (`build-logic`, `config`, `design`, `docs`, `gradle`, `scripts`), so the root mixes both kinds and it is not clear at a glance which folders are code. The owner wants all the app's code under one parent folder.

## Decision

- The capability folders and `app` live in **`modules/`**:

  ```
  acordes/
  ├── modules/
  │   ├── app/
  │   ├── music/
  │   ├── instruments/
  │   ├── chords/
  │   ├── voicings/
  │   └── …            notation, diagrams, playback when they exist
  ├── build-logic/
  ├── config/
  ├── docs/
  └── …
  ```

- **Gradle project paths include the folder**: `modules/chords/domain/` is `:modules:chords:domain`, and `modules/app/` is `:modules:app`. The path always matches the folder, with no `projectDir` remapping.
- **`build-logic/` stays at the root.** It is build code (convention plugins), not app code, and lives next to `gradle/`.
- **Packages do not change**: they stay `org.acordes.<capability>.<layer>` ([0017](0017-application-id.md)), without `modules`. The same applies to the Maven group of each module.
- Everything else in [0004](0004-hexagonal-screaming-architecture.md) stays in force: capabilities, the three layer modules and their dependency rules. Paths such as `chords/domain/` in earlier decisions are now under `modules/`.

## Alternatives considered

- **Capabilities at the root (as in 0004)**: the root says what the app does at first sight, but mixes code and non-code folders.
- **`src/` or `capabilities/` as the folder name**: `src/` clashes with the `src/` folder inside every module; `capabilities/` does not fit `app`, which is not a capability.
- **Short project paths (`:chords:domain`) by remapping `projectDir`**: shorter commands, but project paths would no longer match the folders.
- **`build-logic/` under `modules/` too**: it would mix build code with app code.

## Consequences

- The root separates app code (`modules/`) from build, configuration and documentation.
- Gradle commands are longer: `./gradlew :modules:app:assembleDebug`.
- The architecture test derives the expected package from the module's folder inside `modules/`.
