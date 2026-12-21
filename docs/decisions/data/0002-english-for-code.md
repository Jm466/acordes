# 0002. Code, comments and project documentation are written in English

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0045](0045-no-claude-md.md) |

## Context

The app is GPL-licensed, distributed on F-Droid and Google Play, and translated into several languages. Contributors may come from any country. The owner discusses the project in Spanish, but the codebase needs a single shared language.

## Decision

- All application code is written in English: identifiers, comments, KDoc, log messages, test names and commit messages.
- Project documentation, including decision records, is written in English.
- Text shown to users is never hard-coded; it lives in localization resources.
- The rule is stated in `AGENTS.md` at the repository root (imported by `CLAUDE.md`).

## Consequences

- The code is accessible to any contributor and consistent with the Kotlin and Android ecosystems.
- Domain terms specific to Spanish instruments keep their names (laúd, bandurria) as proper names inside English text.
