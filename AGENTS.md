# AGENTS.md

Guidance for AI agents and contributors working on **Acordes**, a mobile app that shows chord diagrams for string instruments. Its features are summarised in [README.md](README.md), and the decisions behind them are recorded in [docs/decisions](docs/decisions/index.md).

## Language

- **All application code is written in English**: identifiers (packages, classes, functions, variables), comments, KDoc, log messages, test names and commit messages.
- Text shown to users is never hard-coded: it goes in the localization resources and is translated into each supported language.
- Project documentation, including decision records, is also written in English.

## Decisions

Decisions taken about the project are recorded in [docs/decisions/](docs/decisions/index.md):

- Read [docs/decisions/index.md](docs/decisions/index.md) before proposing designs or making structural changes, and follow the decisions in force.
- When a decision is taken or changed, record it as described in [.claude/skills/decisions/SKILL.md](.claude/skills/decisions/SKILL.md).
- A decision file that has been committed must not be edited, except for its Status, Superseded by and Extended by header fields. Changes are made with a new decision that extends or supersedes it.

## Testing before committing

After finishing a task and before committing, run the tests that the task's accumulated size requires, as described in [.claude/skills/tests/SKILL.md](.claude/skills/tests/SKILL.md) ([decision 0040](docs/decisions/data/0040-local-test-policy.md)). Never commit with failing tests, and never disable a test or a quality rule to make a run pass.
