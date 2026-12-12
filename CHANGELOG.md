# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.3.1] - 2026-12-12

### Fixed

- bStats now reports to the InstantSmelt service page.

## [1.3.0] - 2026-12-12

### Added

- `infinite_fuel` option: fuel is never used up (Paper jar only).
- Anonymous bStats metrics. Opt out in `plugins/bStats/config.yml`.

## [1.2.0] - 2026-12-12

### Changed

- Two jars: `InstantSmelt-Paper` is a Paper plugin with Brigadier commands and Folia support, `InstantSmelt-Spigot` is for Spigot and Bukkit.
- The Paper jar uses the server's own Adventure instead of a bundled copy.

## [1.1.0] - 2026-12-12

### Added

- Support for Bukkit, Spigot, Purpur and Folia next to Paper.
- `no_permission` message in `messages.yml`.

### Changed

- Commands are registered through `plugin.yml`, so they work on every platform.
- MiniMessage is bundled in the jar.

## [1.0.1] - 2026-12-12

### Added

- Furnaces, smokers and blast furnaces cook each item in 1 tick. Items still come out one at a time.
- Fuel is scaled so one coal still smelts 8 items (`keep_fuel_ratio`).
- Per-block toggles and a configurable cook time.
- `/instantsmelt reload` and `/instantsmelt validate`.
- `config.yml` and `messages.yml` update themselves on new versions, keeping your values and comments.

[Unreleased]: https://github.com/theprodogy/InstantSmelt/compare/v1.3.1...HEAD
[1.3.1]: https://github.com/theprodogy/InstantSmelt/compare/v1.3.0...v1.3.1
[1.3.0]: https://github.com/theprodogy/InstantSmelt/compare/v1.2.0...v1.3.0
[1.2.0]: https://github.com/theprodogy/InstantSmelt/compare/v1.1.0...v1.2.0
[1.1.0]: https://github.com/theprodogy/InstantSmelt/compare/v1.0.1...v1.1.0
[1.0.1]: https://github.com/theprodogy/InstantSmelt/releases/tag/v1.0.1
