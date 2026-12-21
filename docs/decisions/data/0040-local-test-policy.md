# 0040. Local tests run in proportion to the accumulated size of the tasks

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

The quality gate of [0033](0033-strict-quality-tooling.md) is thorough and therefore slow. Running all of it after every change wastes time on trivial edits; running nothing locally lets bugs reach CI ([0034](0034-ci-github-actions.md)). A series of small changes can add up to as much risk as one large change.

## Decision

- After finishing a task and before committing, the tests to run depend on the task's size:

  | Size | Points | Criterion |
  |---|---|---|
  | none | 0 | Only documentation or configuration outside the code |
  | small | 1 | One module, up to ~100 lines, no public API change; constants inside Kotlin code count as code |
  | medium | 3 | 2–3 modules, up to ~400 lines, or a public API change in a `domain` or `core` module |
  | large | 6 | More than 3 modules, more than 400 lines, or any change to the build or to quality-tool configuration |

- Sizes **accumulate** across tasks until a full run passes. The level is set by the accumulated points:
  - none: no tests;
  - 1–2 points: the affected tests before committing;
  - 3–5 points: the affected tests after the task, and all tests before committing;
  - 6 or more: all tests after the task.
- **Affected tests** are those of the changed modules and of every module that depends on them (`./gradlew <module>:buildDependents`). **All tests** is `./gradlew check`.
- Failures are fixed and the same level is run again. Nothing is committed with failing tests, and no test or rule is disabled to make a run pass.
- Agents apply this policy through the `tests` skill (`.claude/skills/tests/`), whose script measures changes and keeps the accumulated total in an untracked local ledger.

## Consequences

- Trivial changes stay fast; risk that builds up over several tasks still triggers a full run.
- The size thresholds are estimates and may need tuning once the codebase exists.
- CI still runs everything on every pull request, so this policy never replaces it.
