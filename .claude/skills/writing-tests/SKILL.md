---
name: writing-tests
description: Write unit, architecture and screenshot tests for Acordes — where they go, how they are named and what they may depend on. Use this skill when adding a feature, fixing a bug, adding a port, or writing or changing tests. (To decide which tests to run before committing, use the tests skill instead.)
---

# Writing tests

## Rules

- Tests of a module live in the same module, in `src/commonTest` for `domain` and `core` (pure Kotlin), in `src/androidHostTest` for `adapters` and in `src/test` for `:modules:app`, with packages that mirror the code under test.
- Name test classes `<ClassUnderTest>Test` and test functions with a sentence in backticks stating the scenario and the expected result: ``fun `finds no voicing when the span exceeds the maximum`()`` ([0050](../../../docs/decisions/data/0050-test-names-in-backticks.md)).
- Tests never depend on external systems: no network, no real DataStore file, no audio device.
- A new feature brings its tests; a bug fix brings the test that would have caught it.
- `domain` and `core` keep 100 % coverage, checked by Kover; other modules a high threshold ([0033](../../../docs/decisions/data/0033-strict-quality-tooling.md)).
- Test doubles are **hand-written fakes**, never a mocking library ([0053](../../../docs/decisions/data/0053-hand-written-fakes.md)). Every new outbound port comes with `Fake<Port>`, a simple working implementation (e.g. an in-memory map), in the test source set of the module that defines the port.
- Test results, not calls. When a call leaves no other observable result, the fake records it in a list the test reads.
- If a fake is needed by another module's tests, ask the user where to put it (open question of 0053).
- A driven adapter is tested with a fake of its technology named `Fake<Technology>`, such as `FakePreferencesDataStore`, an in-memory `DataStore<Preferences>`.
- `domain` and `core` tests run suspend functions with a `runSuspending` helper in their test source set, since they have no coroutines library; `adapters` and app tests use `runBlocking`.

## Test kind

| Code under test | Test kind |
|---|---|
| Domain type or service | Unit test in `commonTest` |
| Use case | Unit test in `commonTest`, with fakes of its ports |
| Module dependencies, package and naming rules | Konsist architecture test |
| Chord diagram or screen appearance | Roborazzi screenshot test |
| Screen behaviour (taps, dialogs, navigation) | Compose UI test with `androidx.compose.ui.test.junit4.v2.createComposeRule`, on Robolectric |
| `MainActivity` and the wiring | `runAndroidComposeUiTest<MainActivity>` with `@Config(application = InMemoryAcordesApplication::class)`, which keeps the settings in memory |
| Driven adapter (DataStore, audio) | Test through its port interface, with the external system replaced |

## Screenshot tests

- They run on the JVM with Robolectric, without an emulator: `@RunWith(RobolectricTestRunner::class)` and `@GraphicsMode(GraphicsMode.Mode.NATIVE)`.
- Use `@Config(sdk = [26])` or later: below API 26 Robolectric draws a blank image.
- Capture a composable with `composeRule.onRoot().captureRoboImage(path)`. When a dialog is open it is a window of its own: capture the whole screen with `captureScreenRoboImage(path)`.
- The images live in `src/test/screenshots/` in `:modules:app` and in `src/androidHostTest/screenshots/` in `adapters`, and are versioned. `check` fails when the screen differs from them.
- After an intended visual change, record them with `./gradlew :modules:app:recordRoborazziDebug` or `./gradlew :modules:<capability>:adapters:recordRoborazziAndroidHostTest`, and look at every image that changed before committing it.

## Steps

1. Write the test with `kotlin.test` (`@Test`, `assertEquals`…).
2. Run the tests the `tests` skill requires.

List the tests added and the result of the tests run.
