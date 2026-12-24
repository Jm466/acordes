---
name: gradle-build
description: Change the Gradle build, its quality tools and the CI of Acordes — convention plugins, version catalog, dependency checksums, tool exceptions and GitHub Actions. Use this skill when adding a module, a dependency or a plugin, updating a version, changing a quality rule or the CI, or when the build fails on dependency verification.
---

# Build

Ask the user before adding a dependency, a plugin, a tool or an exception to a rule, and before changing the build settings ([0047](../../../docs/decisions/data/0047-confirm-before-implementing.md)).

## Where things are

| Path | Contains |
|---|---|
| `gradle/libs.versions.toml` | Every version and dependency |
| `build-logic/` | Convention plugins: `acordes.pure` for `domain` and `core`, `acordes.app` for `:modules:app`, `acordes.quality` (applied by both) and `acordes.root` |
| `config/` | detekt and Android Lint configuration, and the git hooks |
| `gradle.properties` | The app version, from which `versionCode` is derived ([0036](../../../docs/decisions/data/0036-semantic-versioning.md)) |
| `gradle/verification-metadata.xml` | Checksum of every dependency ([0014](../../../docs/decisions/data/0014-offline-no-permissions.md)) |
| `.github/workflows/ci.yml` | The CI ([0055](../../../docs/decisions/data/0055-ci-on-push-to-main.md)) |

## Rules

- A module's build script only applies a convention plugin and declares dependencies. Shared configuration goes in `build-logic/`.
- Versions are pinned, never dynamic. Upgrade Gradle, Kotlin, AGP and detekt together, to a row of detekt's compatibility table. ktlint stays on 1.x until Spotless supports 2.x.
- `compileSdk` follows what the libraries require; `targetSdk`, what Google Play requires ([0019](../../../docs/decisions/data/0019-min-sdk-24.md)).
- There are no baselines ([0033](../../../docs/decisions/data/0033-strict-quality-tooling.md)). An exception the user has approved goes in the tool's configuration, with a comment explaining why.
- CI launches the app on emulators ([0057](../../../docs/decisions/data/0057-launch-on-emulators-in-ci.md)) and downloads from a mirror of Maven Central ([0058](../../../docs/decisions/data/0058-maven-central-mirror-in-ci.md)). The mirror is never configured in the build itself.
- Actions are pinned to a commit hash, with the version in a comment.

## Adding a module

1. Add it to `settings.gradle.kts`.
2. Create its `build.gradle.kts` with the SPDX header, `id("acordes.pure")` and its dependencies.
3. There is no convention plugin for `adapters` yet: create it with the first module that needs it.

## Changing dependencies

1. Change `gradle/libs.versions.toml`.
2. Update the checksums with an empty Gradle home, because files that are already cached are left out:

   ```sh
   GRADLE_USER_HOME=$(mktemp -d) ./gradlew --write-verification-metadata sha256 check :modules:app:assembleDebug :modules:app:assembleRelease
   ```

3. When AGP changes, add by hand the checksums of the `osx` and `windows` files of `aapt2`: Gradle only writes those of the system it runs on.
4. Review the diff: only the dependencies that changed should appear.

If Maven Central answers 429 on a shared address, copy `.github/gradle/central-mirror.init.gradle.kts` to `~/.gradle/init.d/`.

## Commands

| Command | Does |
|---|---|
| `./gradlew check` | Every test and quality check |
| `./gradlew spotlessApply` | Fixes the formatting |
| `./gradlew installGitHooks` | Runs the formatting check and detekt before each commit |

A change to the build is always **large** for the `tests` skill. List the files changed, and the dependencies and exceptions added.
