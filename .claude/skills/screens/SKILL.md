---
name: screens
description: Build and change the screens of Acordes — the app's sections and their navigation, the first-launch setup and the settings screen — with Compose Multiplatform and Material 3. Use this skill before adding or changing a screen, a section, a setting or the navigation, even if the user only says "nueva pantalla", "añade un ajuste" or "cambia el menú".
---

# Screens

## Sections and navigation

- The app has four sections, in this order: **Chords**, **Identify**, **Learn** and **Settings** ([0068](../../../docs/decisions/data/0068-main-navigation.md)). The app opens on Chords, and the back button on another section returns to Chords.
- `MainNavigation` in `:modules:app` shows them with `NavigationSuiteScaffold` (bottom bar on compact windows, rail on wider ones) and Navigation Compose with string routes ([0069](../../../docs/decisions/data/0069-settings-and-navigation-libraries.md)).
- Each section's screen lives in the `adapters` module of its capability, with its own `Scaffold` and `TopAppBar`. The module also exposes `<section>SectionLabel()` and `<section>SectionIcon()` for the navigation bar.
- To add a section: write its screen, label and icon in the capability's `adapters`, add an entry to `Section` and a `composable` route in `MainNavigation`, and record the change of [0068](../../../docs/decisions/data/0068-main-navigation.md).
- Icons are Material icons as vector drawables in the module's `composeResources/drawable/`, with a comment naming the icon and its Apache-2.0 license.

## First-launch setup and settings

- Until settings have been saved once, `AcordesApp` shows `FirstRunSetup` instead of the sections ([0066](../../../docs/decisions/data/0066-first-run-setup-three-steps.md)). It asks for instrument, naming system and handedness, one step at a time, each with its default chosen: guitar, the naming system of the device language and right-handed. It has Next and Previous, no skip button, and saves when finished.
- The diagram orientation is only in the settings: follow the screen (default), always vertical or always horizontal ([0067](../../../docs/decisions/data/0067-diagram-orientation-setting.md)).
- Settings are the `Settings` type of `settings:domain`, loaded by `LoadSettings` and saved by `SaveSettings` through the `SettingsStore` port, which `DataStoreSettingsStore` implements. Each value is stored under its own key by its enum name; a value added later falls back to its default when missing.
- A new setting: add it to `Settings` with a default, store it in `DataStoreSettingsStore`, and show it in `SettingsScreen` with `ChoiceSetting`. Enum settings use `Choice(entries, selected)`.
- The settings screen changes take effect at once: `MainActivity` saves them in the application's scope, so a rotation does not cancel a save.

## Layout and accessibility

- Material 3 with dark mode and dynamic color through `AcordesTheme` ([0021](../../../docs/decisions/data/0021-material-3.md)).
- Layouts adapt to the window instead of stretching ([0022](../../../docs/decisions/data/0022-tablets-and-landscape.md)): content that may not fit scrolls, buttons that finish a step stay visible, and wide screens limit the width of forms (`widthIn(max = 560.dp)`).
- Whole rows are the touch target of a choice (`selectable` with `Role.RadioButton`), and titles are marked as headings ([0027](../../../docs/decisions/data/0027-accessibility.md)).
- Texts follow the `localized-texts` skill; tests follow `writing-tests`.
