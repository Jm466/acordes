# 0048. Commits carry no AI attribution

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | [0020](0020-conventional-commits.md) |
| Extended by | — |

## Context

[0020](0020-conventional-commits.md) fixes the commit format but says nothing about attribution. Coding agents add lines such as `Co-Authored-By: Claude …` or `Generated with …` to their commits by default. The owner's .NET project template forbids them.

## Decision

- No commit message states or hints that an agent or AI made it: no agent `Co-Authored-By` trailer, no `Generated with` line, no mention of any assistant or tool.
- The same applies to pull request descriptions.

## Alternatives considered

- **Keep the agent's `Co-Authored-By` trailer**: discarded by the owner.

## Consequences

- The history reads the same whoever wrote the change; the owner is responsible for every commit.
- Agents must override their default attribution; the `git-commit` skill states it.
