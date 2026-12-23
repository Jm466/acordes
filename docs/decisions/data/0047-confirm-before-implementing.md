# 0047. Agents confirm their understanding of a task before implementing it

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Most of the code will be written by AI agents ([0033](0033-strict-quality-tooling.md)). An agent that starts coding on a misunderstanding wastes the work and the review. The owner's .NET project template already applies a workflow that prevents this, and it was adopted here.

## Decision

Before implementing a task, an agent:

- asks whether to commit the uncommitted changes in the worktree when the new task is unrelated to them;
- reads the decisions index and applies the decisions of the areas the task touches;
- asks every question it has about the task;
- presents what it understood and what it assumed, and waits for the owner's confirmation before writing code.

It also asks before adding a dependency, changing the build settings or silencing a warning or quality rule.

## Consequences

- Misunderstandings surface before any code is written.
- Every task needs one extra exchange with the owner, even small ones.
