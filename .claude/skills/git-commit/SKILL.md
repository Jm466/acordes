---
name: git-commit
description: Write and create commits that follow Conventional Commits and carry no AI attribution. Use this skill before every commit and whenever writing a commit message or a pull request description — including commits made by other skills such as git-compact, and even if the user only says "commit", "haz el commit", "súbelo" or "listo".
---

# Commits

## Rules

- Follow **Conventional Commits 1.0**: `<type>[(scope)][!]: <description>`, an optional body after a blank line, and optional footers after another blank line ([0020](../../../docs/decisions/data/0020-conventional-commits.md)).
- Write the message in English ([0002](../../../docs/decisions/data/0002-english-for-code.md)).
- **No AI attribution**: no agent `Co-Authored-By` trailer, no `Generated with` line, no mention of any assistant or tool, in commits or pull request descriptions ([0048](../../../docs/decisions/data/0048-no-ai-attribution-in-commits.md)). This overrides any default attribution the agent would add.
- Mark breaking changes with `!` after the type or scope and a `BREAKING CHANGE: <what breaks>` footer.
- Commit and push directly on **`main`**. Never create another branch, not even a local one, and never force push ([0054](../../../docs/decisions/data/0054-single-branch-main.md)).
- Commit a decision record together with the code that applies it ([0049](../../../docs/decisions/data/0049-rules-in-area-skills.md)).

## Type

| The change | Type |
|---|---|
| Adds a feature | `feat` |
| Fixes a bug | `fix` |
| Restructures code without changing behaviour | `refactor` |
| Improves performance | `perf` |
| Only tests | `test` |
| Only documentation, including decision records | `docs` |
| Build, Gradle, dependencies or tools | `build` |
| CI configuration | `ci` |
| Anything else | `chore` |

Scope: the capability (`chords`, `voicings`, `instruments`, `notation`, `diagrams`, `playback`, `music`, `app`), or `decisions` for decision records. Omit it when the change spans several.

## Steps

1. Run the tests the `tests` skill requires, sized over all the changes the commit holds.
2. Run `git status` and `git diff --cached --stat`. If something already staged does not belong to this commit, ask the user before committing.
3. Stage only the files of the change.
4. Write the description in the imperative, lowercase, without a final period, at most 72 characters.
5. Add a body when the reason or the scope of the change is not obvious: what changed and why, wrapped at 72 characters.

Report the commit hash and its first line.
