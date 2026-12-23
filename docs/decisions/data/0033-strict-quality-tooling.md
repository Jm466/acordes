# 0033. Strictest available linting, formatting and quality checks

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0054](0054-single-branch-main.md) |

## Context

The owner wants the strictest linting, formatting and coding-style tools available to guarantee the quality of the app. Much of the code will be written by AI agents, so automatic checks are the main safeguard.

## Decision

All of the following run locally and in CI, with no baseline: every violation fails the build.

| Area | Tool | Configuration |
|---|---|---|
| Formatting | **Spotless** running **ktlint** | `ktlint_official` code style, experimental rules enabled, Compose rules (`io.nlopez.compose.rules`); also SPDX license headers ([0016](0016-gpl-3-license.md)) and formatting of `.kts`, Markdown and YAML |
| Static analysis | **detekt** | `allRules = true`, `buildUponDefaultConfig`, `maxIssues: 0`, `warningsAsErrors: true`, type resolution, Compose rules plugin |
| Compiler | Kotlin | `allWarningsAsErrors`, `explicitApi()` strict, `-Wextra`, `-progressive`, unused return value checker when available |
| Android | **Android Lint** | `warningsAsErrors`, `abortOnError`, `checkAllWarnings`, `checkDependencies`, no baseline |
| Architecture | **Konsist** | Tests enforcing naming and package conventions of [0004](0004-hexagonal-screaming-architecture.md) |
| Dependencies | **Dependency Analysis Gradle Plugin** | `failOnAny()` |
| Licenses | **Licensee** | Allow only GPLv3-compatible licenses |
| Coverage | **Kover** | Verified thresholds: 100 % for `domain` and `core` modules, high threshold elsewhere |
| Visual regressions | **Roborazzi** | Screenshot tests of diagrams and screens |
| Commits | Pre-commit hook and CI check | Formatting and detekt before each commit; Conventional Commits ([0020](0020-conventional-commits.md)) validated in CI |
| Merging | GitHub branch protection | All checks required before merging |

- Exceptions to a rule (e.g. Compose's PascalCase function names, musical constants that would trigger `MagicNumber`) are allowed only in the tool's configuration, each with a comment explaining why.

## Alternatives considered

- **ktfmt instead of ktlint**: deterministic but less configurable and with fewer checks.
- **Slack's compose-lints**: overlaps with the Compose rules for detekt and ktlint.
- **Mutation testing (Pitest)**: the strictest test-quality check, but slow and with limited Kotlin support; left out for now.
- **SonarQube Cloud or Qodana**: free for public projects, but adds an external service.

## Consequences

- High and uniform code quality, enforced automatically regardless of who writes the code.
- The first setup takes effort, and some rules will need documented exceptions.
- Builds and CI take longer.
