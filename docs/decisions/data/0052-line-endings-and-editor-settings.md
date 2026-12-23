# 0052. LF line endings and shared editor settings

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

The repository may be edited on Linux, macOS and Windows, by people and agents. Without shared settings, line endings and encodings change with each machine's configuration, producing noisy diffs and formatter failures. ktlint ([0033](0033-strict-quality-tooling.md)) also reads its options from `.editorconfig`.

## Decision

- `.gitattributes` normalizes every text file to **LF**, whatever `core.autocrlf` says; only `*.bat` and `*.cmd` (such as `gradlew.bat`) use CRLF.
- `.editorconfig` sets UTF-8, LF, a final newline, no trailing whitespace and 4-space indentation (2 for YAML and JSON), and holds the ktlint options.

## Consequences

- The same file has the same bytes on every machine.
- Changing `.editorconfig` changes the formatter, so it counts as a build change for the local test policy ([0040](0040-local-test-policy.md)).
