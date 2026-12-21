# 0035. Privacy policy published on GitHub Pages

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Distribution |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | — |

## Context

Google Play requires every app to link a privacy policy, even an app that collects no data ([0014](0014-offline-no-permissions.md)). Google Play also requires new personal developer accounts to run a closed test with at least 12 testers for 14 days before publishing to production.

## Decision

- The privacy policy is published on **GitHub Pages** from the project's repository, in the six UI languages ([0013](0013-ui-languages.md)).
- It states that the app collects, stores remotely and shares no data, and requests no permissions.

## Consequences

- The Play Console data safety form can declare "no data collected".
- The policy must be updated if [0014](0014-offline-no-permissions.md) is ever superseded.

## Open questions

- Recruiting at least 12 testers for Google Play's 14-day closed test; the owner has none yet.
