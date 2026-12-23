---
name: decisions
description: Record, extend, supersede and consult the project's decision log in docs/decisions/ (one immutable Markdown file per decision plus an index table). Use this skill whenever the user takes or confirms a decision about the project — technology, architecture, domain rules, UI behaviour, languages, licensing, distribution, process — even if they don't say "record it" (phrases like "usaremos X", "vamos con", "decidido", "bien, entonces…", answers to design questions). Also use it before proposing something that may contradict an earlier choice, when the user asks why something was decided, or when a previous decision changes or is reversed.
---

# Decision log

The project keeps an append-only log of the decisions taken, so that anyone (human or agent) can see what is in force today, why it was chosen, and how it evolved. The log lives in `docs/decisions/`:

```
docs/decisions/
├── index.md          table of the decisions currently in force
└── data/
    ├── 0001-record-decisions.md
    ├── 0002-english-for-code.md
    └── ...
```

Write the decision files and the index in **English**, like the code.

## When to use it

- **Recording**: the user takes or confirms a decision in the conversation. One decision per file: if the user settles five things at once, write five files, so each can later be extended or superseded on its own.
- **Consulting**: before proposing a design, read `docs/decisions/index.md` and the relevant files. If your proposal contradicts a decision in force, say so explicitly and propose superseding or extending it instead of silently ignoring it.
- **Changing**: a decision in force changes. See "Changing a decision" below.

Only record what the user has actually decided or confirmed. Your own suggestions are not decisions until the user accepts them; if something is still open, mention it to the user instead of recording it.

## Creating a decision

1. **Number**: take the highest number in `docs/decisions/data/` and add one. Numbers have four digits (`0001`, `0002`…) and are never reused, not even for superseded decisions.
2. **File name**: `data/NNNN-short-kebab-title.md`, e.g. `data/0005-compute-voicings.md`.
3. **Content**: copy [assets/decision-template.md](assets/decision-template.md) and fill it in. Leave the optional sections out if they have nothing useful.
4. **Area**: reuse an area that already appears in the index whenever one fits, so the index can be grouped and filtered. Current areas: Process, Architecture, Domain, UI, Audio, Localization, Security, Distribution, Licensing. Add a new area only when none fits.
5. **Index**: add a row to `docs/decisions/index.md`, keeping the table sorted by number. The Nº cell is a link to the file:

   ```markdown
   | [0005](data/0005-compute-voicings.md) | Chord voicings are computed from tuning and chord formula, not stored | Domain |
   ```

   The description is one line that states the decision itself (what was chosen), not the topic.

### The header

Every file starts with the title and a header table. Every relation is a link to the other file, or `—` when empty:

```markdown
# 0007. Supported instruments

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | [0005](0005-compute-voicings.md) |
| Extended by | — |
```

- **Status**: `Accepted` (in force) or `Superseded` (no longer in force). An extended decision is still `Accepted`.
- **Supersedes / Superseded by**: the newer decision replaces the older one entirely.
- **Extends / Extended by**: the newer decision adds to or adjusts part of the older one, which stays in force.

Relations go both ways: when you write "Extends 0005" in the new file, also add the new file to "Extended by" in 0005 (and likewise for supersedes).

### The sections

| Section | Required | What goes in it |
|---|---|---|
| Context | yes | The problem or need, the forces and constraints at play, and the criteria used to decide. Enough for someone who wasn't in the conversation. |
| Decision | yes | What was decided, stated affirmatively ("We use…", "The app shows…"). Concrete enough to act on. |
| Rationale | optional | Why the chosen option was preferred: the reasons that made it win, so a later change can check whether they still hold ([0049](../../../docs/decisions/data/0049-rules-in-area-skills.md)). Leave it out when Context and Decision make it obvious. Why each other option lost goes in Alternatives considered. |
| Alternatives considered | if there were any | Each option weighed and why it was not chosen. Prevents re-opening the same discussion later. |
| Consequences | yes | What becomes easier and harder, risks, and follow-up work this decision creates. |
| Open questions | optional | Details deliberately left for later, so nobody mistakes them for decided. |
| References | optional | Links to specs, docs, issues or other material. |

## Immutability

A decision file that has been **committed** cannot be edited, except for the header fields that record what happened later: **Status**, **Superseded by** and **Extended by**. Everything else (title, date, area, the back-links Supersedes / Extends, and every section) is frozen. This keeps the record honest: the reasoning stays as it was when the decision was taken, and later changes are visible as new decisions.

Check whether a file is committed before touching it:

```sh
git log -1 --format=%h -- docs/decisions/data/NNNN-title.md
```

Empty output (or no git repository yet) means it was never committed and can still be edited freely. Any output means it is frozen.

`index.md` is not a decision and can always be edited.

## Changing a decision

**Small change** (a detail, an addition, a correction): create a new decision that **extends** the original. In its Context, say what it adjusts; in its Decision, state the new rule completely enough to be understood alongside the original. Then add it to "Extended by" in the original. Both stay in the index.

**Reversal or replacement** (the original no longer holds): create a new decision that **supersedes** the original. Then, in the original's header, set Status to `Superseded` and add the new file to "Superseded by", and **remove the original's row from the index**, since the index lists only decisions in force. Its file stays in `data/` forever.

If a new decision both replaces one decision and adjusts another, fill in both relations.

**Consolidate instead of extending twice** ([0049](../../../docs/decisions/data/0049-rules-in-area-skills.md)): a decision receives at most one extension. When it would receive a second, write one new decision that restates everything still in force on the topic and **supersedes** the original and its extension, so a reader never needs more than two files. Decisions that already have several extensions are consolidated the next time they change.

## Rules in skills and commits

- A decision that sets a rule an area must always follow is also written, as a short rule with a link to the decision, in that area's skill in `.claude/skills/` (the table in `AGENTS.md` lists them). If no skill covers the area, create one and add it to that table. When a decision is superseded or extended, update the skills that link it.
- Commit a decision in the same commit as the code that applies it, when there is code.

## Checklist before finishing

- One file per decision, numbered consecutively, written in English.
- Header complete; every relation is a link and is mirrored in the other file.
- Index updated: new decisions added, superseded ones removed, sorted by number.
- No committed file modified outside the three mutable header fields.
- Rules that the decision sets are in the area's skill, and no decision has more than one extension.
- Tell the user which decisions you recorded (number and one-line summary) and which points remain open.
