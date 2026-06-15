# Overhead Overload

A [RuneLite](https://runelite.net/) plugin that shows your **Chambers of Xeric** overload timer as a
small countdown above your character, instead of as an infobox in the corner.

---

## Overview

Like the standard overload timer, this plugin tracks how long until your overload next refreshes your
stats (every 15 seconds / 25 ticks while overloaded in the Chambers). The only difference is *where*
it's shown: the countdown is drawn above your player so it's in view while you're focused on the
fight, and an optional label appears on the refresh tick as a reminder.

It's purely a visual readout of information already on your screen — it doesn't do anything for you.

---

## Features

- A tick countdown to your next overload refresh, displayed above your character.
- An optional text label (default "BREW") shown on the refresh tick.
- Adjustable countdown length.
- Customisable colours, font size, bold, and vertical position.
- Only shows while you're overloaded in the Chambers of Xeric; hidden everywhere else.

---

## Configuration

| Setting | What it does | Default |
| --- | --- | --- |
| **Countdown length** | How many numbers show before the label (`3` → "3 2 1 BREW", `5` → "5 4 3 2 1 BREW"). Range 3–24. | `3` |
| **Show countdown numbers** | Turn off to show only the label, no numbers. | On |
| **Brew text** | The text shown on the refresh tick. | `BREW` |
| **Countdown colour** | Colour of the countdown numbers. | White |
| **Brew colour** | Colour of the label. | Green |
| **Font size** | Size of the overhead text. | `16` |
| **Bold text** | Render the text in bold. | On |
| **Height offset** | Raise or lower the text above your player. | `40` |

---

## How it works

The plugin reads the Chambers of Xeric overload varbit `5418`
(`COX_OVERLOAD_REFRESHES_REMAINING`), which is set to `20` when you drink an overload and decrements
by one every 25 ticks, on the tick your stats are restored. The countdown re-syncs to that value each
cycle so it stays accurate, and the label is shown one tick ahead of it.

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
