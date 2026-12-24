# 0069. Settings stored with DataStore in a `settings` capability; navigation with Navigation Compose and the adaptive navigation suite

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-24 |
| Area | Architecture |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

The first-launch setup ([0066](0066-first-run-setup-three-steps.md)), the settings screen and the sections of [0068](0068-main-navigation.md) need a place to keep the user's choices between launches, a way to move between sections, and code in the hexagonal structure of [0004](0004-hexagonal-screaming-architecture.md). Favorites already plan to use DataStore ([0028](0028-favorites-datastore.md)).

## Decision

- A **`settings` capability** holds the user's choices: instrument, naming system, handedness, diagram orientation and chord symbol style. Its `domain` has the settings and their defaults, its `core` the use cases and the `SettingsStore` port, and its `adapters` the DataStore implementation, the settings screen and the first-launch setup.
- A **`learning` capability** holds the learning section; for now it has only `adapters`.
- The settings are stored with **Jetpack DataStore Preferences** (`androidx.datastore:datastore-preferences`).
- Moving between sections uses Compose Multiplatform's **Navigation Compose** (`org.jetbrains.androidx.navigation:navigation-compose`).
- The navigation bar and rail come from Compose Multiplatform's **Material 3 adaptive navigation suite** (`org.jetbrains.compose.material3:material3-adaptive-navigation-suite`).

## Rationale

- DataStore works offline, needs no database ([0028](0028-favorites-datastore.md)) and suits a few key-value settings.
- Navigation Compose keeps the state of each section and handles the back button; the navigation suite switches between bar and rail by window size, which [0022](0022-tablets-and-landscape.md) requires.

## Consequences

- `adapters` modules are Kotlin Multiplatform modules with an Android target, built by their own convention plugin.
- The adapters that use DataStore are tested with an in-memory DataStore, not with a file.
