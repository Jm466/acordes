# 0050. Test names are sentences in backticks

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-23 |
| Area | Process |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Test names should say what behaviour fails when a test breaks. The owner's .NET template uses `Member_Scenario_ExpectedResult`; Kotlin allows function names in backticks, which read as plain sentences and are the usual style in Kotlin tests.

## Decision

- Test functions are named with a sentence in backticks that states the scenario and the expected result, in English ([0002](0002-english-for-code.md)), e.g. ``fun `finds no voicing when the span exceeds the maximum`()``.
- Test classes are named after the class under test with the suffix `Test`, e.g. `VoicingGeneratorTest`.

## Alternatives considered

- **`member_scenario_expectedResult` in camel case**: mirrors the .NET template, but is harder to read.

## Consequences

- Test reports read as a list of behaviours.
- ktlint and detekt naming rules must allow backtick names in test source sets.
