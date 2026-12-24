# 0028. Favorites are stored in DataStore; no database

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0061](0061-favorites-scope.md) |

## Context

Players want quick access to the chords and voicings they practise. A list of a few hundred favorites fits easily in DataStore, already used for settings ([0014](0014-offline-no-permissions.md)). Songs or setlists would need a database, adding weight against the top criterion of resource usage.

## Decision

- The user can mark chords and voicings as **favorites** and see them in a favorites list.
- When a chord is opened, its **favorite voicings are shown first**, before the ranked ones.
- Favorites are stored with **DataStore**, behind an outbound port in `core`.
- **No database** is used for now; songs and setlists are out of scope.

## Alternatives considered

- **No favorites in the first release**: simpler, but loses a frequently requested feature at little cost.
- **Favorites plus songs and setlists with SQLDelight**: richer, but heavier and out of scope.

## Consequences

- Because storage is behind a port, moving to a database later only means a new adapter.
