# Sophisticated Matcher

Sophisticated Matcher adds item filters for Sophisticated Storage and Sophisticated Backpacks.
The NBT/component Matcher stores one selected top-level entry, the Rarity Matcher filters by an
item's runtime rarity without matching the item ID, and the Multi NBT Matcher combines up to nine
rules with AND, BUT, or OR.

## Supported versions

This repository is a single Stonecutter workspace with one version node per Minecraft version:

| Node | Minecraft | Loader | Java | Sophisticated Core |
|---|---|---|---|---|
| forge-1.20.1 | 1.20.1 | Forge 47.x | 17 | 1.20.1-1.5.1.2335 or newer |
| neoforge-1.21.1 | 1.21.1 | NeoForge 21.1.x | 21 | 1.21.1-1.5.1.2341 or newer |
| neoforge-1.21.8 | 1.21.8 | NeoForge 21.8.x | 21 | 1.21.8-1.5.1.2344 or newer |
| neoforge-1.21.11 | 1.21.11 | NeoForge 21.11.x | 21 | 1.21.11-1.5.2.2348 or newer |
| neoforge-26.1.2 | 26.1.2 | NeoForge 26.1.2.x | 25 | 26.1.2-1.5.0.2334 or newer |
| neoforge-26.2 | 26.2 | NeoForge 26.2.x | 25 | 26.2-1.5.54.2577 or newer |
| neoforge-26.3 | 26.3 | NeoForge 26.3.x | 25 | 26.3-1.5.56.2576 or newer |

Shared code lives in `src/main/java`; per-version branches are expressed with Stonecutter
`//? if ...` conditions. Version-specific resources and Gradle properties live under
`versions/<node>/`.

## Features

- Right-click the NBT Matcher to open its editor.
- Put an item in the preview slot by clicking, dragging, or Shift-clicking; it is a ghost copy and is never consumed.
- Choose one top-level NBT entry (1.20.1) or data component (NeoForge) and save it as the filter value.
- The saved matcher stores the selected entry rather than the complete preview item's NBT.
- The saved entry is shown in the item tooltip.
- Use the saved entry in Sophisticated filter upgrades with item ID matching disabled.
- Right-click the Rarity Matcher and place a sample item in its preview slot to select that item's native or third-party rarity.
- Use the Rarity Matcher in a Sophisticated filter upgrade to match items with that rarity.

### Multi NBT Matcher

- A second item that stores up to nine matcher rules in its own standard-sized slot GUI.
- Like the single matcher's preview slot, the storage slots are ghost slots: placing a configured matcher only reads its rule NBT; the matcher itself is never consumed or kept inside.
- Click an occupied slot with an empty cursor to clear that rule; shift-click a configured matcher from your inventory to add it.
- Each stored matcher has a three-position switch under its slot: click the top, middle, or bottom third for AND, BUT, or OR; hovering a position shows a tooltip explaining it.
- The first stored matcher's join state is ignored (it decides the starting result), so it gets no switch.
- Results fold left to right: the first stored matcher decides the starting result, each following matcher combines through its join state (AND keeps both matches, BUT keeps the first but not the second, OR needs either).

## NBT Matcher usage

1. Obtain and right-click the NBT Matcher.
2. Click, drag, or Shift-click an example item into the preview slot.
3. Select the entry to match and press Save.
4. Put the matcher into a Sophisticated Storage or Sophisticated Backpacks filter upgrade.
5. Disable item ID matching and enable NBT/component matching for the upgrade.

The preview item is a ghost copy. It is not consumed, and it cannot be taken out of the GUI.

## Rarity Matcher usage

1. Obtain and right-click the Rarity Matcher.
2. Place an example item in the preview slot to save its rarity; custom rarities supplied by other mods are supported.
3. Put the matcher into a Sophisticated Storage or Sophisticated Backpacks filter upgrade.

## Crafting

- NBT Matcher: Name Tag + Gold Ingot (shapeless)
- Multi NBT Matcher: Name Tag + Diamond (shapeless)
- Rarity Matcher: Name Tag + Amethyst Shard (shapeless)

All three recipes are shapeless and unlock in the vanilla recipe book once a name tag is
obtained. All three matcher items are also available in the Sophisticated Matcher creative tab.

## Building

The workspace needs JDK 25 for the Gradle daemon (see `gradle/gradle-daemon-jvm.properties`) and
the per-version Java toolchains (17, 21, 25) for compilation. Build one version or everything:

    ./gradlew :forge-1.20.1:build --no-daemon
    ./gradlew build --no-daemon

Artifacts are written to each node's build folder:

    versions/forge-1.20.1/build/libs/sophisticated-matcher-forge-1.20.1-1.6.0.jar
    versions/neoforge-1.21.1/build/libs/sophisticated_matcher-neoforge-1.21.1-1.6.0.jar
    versions/neoforge-1.21.8/build/libs/sophisticated_matcher-neoforge-1.21.8-1.6.0.jar
    versions/neoforge-1.21.11/build/libs/sophisticated_matcher-neoforge-1.21.11-1.6.0.jar
    versions/neoforge-26.1.2/build/libs/sophisticated_matcher-neoforge-26.1.2-1.6.0.jar
    versions/neoforge-26.2/build/libs/sophisticated_matcher-neoforge-26.2-1.6.0.jar
    versions/neoforge-26.3/build/libs/sophisticated_matcher-neoforge-26.3-1.6.0.jar

## CurseForge publishing

The repository contains .github/workflows/publish-curseforge.yml. Configure these GitHub
repository settings before publishing:

- Repository variable CURSEFORGE_PROJECT_ID
- Repository secret CURSEFORGE_TOKEN

Publishing is triggered by a published GitHub Release or by a manual workflow run.

## License

All rights reserved. See LICENSE.
