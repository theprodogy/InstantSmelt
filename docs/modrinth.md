![InstantSmelt cooking a full stack in a furnace](https://raw.githubusercontent.com/theprodogy/InstantSmelt/main/docs/instantsmelt-demo.gif)

**Furnaces, smokers and blast furnaces cook every item in a single tick.** A stack of 64 is done in about 3 seconds instead of 10 minutes. Nothing else changes: items still come out one at a time, and one coal still smelts 8 items.

## Why

Waiting at a furnace is dead time. On servers where players smelt a lot, it's the most boring part of the game. InstantSmelt removes the wait and keeps everything else vanilla, so hoppers, XP, the recipe book and other plugins keep working.

## Features

- **1 tick per item** in furnaces, smokers and blast furnaces
- **Fair fuel:** fuel burns faster by the same amount, so one coal still smelts 8 items (can be turned off)
- **Infinite fuel option:** one fuel item burns forever (Paper jar)
- **Per-block toggles** and your own cook time in ticks
- **`/instantsmelt reload`** applies config changes without a restart. A broken file keeps the old settings and shows the error.
- **`/instantsmelt validate`** lists mistakes in your config
- **Config updates itself** on new versions and keeps your values and comments
- **MiniMessage** for every message
- **Folia support** in the Paper jar

## Which file do I download?

| Your server | File |
|---|---|
| Paper, Purpur, Folia, Leaf and other Paper forks | `InstantSmelt-Paper-<version>.jar` |
| Spigot, Bukkit | `InstantSmelt-Spigot-<version>.jar` |

Works on **Minecraft 1.21 to 26.4** with **Java 21 or newer**. Drop the jar into `plugins` and restart.

## Config

```yaml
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

All text lives in `messages.yml`.

## Commands and permissions

| Command | Permission | What it does |
|---|---|---|
| `/instantsmelt reload` | `instantsmelt.reload` | Reloads `config.yml` and `messages.yml` |
| `/instantsmelt validate` | `instantsmelt.validate` | Lists problems in both files |

`instantsmelt.admin` grants both. All default to op.

## Metrics

InstantSmelt sends anonymous usage stats to [bStats](https://bstats.org/plugin/bukkit/InstantSmelt/36015). You can turn it off for every plugin in `plugins/bStats/config.yml`.

[![bStats](https://bstats.org/signatures/bukkit/InstantSmelt.svg)](https://bstats.org/plugin/bukkit/InstantSmelt/36015)

## Links

- [Source code](https://github.com/theprodogy/InstantSmelt)
- [Report a bug or request a feature](https://github.com/theprodogy/InstantSmelt/issues)
- [Changelog](https://github.com/theprodogy/InstantSmelt/blob/main/CHANGELOG.md)

Made by revsies. MIT licensed.
