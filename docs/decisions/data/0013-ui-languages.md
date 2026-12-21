# 0013. Initial UI languages: Spanish, English, Portuguese, French, German and Italian

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Localization |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0031](0031-ai-translations.md), [0039](0039-european-portuguese.md) |

## Context

The specification says the app will be available in the main languages.

## Decision

- The first release is translated into **Spanish, English, Portuguese, French, German and Italian**.
- All user-facing text lives in Compose Multiplatform resources; English is the fallback.
- The UI language follows the device; the note naming system is independent (see [0009](0009-note-naming-systems.md)).

## Alternatives considered

- **Also Catalan**: proposed and discarded by the owner for the first release.

## Consequences

- Store listings (Google Play and F-Droid) also need these six languages.
- Every new string needs six translations before release.
