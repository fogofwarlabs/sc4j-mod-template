<h1 align="center">
  <img src="https://raw.githubusercontent.com/fogofwarlabs/sc4j/main/docs/branding/sc4j-logo.svg" alt="SC4J logo" width="160">
  <br>
  SC4J Mod Template
</h1>

<p align="center">The smallest complete SC4J mod: build it, run it, install it, then make it your game.</p>

<p align="center">
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-0BSD-blue" alt="License: 0BSD"></a>
</p>

<p align="center"><b>English</b> | <a href="README.ko.md">한국어</a></p>

---

A mod is one jar that the SC4J runtime loads and the launcher lists. This template builds it against SC4J 0.4.0 with the SC4J mod plugin from Maven Central; no local engine is needed.

## Get started

1. Click "Use this template" on GitHub and clone the new repository.
2. Install JDK 25. The Gradle wrapper downloads Gradle.

## Build and run

The commands are for PowerShell; on Linux and macOS use `./gradlew`.

| Command | Result |
|---|---|
| `.\gradlew.bat build` | builds the mod jar `build/libs/<id>.jar` |
| `.\gradlew.bat run` | runs the mod in a window: a square on one colour; Escape ends the run |
| `.\gradlew.bat run --args="--task hello"` | runs the headless task `hello`: logs `MOD: headless run of ...` and exits with code 0 |

`run` uses the SC4J runtime of `sc4jVersion` and the user data of the install folder `sc4j.install`, or of `build/sc4j-run/` when it is not set.

## Install into SC4J

An install is the folder of an unpacked `SC4J-<version>.zip` from an SC4J 0.4 release on the [SC4J releases](https://github.com/fogofwarlabs/sc4j/releases) page.

1. `.\gradlew.bat installMod "-Psc4j.install=<install>"` copies the jar into `<install>/mods/`. With `sc4j.install=<install>` in `gradle.properties` (Windows path with forward slashes), `.\gradlew.bat installMod` is enough.
2. `<install>\launcher\bin\sc4j-launcher.bat --list` lists the mod as `READY`.
3. Start `<install>\SC4J.exe` and run "My Mod".

## Make it yours

| What | Where |
|---|---|
| mod id: lower-case letters and digits in groups joined by single hyphens, unique; the jar is `<id>.jar` | `id` in `sc4j-mod.json` |
| name in the launcher | `name` in `sc4j-mod.json` |
| package and entry class | folder `src/main/java/com/example/mymod/`, the `package` lines, `entry` in `sc4j-mod.json` |
| project name | `rootProject.name` in `settings.gradle` |
| mod version | `version` in `gradle.properties` |
| licence | `LICENSE`; the jar carries it in `META-INF/` |

## Files

| File | Content |
|---|---|
| `src/main/java/com/example/mymod/MyMod.java` | entry class: registers the headless task `hello` and the first screen |
| `src/main/java/com/example/mymod/FirstScene.java` | first screen |
| `src/main/resources/sc4j-mod.json` | manifest; the plugin adds `version` and `engine` to the jar's copy |
| `build.gradle` | applies the mod plugin |
| `settings.gradle` | Maven Central, plugin version, project name |
| `gradle.properties` | mod version `version`, SC4J version `sc4jVersion`, install folder `sc4j.install` |
| `.github/workflows/ci.yml` | builds and runs headless on every push and pull request |
| `.github/workflows/release.yml` | creates the GitHub release for a tag `v<version>` |

## Release

1. Set `version` in `gradle.properties` and commit.
2. Push the tag `v<version>`: `git tag v1.0.0`, `git push origin v1.0.0`. The workflow `release.yml` checks that the tag matches `version`, builds the jar and creates the GitHub release with `<id>.jar` and `<id>.jar.sha256`.
3. Players install the latest release in the launcher by the repository name `owner/name`.
4. To list the mod in the launcher's mod catalog, open a pull request to [`fogofwarlabs/sc4j-mods`](https://github.com/fogofwarlabs/sc4j-mods) that adds an entry to `mods.json`: `{"name": {"en": "My Mod"}, "repository": "owner/name", "description": {"en": "..."}}`.

## Documentation

| Guide | Topic |
|---|---|
| [Mod author guide](https://github.com/fogofwarlabs/sc4j/blob/main/docs/mod-guide.md) | manifest, content, rules, maps, screens, network play |
| [Engine API policy](https://github.com/fogofwarlabs/sc4j/blob/main/docs/api-policy.md) | API scope, versions, internal elements |

## Licence

The template's files are under [0BSD](LICENSE): use them for any purpose, without keeping a notice.
