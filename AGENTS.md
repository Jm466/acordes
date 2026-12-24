# AGENTS.md

Guidance for AI agents and contributors working on **Acordes**, a mobile app that shows chord diagrams for string instruments. Its features are summarised in [README.md](README.md), and the decisions behind them are recorded in [docs/decisions](docs/decisions/index.md).

## Skills

The rules of each area live in a skill ([decision 0049](docs/decisions/data/0049-rules-in-area-skills.md)). Before a task that touches an area below, read its `SKILL.md`.

| Skill | Load when |
|---|---|
| [decisions](.claude/skills/decisions/SKILL.md) | Starting any task, or when the user takes, confirms or changes a decision |
| [architecture](.claude/skills/architecture/SKILL.md) | Adding or moving code: capabilities, modules, packages, entities, use cases, ports, adapters, screens |
| [gradle-build](.claude/skills/gradle-build/SKILL.md) | Adding a module or a dependency, or changing Gradle, the quality tools or the CI |
| [voicings](.claude/skills/voicings/SKILL.md) | Changing how voicings are generated, fingered, ranked or filtered, or adding usual shapes |
| [chords-and-notation](.claude/skills/chords-and-notation/SKILL.md) | Changing chord types, root spelling, chord identification, note and chord names, chord symbols, the chord search or favorite chords |
| [screens](.claude/skills/screens/SKILL.md) | Adding or changing a screen, a section, a setting, the first-launch setup or the navigation |
| [localized-texts](.claude/skills/localized-texts/SKILL.md) | Writing any text the user can see or hear |
| [writing-tests](.claude/skills/writing-tests/SKILL.md) | Adding a feature, fixing a bug, adding a port or writing tests |
| [tests](.claude/skills/tests/SKILL.md) | Finishing a task, and before every commit, to decide which tests to run |
| [signing-and-secrets](.claude/skills/signing-and-secrets/SKILL.md) | Touching release signing, keystores, CI secrets or any private value |
| [git-commit](.claude/skills/git-commit/SKILL.md) | Creating a commit or writing a commit message or pull request description |
| [git-compact](.claude/skills/git-compact/SKILL.md) | Compacting, squashing or joining local commits |

When a task adds or changes a technology, library, tool, setting or command, update the skill that covers it, or create a new skill in `.claude/skills/` and add it to this table. A change that no skill describes is not finished.

## Language

- **All application code is written in English**: identifiers (packages, classes, functions, variables), comments, KDoc, log messages, test names and commit messages.
- Text shown to users is never hard-coded: it goes in the localization resources and is translated into each supported language.
- Project documentation, including decision records, is also written in English.

## Decisions

Decisions taken about the project are recorded in [docs/decisions/](docs/decisions/index.md):

- Read [docs/decisions/index.md](docs/decisions/index.md) before proposing designs or making structural changes, and follow the decisions in force.
- When a decision is taken or changed, record it as described in [.claude/skills/decisions/SKILL.md](.claude/skills/decisions/SKILL.md).
- A decision file that has been committed must not be edited, except for its Status, Superseded by and Extended by header fields. Changes are made with a new decision that extends or supersedes it.

## Before implementing a task

These steps follow [decision 0047](docs/decisions/data/0047-confirm-before-implementing.md):

- When the user asks for a new task unrelated to the uncommitted changes in the worktree, first ask whether to commit those changes.
- Read the decisions index and apply the decisions of the areas the task touches.
- Ask the user every question you have about the task before implementing it.
- Then present what you understood and what you assumed, and wait for the user to confirm before writing code.

## Writing code

- Write correct, simple and readable code. When brevity and readability conflict, choose readability.
- Break long expressions, chains of calls and nested calls into intermediate variables or small functions with descriptive names.
- Do not declare a variable only to use it in the next line, unless that line would otherwise be too long.
- Comment only what is not obvious: why something is done, a workaround, or a non-intuitive constraint.

## Build, quality tools and dependencies

- Every warning is an error, and the build enforces formatting, static analysis, architecture and coverage ([decision 0033](docs/decisions/data/0033-strict-quality-tooling.md)). Fix the cause of a violation; ask before silencing one or adding an exception to a tool's configuration.
- Ask before adding a dependency, a Gradle plugin or a tool, and before changing the build settings.

## Tools of the agent

- To change files, use the file editing and writing tools, not stream editors, redirections or inline scripts. They keep the encoding, the accents and the line endings, and they fail instead of changing the wrong text.
- Before using a library, framework or tool in a way the project does not already use it, look up its current documentation.
- Run independent steps at the same time, such as several searches or reads.
- Delegate to another agent only work that is large and independent, such as a search across many modules. Do not delegate what a few tool calls solve.

## Testing before committing

After finishing a task and before committing, run the tests that the task's accumulated size requires, as described in [.claude/skills/tests/SKILL.md](.claude/skills/tests/SKILL.md) ([decision 0040](docs/decisions/data/0040-local-test-policy.md)). Never commit with failing tests, and never disable a test or a quality rule to make a run pass.

## Commits

Commits follow the [git-commit](.claude/skills/git-commit/SKILL.md) skill: Conventional Commits ([0020](docs/decisions/data/0020-conventional-commits.md)) and no AI attribution of any kind ([0048](docs/decisions/data/0048-no-ai-attribution-in-commits.md)).
