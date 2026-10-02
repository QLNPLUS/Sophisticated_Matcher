# Sophisticated Matcher

Sophisticated Matcher adds item filters for Sophisticated Storage and Sophisticated Backpacks.
The NBT Matcher stores one selected top-level NBT entry, while the Rarity Matcher filters by an
item's runtime rarity without matching the item ID.

## Forge 1.20.1

- Minecraft: 1.20.1
- Loader: Forge 47.x
- Sophisticated Core: 1.3.6.1514 or newer
- Java: 17

The Forge 1.20.1 branch is the primary release branch. Other loader and Minecraft branches are
kept as separate worktrees and are not included in this Forge 1.4.0 release.

## Features

- Right-click the NBT Matcher to open its editor.
- Put an item in the preview slot by clicking, dragging, or Shift-clicking; it is a ghost copy and is never consumed.
- Choose one top-level NBT entry and save it as the filter value.
- The saved matcher stores the selected entry rather than the complete preview item's NBT.
- The saved NBT entry is shown in the item tooltip.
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

Only the outermost NBT compound is selectable in the Forge 1.20.1 implementation. Nested NBT
path matching is not included yet.

## NBT Matcher usage

1. Obtain and right-click the NBT Matcher.
2. Click, drag, or Shift-click an example item into the preview slot.
3. Select the NBT entry to match and press Save.
4. Put the matcher into a Sophisticated Storage or Sophisticated Backpacks filter upgrade.
5. Disable item ID matching and enable NBT matching for the upgrade.

The preview item is a ghost copy. It is not consumed, and it cannot be taken out of the GUI.

## Rarity Matcher usage

1. Obtain and right-click the Rarity Matcher.
2. Place an example item in the preview slot to save its rarity; custom rarities supplied by other mods are supported.
3. Put the matcher into a Sophisticated Storage or Sophisticated Backpacks filter upgrade.

## Crafting

- NBT Matcher: Name Tag + Gold Ingot (shapeless)
- Multi NBT Matcher: Name Tag + Diamond (shapeless)
- Rarity Matcher: Name Tag + Amethyst Shard (shapeless)

All three matcher items are available in the Sophisticated Matcher creative tab.

## Building

Use JDK 17 and run the Gradle wrapper with the build task.

    ./gradlew build --no-daemon

The release artifact is:

    build/libs/sophisticated-matcher-forge-1.20.1-1.4.0.jar

## CurseForge publishing

The repository contains .github/workflows/publish-curseforge.yml. Configure these GitHub
repository settings before publishing:

- Repository variable CURSEFORGE_PROJECT_ID
- Repository secret CURSEFORGE_TOKEN

Publishing is triggered by a published GitHub Release or by a manual workflow run.

## License

All rights reserved. See LICENSE.
