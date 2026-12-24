# Decision log

Decisions currently in force. Superseded decisions are not listed here; their files remain in [data/](data/). How to record and change decisions: [.claude/skills/decisions/SKILL.md](../../.claude/skills/decisions/SKILL.md).

| Nº | Description | Area |
|---|---|---|
| [0001](data/0001-record-decisions.md) | Decisions are recorded as immutable records in `docs/decisions` | Process |
| [0002](data/0002-english-for-code.md) | Code, comments and project documentation are written in English | Process |
| [0003](data/0003-kotlin-compose-multiplatform.md) | Kotlin with Compose Multiplatform, Android as the only target for now | Architecture |
| [0004](data/0004-hexagonal-screaming-architecture.md) | Hexagonal architecture, with top-level modules named by capability | Architecture |
| [0005](data/0005-compute-voicings.md) | Chord voicings are computed from tuning and chord formula, not stored | Domain |
| [0007](data/0007-supported-instruments.md) | Initial instruments: guitar, laúd, bandurria and ukulele | Domain |
| [0008](data/0008-initial-chord-types.md) | Initial chord types are the 13 common ones; no slash chords yet | Domain |
| [0010](data/0010-chord-diagram.md) | Vector chord diagram with finger numbers, a hand drawing and left-handed mode | UI |
| [0011](data/0011-reverse-chord-lookup.md) | The app identifies a chord from a fretting marked by the user | Domain |
| [0012](data/0012-chord-playback.md) | Chords can be played as sound, synthesized on the device | Audio |
| [0013](data/0013-ui-languages.md) | UI in Spanish, English, Portuguese, French, German and Italian | Localization |
| [0014](data/0014-offline-no-permissions.md) | No permissions, no network, no trackers | Security |
| [0015](data/0015-distribution-channels.md) | Google Play and F-Droid, with reproducible builds | Distribution |
| [0016](data/0016-gpl-3-license.md) | GPL-3.0-or-later; iOS is dropped if it conflicts | Licensing |
| [0017](data/0017-application-id.md) | Application id and package root are `org.acordes.app` | Architecture |
| [0018](data/0018-github-hosting.md) | Source code is hosted on GitHub | Process |
| [0019](data/0019-min-sdk-24.md) | Minimum Android version is API 24 (Android 7.0) | Distribution |
| [0020](data/0020-conventional-commits.md) | Commit messages follow Conventional Commits | Process |
| [0021](data/0021-material-3.md) | Material 3 with dark mode and dynamic color | UI |
| [0022](data/0022-tablets-and-landscape.md) | Phones and tablets, portrait and landscape | UI |
| [0023](data/0023-app-name.md) | The app is named "Acordes" | Distribution |
| [0026](data/0026-capo-and-alternative-tunings.md) | Model supports capo and alternative tunings; the UI offers only the capo | Domain |
| [0027](data/0027-accessibility.md) | Accessibility built in, including spoken chord diagrams | UI |
| [0028](data/0028-favorites-datastore.md) | Favorites stored in DataStore and shown first; no database | Domain |
| [0029](data/0029-signing-key.md) | Own signing key, uploaded to Play App Signing and shared with F-Droid | Distribution |
| [0030](data/0030-playback-controls.md) | Strum/arpeggio selector, ▶ button and per-string play buttons | Audio |
| [0031](data/0031-ai-translations.md) | Translations produced entirely with AI | Localization |
| [0032](data/0032-diagram-style-and-orientation.md) | Schematic vector style; vertical diagram by default, rotatable to horizontal | UI |
| [0033](data/0033-strict-quality-tooling.md) | Strictest linting, formatting and quality checks, enforced locally and in CI | Process |
| [0035](data/0035-privacy-policy-github-pages.md) | Privacy policy published on GitHub Pages | Distribution |
| [0036](data/0036-semantic-versioning.md) | Semantic versioning, with versionCode derived from the version | Process |
| [0037](data/0037-closed-to-contributions.md) | External pull requests are not accepted for now | Process |
| [0038](data/0038-fastlane-metadata.md) | Store listings in the repository with the fastlane folder structure | Distribution |
| [0039](data/0039-european-portuguese.md) | Portuguese means European Portuguese (pt-PT) | Localization |
| [0040](data/0040-local-test-policy.md) | Local tests run in proportion to the accumulated size of the tasks | Process |
| [0041](data/0041-sign-releases-in-ci.md) | Release builds signed in CI with keys kept in GitHub secrets | Distribution |
| [0042](data/0042-chord-symbol-style.md) | Chord symbol style is a setting, with common symbols by default | UI |
| [0043](data/0043-keep-screen-on.md) | The screen stays on while the app is in use, with no setting | UI |
| [0045](data/0045-no-claude-md.md) | AGENTS.md is the only agent instructions file; there is no CLAUDE.md | Process |
| [0046](data/0046-logo.md) | Logo: whole white treble clef on a black background | UI |
| [0047](data/0047-confirm-before-implementing.md) | Agents ask their questions and confirm their understanding before implementing | Process |
| [0048](data/0048-no-ai-attribution-in-commits.md) | Commits and pull requests carry no AI attribution | Process |
| [0049](data/0049-rules-in-area-skills.md) | Area rules live in skills; decisions may state a rationale, travel with their code and are consolidated after one extension | Process |
| [0050](data/0050-test-names-in-backticks.md) | Test names are sentences in backticks | Process |
| [0051](data/0051-packages-and-naming-in-modules.md) | Packages split past 15 files; ports and `<Technology><Port>` adapters naming | Architecture |
| [0052](data/0052-line-endings-and-editor-settings.md) | LF line endings and shared editor settings in `.gitattributes` and `.editorconfig` | Process |
| [0053](data/0053-hand-written-fakes.md) | Test doubles are hand-written fakes; no mocking library | Process |
| [0054](data/0054-single-branch-main.md) | All development happens on `main`; no other branches, merges or pull requests | Process |
| [0055](data/0055-ci-on-push-to-main.md) | GitHub Actions: all checks on every push to `main`, release builds from tags | Process |
| [0056](data/0056-generated-and-usual-voicings.md) | All playable voicings up to fret 12 within each instrument's span, ranked; hand-written usual shapes come first and may omit the fifth | Domain |
| [0057](data/0057-launch-on-emulators-in-ci.md) | CI launches the app on emulators with API 24 and the target version | Process |
| [0058](data/0058-maven-central-mirror-in-ci.md) | CI downloads dependencies from Google's mirror of Maven Central | Process |
| [0059](data/0059-app-code-under-modules.md) | The app's code and its capabilities live under `modules/`, with project paths such as `:modules:chords:domain`; `build-logic/` stays at the root | Architecture |
| [0060](data/0060-identify-chords-without-fifth.md) | Chord identification accepts chords of four or more notes without their perfect fifth, marked incomplete; the root in the bass comes first | Domain |
| [0061](data/0061-favorites-scope.md) | Favorite chords are shared by every instrument; favorite voicings belong to an instrument, capo and tuning; the stores use `suspend` functions only | Domain |
| [0062](data/0062-note-naming-and-chord-names.md) | Solfège, English and German naming as a setting; 12-note root selector with ♯/♭ toggle; solfège chord names with a space ("Do m7"), double accidentals as ♯♯ and ♭♭ | Domain |
| [0063](data/0063-search-chords-by-name.md) | Chords can be searched by typing their name in any naming system, with or without spaces, in any case and with any symbol | Domain |
| [0064](data/0064-search-suggestion-above-keyboard.md) | While typing a search, a suggestion appears above the keyboard | UI |
| [0065](data/0065-learning-section.md) | The app has a learning section; concepts such as "without fifth" link to it, and one page explains every search option | UI |
| [0066](data/0066-first-run-setup-three-steps.md) | First launch asks for instrument, naming system and handedness, one step at a time with every answer preselected; Next and Previous, no skip | UI |
| [0067](data/0067-diagram-orientation-setting.md) | Diagram orientation is a setting: follow the screen (default), always vertical or always horizontal | UI |
| [0068](data/0068-main-navigation.md) | Four sections (Chords, Identify, Learn, Settings) in an adaptive navigation bar that becomes a rail on wide windows | UI |
| [0069](data/0069-settings-and-navigation-libraries.md) | Settings stored with DataStore in a `settings` capability; navigation with Navigation Compose and the adaptive navigation suite | Architecture |
