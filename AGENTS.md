# Fading Night Vision

Client-side night-vision fade for Fabric and NeoForge. Architectury layout (`common`, `fabric`, `neoforge`). This repository is Minecraft **26.4** only.

## Toolchain

| | |
| --- | --- |
| Minecraft | `26.4` |
| Java | 25 (`options.release = 25`) |
| Gradle | `9.9.3` |
| Loom | Architectury `dev.architectury.loom-no-remap` `1.17-SNAPSHOT` |
| Fabric Loader | `0.20.1` |
| Fabric API | `0.169.3+26.4` |
| NeoForge | `26.4.0.21-beta` |
| YACL | `3.9.12` (`+26.4-fabric` / `+26.4-neoforge`) |
| Mod Menu | `22.0.0-rc.1` |

Fabric's [26.4 post](https://fabricmc.net/2026/12/08/264.html) tells single-loader mods to use Loom 1.19 and Gradle 9.8.0. This repo stays on Architectury loom-no-remap and Gradle `9.9.3`, matching Better Client. Loader, Fabric API, NeoForge, YACL, and Mod Menu are the newest builds published for 26.4. NeoForge 26.4 is still the beta line `26.4.0.21-beta`.

`neoforge.mods.toml` depends on NeoForge `[26.4-beta,)` and Minecraft `[26.4,27)`. Fabric uses `~26.4`, `fabricloader >= 0.20.1`, and `java >= 25`. Mixin `compatibilityLevel` is `JAVA_25`. There is no `suggests` block.

Versions live in `gradle.properties`. Published jar versions come from semantic-release (`-Pmod_version`).

## Build

```powershell
$env:JAVA_HOME = "D:\Program Files\Eclipse Adoptium\graalvm-jdk-25.0.3+9.1"
.\gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava
```

A port to a new major Minecraft version needs a semantic-release breaking-change footer:

```text
feat: port to 26.4

BREAKING CHANGE: port to 26.4
```

Release uses Bun (`bun install --frozen-lockfile`, `bunx semantic-release`) in `.github/workflows/release.yml`. `package.json` matches Better Client's semantic-release versions.

## Modules

- `common/`: config, YACL screen, and `GameRendererMixin`. `getNightVisionScale` is `nightVisionScale` on 26.4. When the effect is absent, return the original value.
- `fabric/`: `FadingNightVisionFabric` calls `init()`. Mod Menu opens `Config.makeScreen`.
- `neoforge/`: `@Mod` constructor calls `init()`. YACL is an optional client dependency.

`ConfirmLinkScreen.confirmLinkNow` takes a `URI`. Screen changes go through `Minecraft.gui.setScreen`.

## Minecraft source

Look up vanilla with the mcdev MCP tools. Set the active version to `gradle.properties` → `minecraft_version` (`26.4`) with `mc_version`, then use `mc_search`, `mc_get_class`, `mc_get_method`, and `mc_find_refs`.

A cut-off `mc_get_method` body is not missing source. Call `mc_get_class` on that class with `view` `full` and read the method there.

`Identifier` replaced `ResourceLocation`. Use CodeGraph for this repo and fff for file names. Decompiling jars, or searching Gradle and Loom caches for `.java` sources, is not a lookup.

## Links

- CurseForge: https://www.curseforge.com/minecraft/mc-mods/fading-night-vision-renewed
- Modrinth: https://modrinth.com/mod/hsgpnGxS
- Issues: https://github.com/pynickle/fading-night-vision/issues
