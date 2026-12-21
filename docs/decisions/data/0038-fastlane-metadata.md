# 0038. Store listings live in the repository using the fastlane folder structure

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Distribution |
| Supersedes | — |
| Superseded by | — |
| Extends | [0015](0015-distribution-channels.md) |
| Extended by | — |

## Context

[0015](0015-distribution-channels.md) left open where the store listings (title, descriptions, screenshots, release notes) are kept. fastlane is a free tool that automates publishing mobile apps; its `supply` component defines a folder structure for listings that F-Droid reads directly from the app's repository.

## Decision

- Store listings are kept in the repository under **`fastlane/metadata/android/<locale>/`**:

  ```
  fastlane/metadata/android/es-ES/
  ├── title.txt
  ├── short_description.txt
  ├── full_description.txt
  ├── changelogs/<versionCode>.txt
  └── images/phoneScreenshots/
  ```

- Locales: `en-US` (source), `es-ES`, `pt-PT`, `fr-FR`, `de-DE`, `it-IT`.
- Texts are written in English and translated with AI ([0031](0031-ai-translations.md)). Changelogs are named by `versionCode` ([0036](0036-semantic-versioning.md)).
- F-Droid reads the folder automatically. Google Play listings are copied by hand for now; the fastlane tool itself is not installed.

## Alternatives considered

- **No structure**: listings typed into Play Console and into F-Droid's own metadata repository; every change needs a request to F-Droid and translations are copied by hand.
- **Gradle Play Publisher** (`app/src/main/play/`): can upload to Google Play from Gradle, but needs Play API credentials; can be adopted later if manual uploads become tedious.

## Consequences

- Listings are versioned with the code and reviewed like any other change.
- Uploading to Google Play can be automated later with fastlane `supply`, which reads the same folders.
