# InstantSmelt

![Minecraft](https://img.shields.io/badge/Minecraft-1.21%20to%2026.4-62B47A)
![Platforms](https://img.shields.io/badge/Spigot%20%7C%20Paper%20%7C%20Purpur%20%7C%20Folia-supported-F7CF0D)
![Java](https://img.shields.io/badge/Java-21%2B-ED8B00)
![License](https://img.shields.io/badge/License-MIT-blue)
[![bStats Servers](https://img.shields.io/bstats/servers/36015)](https://bstats.org/plugin/bukkit/InstantSmelt/36015)
[![bStats Players](https://img.shields.io/bstats/players/36015)](https://bstats.org/plugin/bukkit/InstantSmelt/36015)

A Spigot, Paper, Purpur and Folia plugin that removes the cooking wait in furnaces, smokers and blast furnaces, without changing anything else.

![InstantSmelt cooking 64 items in a furnace](docs/instantsmelt-demo.gif)

## Table of contents

- [Description](#description)
- [Features](#features)
- [Installation](#installation)
- [Usage](#usage)
- [Building](#building)
- [Contributing](#contributing)
- [Credits](#credits)
- [License](#license)

## Description

Waiting 10 seconds per item at a furnace is slow, and on servers where players smelt a lot it is mostly dead time. InstantSmelt cuts the cook time of every item to a single tick.

Items still cook one at a time. A full stack of 64 takes about 3 seconds instead of over 10 minutes, so you can watch it fill up, but there is no wait between items. The plugin only changes the cook time the server hands to the furnace, so hoppers, XP, the recipe book and other plugins keep working like vanilla.

With items cooking 200 times faster, fuel would also last 200 times longer per item. To keep the game balanced, InstantSmelt shrinks the fuel burn time by the same amount, so one coal still smelts 8 items. You can turn this off.

## Features

- Each item cooks in 1 tick in furnaces, smokers and blast furnaces
- Items still come out one by one
- Fuel keeps its vanilla value: one coal still smelts 8 items
- Optional infinite fuel: one fuel item burns forever (Paper jar)
- Toggle each block type, or set your own cook time in ticks
- `/instantsmelt reload` applies every config change without a restart
- `/instantsmelt validate` lists mistakes in your config
- Config files update themselves on new versions and keep your values and comments
- All messages in MiniMessage

## Installation

1. Download the jar for your server from Modrinth or the [GitHub releases](https://github.com/theprodogy/InstantSmelt/releases):
   - `InstantSmelt-Paper-<version>.jar` for Paper, Purpur, Folia and their forks such as Leaf
   - `InstantSmelt-Spigot-<version>.jar` for Spigot and Bukkit
2. Put it in your server's `plugins` folder.
3. Restart the server. `plugins/InstantSmelt/config.yml` and `messages.yml` are created.

Requirements:

- Bukkit, Spigot, Paper, Purpur, Folia, or a fork of them such as Leaf
- Minecraft 1.21 to 26.4
- Java 21 or newer (26.x servers need Java 25 anyway)

## Usage

### Config

```yaml
config_version: 1.3.1

enabled: true
# Ticks one item takes to cook (1 = instant, vanilla furnace is 200, minimum 1)
cook_time: 1
# Shrink fuel burn time so one coal still smelts 8 items like vanilla
keep_fuel_ratio: true
# Fuel is never used up, one item in the fuel slot burns forever (Paper jar only)
infinite_fuel: false

# Which blocks cook instantly
blocks:
  furnace: true
  smoker: true
  blast_furnace: true
```

`cook_time` is in ticks (20 ticks = 1 second). Vanilla furnaces take 200, smokers and blast furnaces 100. `0` is not allowed because the furnace would never finish an item.

`infinite_fuel` needs the Paper jar, because Spigot has no API to stop a furnace from using up its fuel. A furnace still needs one fuel item in the slot to light.

All text is in `messages.yml`, written in [MiniMessage](https://docs.advntr.dev/minimessage/format.html). The Spigot jar ships its own copy of MiniMessage, so it works there too.

### Commands

| Command | Permission | What it does |
|---|---|---|
| `/instantsmelt reload` | `instantsmelt.reload` | Reloads `config.yml` and `messages.yml`. If a file is broken, the old settings stay active and the error is shown. |
| `/instantsmelt validate` | `instantsmelt.validate` | Checks both files and lists every problem. |

### Permissions

| Permission | Default | Grants |
|---|---|---|
| `instantsmelt.admin` | op | `instantsmelt.reload` and `instantsmelt.validate` |
| `instantsmelt.reload` | op | `/instantsmelt reload` |
| `instantsmelt.validate` | op | `/instantsmelt validate` |

> [!IMPORTANT]
> Updating the jar needs a server restart. Don't use `/reload` or PlugMan.

### Metrics

InstantSmelt sends anonymous usage stats to [bStats](https://bstats.org) (server count, versions, which jar and the main config values). Server owners can turn this off for every plugin in `plugins/bStats/config.yml`.

Live numbers are on the [bStats page](https://bstats.org/plugin/bukkit/InstantSmelt/36015).

[![bStats chart](https://bstats.org/signatures/bukkit/InstantSmelt.svg)](https://bstats.org/plugin/bukkit/InstantSmelt/36015)

## Building

You need JDK 21 or newer.

The project has three modules: `core` holds the shared smelting and config code (plain Bukkit API), `paper` is the Paper plugin (`paper-plugin.yml`, Brigadier commands, Folia), and `spigot` is the plain `plugin.yml` build for Spigot and Bukkit.

```sh
git clone https://github.com/theprodogy/InstantSmelt.git
cd InstantSmelt
./gradlew build
```

Both jars are written to `build/libs`: `InstantSmelt-Paper-<version>.jar` and `InstantSmelt-Spigot-<version>.jar`. The build fails on any compiler warning, and runs the unit tests.

## Contributing

Bug reports, version updates and fixes are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) first, and follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Credits

Made by revsies.

## License

[MIT](LICENSE)
