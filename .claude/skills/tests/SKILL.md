---
name: tests
description: Decide which tests to run locally after finishing a task and before committing, based on the size of the task and of the tasks accumulated since the last full test run. Use this skill every time you finish a task that changed files in this repository and before every commit — even if the user only says "commit", "listo", "haz el commit", "siguiente tarea" or doesn't mention tests at all — and whenever the user asks which tests to run or whether tests are needed.
---

# Local test policy

Running every test after every change is slow; running none lets bugs reach CI. This policy runs tests in proportion to how much has changed, and makes small changes add up so that a series of small tasks eventually triggers a full run. CI still runs everything on every push to `main` ([decision 0055](../../../docs/decisions/data/0055-ci-on-push-to-main.md)); this policy is about catching problems before they get there.

The helper script `scripts/test_ledger.py` (in this skill's folder) measures the changes and keeps the running total. Run it from the repository root:

```sh
python3 .claude/skills/tests/scripts/test_ledger.py <command>
```

## JDK

Gradle must run with the JDK in `.tools/jdk` (and the Android SDK in `.tools/android-sdk`), not with the system's. `scripts/dev-env.sh` points the shell at them. The agent's shell state does not persist between commands, so source it in the same command as every `./gradlew` call:

```sh
source scripts/dev-env.sh && ./gradlew check
```

If it warns that the JDK is not installed, run `scripts/install-dev-environment.sh` first.

## Workflow

Follow these steps once the task's work is done, before committing:

1. **Measure** the task's changes:

   ```sh
   python3 .claude/skills/tests/scripts/test_ledger.py measure
   ```

   It compares the working tree with `HEAD` (pass `--base REF` if the task started at another commit) and suggests a size. Check the suggestion against the size table below; only you can tell whether a public API changed, and unclassified files need your judgment.

2. **Record** the task with its final size and the modules it touched:

   ```sh
   python3 .claude/skills/tests/scripts/test_ledger.py add small "voicings: tweak barre detection" -m :modules:voicings:domain
   ```

   The script adds the task's points to those accumulated since the last full run and prints the **level** to apply, with the exact commands.

3. **Run** the tests the level requires (see "Levels").

4. **If anything fails**, fix it and run the same level again. The fix is part of the same task: do not record it again. Never commit with failing tests, and never disable, skip or delete a test, or loosen a quality rule, to make the run pass. If a test itself is wrong, say so to the user and fix it as a deliberate change.

5. **Reset** the ledger whenever `./gradlew check` has passed in full:

   ```sh
   python3 .claude/skills/tests/scripts/test_ledger.py reset
   ```

6. **Commit**, following Conventional Commits ([0020](../../../docs/decisions/data/0020-conventional-commits.md)).

Tell the user the size you assigned, the accumulated level, and which tests ran with their result.

## Task size

| Size | Points | Criterion |
|---|---|---|
| none | 0 | Only documentation (`*.md`, decision records, `fastlane/` listings) or configuration outside the code (CI workflows in `.github/`, agent files in `.claude/`) |
| small | 1 | One module, up to about 100 changed lines, and no change to its public API. Changing the value of a constant or parameter inside Kotlin code is at least small, because it can change behaviour (e.g. the default fret span changes which voicings are generated) |
| medium | 3 | 2–3 modules, or up to about 400 lines, or a change to the public API of a `domain` or `core` module |
| large | 6 | More than 3 modules, or more than 400 lines, or **any change to the build**: Gradle scripts (including a module's own `build.gradle.kts`), the version catalog, dependencies, `build-logic/`, compiler options, or the configuration of quality tools (`config/`, `.editorconfig`) |

When criteria point to different sizes, take the largest. Translation resources inside a module count as code of that module.

## Levels

The level comes from the points **accumulated** since the last full run, including the task just recorded:

| Accumulated points | Level | What to run |
|---|---|---|
| — (task size none) | none | Nothing. A task of size none adds nothing and runs nothing, whatever the total. |
| 1–2 | small | The **affected tests** before committing. |
| 3–5 | medium | The **affected tests** as soon as the task is done, then **all tests** before committing. |
| 6 or more | large | **All tests** as soon as the task is done. |

So three small tasks add up to a medium one, and two medium ones to a large one. Because medium and large end with a full run, the ledger resets after them.

### Affected tests

The affected tests are those of every module the task changed **plus every module that depends on them**: a change to `:modules:music:domain` affects nearly the whole app, and that is intended. Gradle computes the dependents with `buildDependents`, which builds and checks (unit tests, Android Lint) the module and all modules that depend on it:

```sh
source scripts/dev-env.sh && ./gradlew :modules:voicings:domain:buildDependents :modules:voicings:core:buildDependents
```

Module paths follow the structure of [0004](../../../docs/decisions/data/0004-hexagonal-screaming-architecture.md) and [0059](../../../docs/decisions/data/0059-app-code-under-modules.md): `modules/<capability>/<layer>/` is the module `:modules:<capability>:<layer>`, and `modules/app/` is `:modules:app`.

### All tests

```sh
source scripts/dev-env.sh && ./gradlew check
```

This is the complete quality gate of [0033](../../../docs/decisions/data/0033-strict-quality-tooling.md): every unit test, Android Lint, Konsist, Kover thresholds and Roborazzi screenshots. Formatting and detekt also run in the pre-commit hook on every commit, at any level.

## Keeping the ledger

The ledger is `.claude/test-ledger.json`. It is local and ignored by git, because it describes this working copy rather than the project. If it is missing, the total starts from zero. `status` shows what has accumulated:

```sh
python3 .claude/skills/tests/scripts/test_ledger.py status
```

If the user runs `./gradlew check` themselves and it passes, reset the ledger too.
