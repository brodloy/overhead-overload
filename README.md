# Overhead Overload

> Never lose a tick of DPS to a brew again.

A [RuneLite](https://runelite.net/) plugin for the **Chambers of Xeric** that counts down to your
overload refresh and tells you the exact tick to sip a Saradomin brew.

---

## The problem it solves

While you're overloaded in CoX, the overload restores all your combat stats every
**15 seconds (25 game ticks)**. A Saradomin brew heals you but lowers those same stats — so if you
brew at the wrong time, you fight with reduced offence until the next refresh.

The trick is to brew **one tick before the refresh**: the overload instantly restores everything
the brew lowered, so you get the heal for free with zero DPS loss.

**Overhead Overload** makes that trivial. It draws a live countdown above your player and flashes a
green **BREW** cue on the perfect tick:

```
        5   4   3   2   1   BREW
        └───────── ticks ─────────┘   ← sip here
```

Just watch your head and drink on **BREW**.

---

## Features

- ⏱️ **Tick-accurate countdown** above your player, synced to the actual overload cycle.
- 🟢 **BREW cue** lands exactly one tick before stats refresh — the optimal sip.
- 🎚️ **Adjustable countdown length** — show anywhere from `3 2 1 BREW` up to a full cycle.
- 🎨 **Fully customisable** colours, font size, bold, and vertical position.
- 🪶 **Zero setup** — it only appears while you're overloaded in the Chambers, and hides itself
  everywhere else.

---

## Configuration

| Setting | What it does | Default |
| --- | --- | --- |
| **Countdown length** | How many numbers show before BREW (`3` → "3 2 1 BREW", `5` → "5 4 3 2 1 BREW"). Range 3–24. | `3` |
| **Show countdown numbers** | Turn off to show only the BREW cue, no numbers. | On |
| **Brew text** | The text shown on the cue tick. | `BREW` |
| **Countdown colour** | Colour of the ticking numbers. | White |
| **Brew colour** | Colour of the BREW cue. | Green |
| **Font size** | Size of the overhead text. | `16` |
| **Bold text** | Render the text in bold. | On |
| **Height offset** | Raise or lower the text above your player. | `40` |

---

## How it works

The plugin tracks the Chambers of Xeric overload varbit
`5418` (`COX_OVERLOAD_REFRESHES_REMAINING`). That varbit is set to `20` the moment you drink an
overload and decrements by one every 25 ticks — on the **exact tick** your stats are restored. The
countdown re-syncs to that decrement every cycle, so it stays correct even with world lag instead of
drifting, and the BREW cue is pinned one tick ahead of it.

---

## Building from source

```sh
./gradlew run        # launch a dev-mode RuneLite client with the plugin loaded
./gradlew build      # compile + checks
```

Requires JDK 11.

---

## License

[BSD 2-Clause](LICENSE) © 2026 Zootum
