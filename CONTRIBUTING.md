# Contributing to InstantSmelt

Thanks for helping out. This plugin is small on purpose, so most contributions are bug reports, support for a new Minecraft version, or fixes to how cooking and fuel behave.

By taking part you agree to follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Reporting bugs

Open a [bug report](https://github.com/theprodogy/InstantSmelt/issues/new?template=bug_report.md) and include:

- your server software and version (Paper, Purpur, Leaf ...), Java version and the plugin jar you used
- other plugins that touch furnaces, hoppers or fuel
- steps to reproduce, what you expected, and what happened
- your `latest.log` if the plugin failed to load or threw an error

Security problems go through [SECURITY.md](SECURITY.md), not public issues.

## Suggesting changes

Open a [feature request](https://github.com/theprodogy/InstantSmelt/issues/new?template=feature_request.md) first for anything bigger than a bug fix. The plugin only changes cook time and fuel time and keeps everything else vanilla.

## Development setup

You need JDK 21 or newer and Git.

```sh
git clone https://github.com/theprodogy/InstantSmelt.git
cd InstantSmelt
./gradlew build
```

Both jars land in `build/libs`. Drop it into a test server's `plugins` folder.

## Code rules

Every pull request has to meet these, or the build fails or the review will ask for changes:

- **Zero warnings.** The build runs `-Xlint:all -Werror`. Check with `./gradlew clean build --warning-mode all`.
- **No comments** in code or build scripts. Class and method names have to explain the code. Config files (`.yml`) may have comments.
- **One package per feature, one class per job.** A listener, a command node and a calculation each get their own `.java` file.
- **Compile low.** `core` compiles against the Spigot 1.21 API and must only use Bukkit API. Paper-only code (Brigadier, Adventure) goes in `paper`, Spigot-only code in `spigot`. Don't use API that only newer versions have without a runtime check.
- **Hot reload.** Every config value has to apply on `/instantsmelt reload`.

## Pull requests

1. Fork the repo and create a branch from `main`.
2. Keep each pull request to one logical change.
3. Write commit messages as short, lowercase, imperative lines with an area prefix, for example `smelt: skip campfires` or `config: add per-world toggle`.
4. Build locally and test on at least one server version.
5. Add your change to the `Unreleased` section of [CHANGELOG.md](CHANGELOG.md).
6. Open the pull request and fill in the template.

## License

By contributing, you agree that your contributions are licensed under the [MIT License](LICENSE).
