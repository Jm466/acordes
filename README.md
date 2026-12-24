<p align="center">
  <img src="design/logo/logo.svg" alt="Acordes logo: a white treble clef on a black background" width="160">
</p>

# Acordes

Acordes is a free and open-source mobile app that shows how to play chords on string instruments. It computes every playable voicing of a chord on the phone and draws the fingering diagram, so it covers any combination of instrument, root and chord type.

> **Status:** early development. The architecture and product decisions are recorded in [docs/decisions](docs/decisions/index.md); the app has its first-launch setup, its settings and its four sections (Chords, Identify, Learn, Settings), whose content is still to come.

## Planned features

- **Instruments:** guitar, laúd, bandurria and ukulele.
- **All playable voicings** of each chord, ranked so the usual shapes come first, with the starting fret.
- **Diagrams drawn on the device** in vector graphics: finger numbers, barres, open and muted strings, and a schematic drawing of the fretting hand. Vertical or horizontal, with a left-handed mode.
- **Note naming systems:** solfège (Do Re Mi), English (C D E) and German (C D E … H), independent of the app's language.
- **Capo** support.
- **Chord playback** synthesized on the device, strummed or arpeggiated, or one string at a time.
- **Reverse lookup:** mark a fretting and the app names the chord.
- **Search by name:** type a chord's name in any naming system, with a suggestion above the keyboard as you type.
- **Learning section** that explains the musical concepts the app uses.
- **Favorites.**
- **Accessible:** diagrams are described to screen readers.
- **Languages:** English, Spanish, Portuguese, French, German and Italian.

## Privacy

Acordes works fully offline. It requests no permissions (not even internet access) and contains no ads, analytics or trackers.

## Distribution

Planned for [F-Droid](https://f-droid.org) and Google Play, built reproducibly so that both channels ship the same signed app.

## Technology

- [Kotlin](https://kotlinlang.org) and [Compose Multiplatform](https://www.jetbrains.com/compose-multiplatform/), targeting Android (API 24+).
- Hexagonal architecture, with modules under `modules/` named after what the app does (`chords`, `voicings`, `instruments`, `notation`, `diagrams`, `playback`, `settings`, `learning`), each split into `domain`, `core` and `adapters`.
- Strict formatting, static analysis and test coverage checks, enforced in CI.

## Building

You need JDK 21 and the Android SDK (`ANDROID_HOME` or `sdk.dir` in `local.properties`).

```sh
./gradlew :modules:app:installDebug   # install on a connected device
./gradlew check               # every test and quality check
./gradlew spotlessApply       # fix the formatting
./gradlew installGitHooks     # check formatting and detekt before each commit
```

## Project documentation

- [docs/decisions](docs/decisions/index.md): the decision log, with the reasoning behind every choice.
- [AGENTS.md](AGENTS.md): conventions for contributors and AI agents working on the code.

## Contributing

External pull requests are not accepted for now. Bug reports and suggestions are welcome as [issues](../../issues).

## License

Acordes is licensed under the GNU General Public License v3.0 or later (GPL-3.0-or-later). See [LICENSE](LICENSE).
