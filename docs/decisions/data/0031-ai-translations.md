# 0031. Translations are produced entirely with AI

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Localization |
| Supersedes | — |
| Superseded by | — |
| Extends | [0013](0013-ui-languages.md) |
| Extended by | — |

## Context

[0013](0013-ui-languages.md) set six UI languages and left open how translations are managed. Platforms such as Weblate rely on volunteer translators.

## Decision

- All translations (UI strings, spoken diagram descriptions and store listings) are **produced with AI**.
- No translation platform (Weblate or similar) is used.
- English is the source language; the other five are generated from it whenever strings are added or changed.

## Consequences

- Translations can be kept complete at every release with no waiting for volunteers.
- Music terminology differs by language (chord names, "barre", "capo", German note names); the prompts or a glossary must fix these terms so they are consistent.
- Nobody reviews the translations as a native speaker unless users report issues.
