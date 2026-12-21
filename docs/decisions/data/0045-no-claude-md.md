# 0045. AGENTS.md is the only agent instructions file; there is no CLAUDE.md

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | [0002](0002-english-for-code.md) |
| Extended by | — |

## Context

[0002](0002-english-for-code.md) states the language rule in `AGENTS.md`, imported by a `CLAUDE.md` whose only content was `@AGENTS.md`. `AGENTS.md` is the common convention read by coding agents; keeping a second file that only points to it adds clutter and risks the two diverging.

## Decision

- `AGENTS.md` at the repository root is the **only** instructions file for agents.
- There is **no `CLAUDE.md`**; agents must not create one to duplicate or import `AGENTS.md`.

## Consequences

- Project rules live in a single place.
- Claude Code must load `AGENTS.md` by itself. If a Claude Code version does not, the rules are not loaded automatically at the start of a session, and this decision should be revisited.
