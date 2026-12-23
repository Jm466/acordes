# 0049. Area rules live in skills; decisions may state a rationale, travel with their code and are consolidated after one extension

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | [0001](0001-record-decisions.md) |
| Extended by | — |

## Context

Decisions explain why something was chosen, but an agent working on an area needs the resulting rules in one short place, not spread over many decision files. Some decisions have also gathered several extensions (e.g. [0013](0013-ui-languages.md)), so understanding a topic means reading three files or more. The owner's .NET project template solves both, and its practice was adopted here. Finally, the sections of [0001](0001-record-decisions.md) have no place for the reasons that made the chosen option win, which end up scattered between Context and Alternatives considered.

## Decision

- The rules of each area of work (architecture, localized texts, tests, commits…) live in a skill in `.claude/skills/`. `AGENTS.md` has a table listing every skill and when to load it.
- A decision that sets a rule an area must always follow is also written, as a short rule with a link to the decision, in that area's skill. The skill holds the rule; the decision holds why and its history.
- When a task adds or changes a technology, library, tool, setting or command, it updates the skill that covers it, or creates one and adds it to `AGENTS.md`. A change that no skill describes is not finished.
- A decision may have an optional **Rationale** section, after Decision, that explains why the chosen option was preferred. Context keeps the problem and its constraints; Alternatives considered keeps why each other option lost.
- A decision is committed in the same commit as the code that applies it, when there is code.
- A decision receives at most one extension. When it would receive a second, a new decision restates everything still in force on the topic and supersedes the original and its extension, so a reader never needs more than two files. Decisions extended more than once before this one are consolidated the next time they change.

## Consequences

- Agents load only the rules of the areas a task touches.
- Every rule exists twice (decision and skill) and both must be kept in step.
- Consolidation produces longer decisions but a shorter path to the current state.
- The reasons behind a choice have a fixed place, so a later change can check whether they still hold.
