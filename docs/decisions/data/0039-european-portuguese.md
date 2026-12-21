# 0039. Portuguese means European Portuguese (pt-PT)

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

[0013](0013-ui-languages.md) includes Portuguese without choosing a variant. European and Brazilian Portuguese differ in vocabulary and spelling, and stores and Android treat them as separate locales.

## Decision

- The Portuguese translation of the app, store listings and privacy policy is **European Portuguese (`pt-PT`)**.
- Brazilian devices fall back to it, as Android does for any `pt` locale without its own resources.

## Alternatives considered

- **Brazilian Portuguese (pt-BR)**: much larger audience, but the owner chose the European variant.

## Consequences

- Brazilian users see European Portuguese; a `pt-BR` translation can be added later as a seventh language.
