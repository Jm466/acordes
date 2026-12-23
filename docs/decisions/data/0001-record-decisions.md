# 0001. Record decisions as immutable records in docs/decisions

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0049](0049-rules-in-area-skills.md) |

## Context

The project is starting and many choices about technology, architecture and product are being made in conversations between the owner and AI agents. Without a written record, the reasons get lost, agents may contradict earlier choices, and it becomes unclear which choices are still in force.

## Decision

- Every decision is recorded as one Markdown file in `docs/decisions/data/`, named `NNNN-short-kebab-title.md` with a four-digit consecutive number.
- `docs/decisions/index.md` is a table with the columns Nº, Description and Area, listing only the decisions in force. The Nº cell links to the decision file.
- Each file starts with a header showing its status (Accepted or Superseded) and its relations: Supersedes, Superseded by, Extends, Extended by.
- Each file has the sections Context, Decision, Alternatives considered, Consequences, and optionally Open questions and References.
- Once committed, a decision file is immutable except for the header fields Status, Superseded by and Extended by. Small changes are recorded as a new decision that extends the original; reversals as a new decision that supersedes it.
- Decision records are written in English.
- Agents follow the `decisions` skill in `.claude/skills/decisions/` to record and consult decisions.

## Alternatives considered

- **Fully immutable files, with status and back-links only in the index**: rejected because the owner wants each file to show whether it is in force and what replaced or extended it.
- **A single document with all decisions**: rejected because it cannot express individual status or relations, and editing it rewrites history.

## Consequences

- Anyone can see what is in force (index) and how it evolved (relations between files).
- Changing a decision requires a new file, which costs a little more effort but keeps the reasoning of each moment intact.
- Back-links must be kept in sync by hand when a decision is extended or superseded.
