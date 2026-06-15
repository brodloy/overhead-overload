# Overhead Overload

A RuneLite plugin for **Chambers of Xeric** that helps you brew at the perfect moment.

## What it does

While you're overloaded in CoX, the overload restores your stats to maximum every
**15 seconds (25 game ticks)**. The optimal way to use a Saradomin brew is to drink it on
that refresh tick, so the overload immediately restores the stats the brew lowered — you heal
without losing any DPS.

This plugin draws a countdown above your player that ticks down to the refresh, then shows a
green **BREW** cue on the refresh tick:

```
3   2   1   BREW
```

So you always know exactly when to sip.

## How it works

The plugin watches the Chambers of Xeric overload varbit (`5418`,
`COX_OVERLOAD_REFRESHES_REMAINING`). That varbit is set to `20` when you drink an overload and
decrements by one every 25 ticks — on the exact tick your stats are restored. The plugin syncs
its countdown to that varbit, so it stays accurate even with world lag, and self-corrects every
refresh.

## Options

The BREW cue lands one tick before the overload refresh, which is the correct moment to sip.

**Countdown**
- **Countdown length** – how many numbers to show before BREW (e.g. `3` → "3 2 1 BREW",
  `5` → "5 4 3 2 1 BREW").
- **Show countdown numbers** – turn off to show only the BREW cue.
- **Brew text** – the text shown on the cue (default "BREW").

**Appearance**
- **Countdown colour**, **Brew colour**, **Font size**, **Bold text**, **Height offset**.

## Building

```
./gradlew run
```

This launches a developer-mode RuneLite client with the plugin loaded.
