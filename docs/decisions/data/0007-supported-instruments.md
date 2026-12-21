# 0007. Initial instruments: guitar, laúd, bandurria and ukulele

| Field | Value |
|---|---|
| Status | Accepted |
| Date | 2026-12-21 |
| Area | Domain |
| Supersedes | — |
| Superseded by | — |
| Extends | — |
| Extended by | [0026](0026-capo-and-alternative-tunings.md) |

## Context

The first release needs a defined set of instruments and tunings for the voicing generator ([0005](0005-compute-voicings.md)) to work with.

## Decision

The first release supports these instruments in their standard tunings, listed from lowest to highest course:

| Instrument | Courses | Standard tuning |
|---|---|---|
| Guitar | 6 single | E2 A2 D3 G3 B3 E4 |
| Laúd | 6 double (unison) | G#2 C#3 F#3 B3 E4 A4 |
| Bandurria | 6 double (unison) | G#3 C#4 F#4 B4 E5 A5 |
| Ukulele (soprano, concert, tenor) | 4 single, re-entrant | G4 C4 E4 A4 |

- Laúd and bandurria share fingerings: the laúd sounds an octave lower.

## Consequences

- Instruments are data in `instruments:domain`, so more instruments or tunings can be added later.
