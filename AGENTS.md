# Sophisticated Matcher workspace rules

## Layout

The repository is one Stonecutter workspace on a single branch (no per-loader worktrees).
Version nodes are declared in `settings.gradle`:

| Node | Minecraft | Loader | Java | Build script | Sophisticated Core |
|---|---|---|---|---|---:|---|
| forge-1.20.1 | 1.20.1 | Forge 47.x | 17 | `build-forge.gradle` (ModDevGradle legacyforge 2.0.150) | 1.20.1-1.5.1.2335 |
| neoforge-1.21.1 | 1.21.1 | NeoForge 21.1.x | 21 | `build-neoforge.gradle` (ModDevGradle 2.0.150) | 1.21.1-1.5.1.2341 |
| neoforge-1.21.8 | 1.21.8 | NeoForge 21.8.x | 21 | `build-neoforge.gradle` | 1.21.8-1.5.1.2344 |
| neoforge-1.21.11 | 1.21.11 | NeoForge 21.11.x | 21 | `build-neoforge.gradle` | 1.21.11-1.5.2.2348 |
| neoforge-26.1.2 | 26.1.2 | NeoForge 26.1.2.x | 25 | `build-neoforge.gradle` | 26.1.2-1.5.0.2334 |
| neoforge-26.2 | 26.2 | NeoForge 26.2.x | 25 | `build-neoforge.gradle` | 26.2-1.5.54.2577 |
| neoforge-26.3 | 26.3 | NeoForge 26.3.x | 25 | `build-neoforge.gradle` | 26.3-1.5.56.2576 |

- Gradle 9.8 wrapper; the Gradle daemon runs on JDK 25 (`gradle/gradle-daemon-jvm.properties`).
  Compilation toolchains: 17 for forge-1.20.1, 21 for 1.21.x, 25 for 26.x.
- Shared Java source lives in `src/main/java` and is preprocessed by Stonecutter.
- Per-version resources and Gradle properties live in `versions/<node>/`.
- Sophisticated Core jars are `libs/sophisticatedcore-<mc>-<version>.jar` at the repo root.
  NeoForge nodes use `compileOnly` + `runtimeOnly`; Forge 1.20.1 uses `modCompileOnly` +
  `modRuntimeOnly` against the local Maven repo `libs/maven` (`local:sophisticatedcore:<version>`),
  because legacy Forge jars are SRG-named and only the `mod*` configurations remap them to
  official names. The `libs/maven` repository is listed first so an unreachable remote (e.g.
  `repo.spongepowered.org` HTTP 522) cannot break resolution. When moving the 1.20.1 Core
  version, mirror the new jar plus a minimal `.pom` into
  `libs/maven/local/sophisticatedcore/<version>/` as well.

## Source conventions

Stonecutter conditional comments split five API epochs:

- `forge` - only 1.20.1: item NBT stack tags, Forge APIs.
- `<1.21.2` - only 1.21.1: `InteractionResultHolder`, list tooltips, old CompoundTag getters,
  `ResourceLocation`, `ClickType`.
- `<1.21.11` - only 1.21.8: `ResourceLocation` (no `Identifier`), new item/tooltip API,
  `RenderPipelines` blits, `GuiGraphics` with `renderBg`/`renderLabels`, `ClickType`, and the
  int/double input methods (`keyPressed(int, int, int)`, `mouseClicked(double, double, int)`,
  `mouseDragged(..., int, double, double)`) instead of `KeyEvent`/`MouseButtonEvent`.
- `<26` - only 1.21.11: `Identifier`, new item/tooltip API, `MouseButtonEvent`/`KeyEvent`,
  `RenderPipelines` blits, `GuiGraphics` with `renderBg`/`renderLabels`, `ClickType`.
- `else` - 26.1.2, 26.2 and 26.3: `GuiGraphicsExtractor`/`extract*`, `ContainerInput`,
  `ClientPacketDistributor`; key constants come from `InputConstants` because 26.3 replaced
  GLFW with SDL (no `org.lwjgl.glfw.GLFW` on the compile classpath).

Sophisticated Core's `FilterLogic.stackMatchesFilter` keeps the two-argument
`(ItemStack, ItemStack)` form through 1.21.8; 1.21.11 and newer use the five-argument
component form, so `SophisticatedFilterLogicMixin` branches at `<1.21.11`.

The divergent classes (`MatcherData`, `MultiMatcherData`, screens, mixins, ...) use whole-file
conditional chains: the currently active branch is plain code, the other branches are wrapped in
`/* ... */` with `//?}` markers. `stonecutter.active 'forge-1.20.1'` in `stonecutter.gradle` is the
stored state, so keep the forge branch uncommented when editing by hand and comment the others.

Never edit `versions/<node>/build/generated/`; the build regenerates it from `src/main/java`.
Do not force Forge/NeoForge differences into a shared abstraction without a stable shim.

## Adding a version

1. Add `version('<node>', '<mc>').buildscript('build-<loader>.gradle')` to `settings.gradle`.
2. Add `versions/<node>/gradle.properties` (minecraft/loader versions, java version,
   `sophisticated_core_version`, `mod_description`) and `versions/<node>/src/main/resources`.
3. Download the matching Sophisticated Core jar into `libs/` and check its
   `FilterLogic`/`FilterLogicBase#stackMatchesFilter` signature; extend the mixin branch if needed.
4. Check whether the new version fits an existing condition epoch; otherwise add a branch to the
   affected files and build that node with `./gradlew :<node>:build`.

## Build and releases

- Build one node with `./gradlew :<node>:build`, or everything with `./gradlew build`.
- Artifacts: `versions/<node>/build/libs/<artifact>-<version>.jar`
  (`sophisticated-matcher-forge-1.20.1-<v>.jar` or `sophisticated_matcher-neoforge-<mc>-<v>.jar`).
- Tags keep the form `v<version>-<loader>-<minecraft-version>`; do not rename historical tags.
- `.github/workflows/publish-curseforge.yml` builds `:forge-1.20.1:build` and publishes only the
  Forge 1.20.1 artifact after checking `CURSEFORGE_PROJECT_ID` (repository variable) and
  `CURSEFORGE_TOKEN` (repository secret).
