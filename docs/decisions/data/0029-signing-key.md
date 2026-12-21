# 0029. The app is signed with the developer's own key, shared by Google Play and F-Droid

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Distribution |
| Supersedes | — |
| Superseded by | — |
| Extends | [0015](0015-distribution-channels.md) |
| Extended by | [0041](0041-sign-releases-in-ci.md) |

## Context

Android only installs updates signed with the same key as the installed app; losing the key means the app can never be updated again. Google Play requires new apps to use Play App Signing, where Google signs the published app. If Google used a key of its own, the Play and F-Droid builds would have different signatures and users could not switch between stores without uninstalling.

## Decision

- The developer generates an **own app signing key**.
- The key is **uploaded to Play App Signing** using the option to provide one's own key, so Google signs with it.
- The same key signs the releases that F-Droid publishes through reproducible builds ([0015](0015-distribution-channels.md)).
- A separate **upload key** is used to send builds to Google Play; if it is lost or leaked, Google can reset it.
- The app signing key is **never stored in the repository**. It is kept in a password manager and in an offline backup.

## Consequences

- Google Play does not let you download the private app signing key again (only its public certificate), so the developer's own backups are the only copy that can be recovered.
- Users can move between Google Play and F-Droid without reinstalling.
