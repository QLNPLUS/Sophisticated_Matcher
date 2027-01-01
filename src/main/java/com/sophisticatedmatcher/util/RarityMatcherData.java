//? if forge {
package com.sophisticatedmatcher.util;

import com.sophisticatedmatcher.item.RarityMatcherItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

/** Stores and evaluates the selected runtime item rarity. */
public final class RarityMatcherData {
    private static final String DATA_KEY = "sophisticated_matcher";
    private static final String RARITY_KEY = "rarity";

    private RarityMatcherData() {
    }

    public static boolean isRarityMatcher(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() instanceof RarityMatcherItem;
    }

    public static String selectedRarityId(ItemStack matcher) {
        if (!isRarityMatcher(matcher) || !matcher.hasTag()) {
            return "";
        }
        CompoundTag root = matcher.getTag();
        if (root == null || !root.contains(DATA_KEY, Tag.TAG_COMPOUND)) {
            return "";
        }
        return root.getCompound(DATA_KEY).getString(RARITY_KEY);
    }

    public static void setFromSample(ItemStack matcher, ItemStack sample) {
        if (!isRarityMatcher(matcher)) {
            return;
        }
        if (sample == null || sample.isEmpty()) {
            clear(matcher);
            return;
        }
        setRarityId(matcher, rarityId(sample.getRarity()));
    }

    private static void setRarityId(ItemStack matcher, String rarityId) {
        if (rarityId == null || rarityId.isEmpty()) {
            clear(matcher);
            return;
        }
        CompoundTag root = matcher.getOrCreateTag();
        CompoundTag data = root.contains(DATA_KEY, Tag.TAG_COMPOUND)
                ? root.getCompound(DATA_KEY) : new CompoundTag();
        data.putString(RARITY_KEY, rarityId);
        root.put(DATA_KEY, data);
        matcher.setTag(root);
    }

    public static void clear(ItemStack matcher) {
        if (!isRarityMatcher(matcher) || !matcher.hasTag()) {
            return;
        }
        CompoundTag root = matcher.getTag();
        if (root == null || !root.contains(DATA_KEY, Tag.TAG_COMPOUND)) {
            return;
        }
        CompoundTag data = root.getCompound(DATA_KEY);
        data.remove(RARITY_KEY);
        if (data.isEmpty()) {
            root.remove(DATA_KEY);
        } else {
            root.put(DATA_KEY, data);
        }
        matcher.setTag(root.isEmpty() ? null : root);
    }

    public static boolean matches(ItemStack matcher, ItemStack target) {
        if (!isRarityMatcher(matcher) || target == null || target.isEmpty()) {
            return false;
        }
        String selected = selectedRarityId(matcher);
        return !selected.isEmpty() && selected.equals(rarityId(target.getRarity()));
    }

    public static String rarityId(Rarity rarity) {
        if (rarity == null) {
            return "";
        }
        if (rarity == Rarity.COMMON) {
            return "minecraft:common";
        }
        if (rarity == Rarity.UNCOMMON) {
            return "minecraft:uncommon";
        }
        if (rarity == Rarity.RARE) {
            return "minecraft:rare";
        }
        if (rarity == Rarity.EPIC) {
            return "minecraft:epic";
        }
        return rarity.name();
    }

    public static Component rarityComponent(String rarityId) {
        return switch (rarityId) {
            case "minecraft:common" -> Component.translatable("item.rarity.common");
            case "minecraft:uncommon" -> Component.translatable("item.rarity.uncommon");
            case "minecraft:rare" -> Component.translatable("item.rarity.rare");
            case "minecraft:epic" -> Component.translatable("item.rarity.epic");
            default -> Component.literal(rarityId);
        };
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.util;

import com.sophisticatedmatcher.item.RarityMatcherItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CustomData;

// / ** Stores and evaluates the selected runtime item rarity. * /

public final class RarityMatcherData {
    private static final String DATA_KEY = "sophisticated_matcher";
    private static final String RARITY_KEY = "rarity";

    private RarityMatcherData() {
    }

    public static boolean isRarityMatcher(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() instanceof RarityMatcherItem;
    }

    public static String selectedRarityId(ItemStack matcher) {
        if (!isRarityMatcher(matcher)) {
            return "";
        }
        CompoundTag root = getCustomData(matcher);
        if (!root.contains(DATA_KEY, Tag.TAG_COMPOUND)) {
            return "";
        }
        return root.getCompound(DATA_KEY).getString(RARITY_KEY);
    }

    public static void setFromSample(ItemStack matcher, ItemStack sample) {
        if (!isRarityMatcher(matcher)) {
            return;
        }
        if (sample == null || sample.isEmpty()) {
            clear(matcher);
            return;
        }
        setRarityId(matcher, rarityId(sample.getRarity()));
    }

    private static void setRarityId(ItemStack matcher, String rarityId) {
        if (rarityId == null || rarityId.isEmpty()) {
            clear(matcher);
            return;
        }
        CompoundTag root = getCustomData(matcher);
        CompoundTag data = root.contains(DATA_KEY, Tag.TAG_COMPOUND)
                ? root.getCompound(DATA_KEY) : new CompoundTag();
        data.putString(RARITY_KEY, rarityId);
        root.put(DATA_KEY, data);
        matcher.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
    }

    public static void clear(ItemStack matcher) {
        if (!isRarityMatcher(matcher)) {
            return;
        }
        CompoundTag root = getCustomData(matcher);
        if (!root.contains(DATA_KEY, Tag.TAG_COMPOUND)) {
            return;
        }
        CompoundTag data = root.getCompound(DATA_KEY);
        data.remove(RARITY_KEY);
        if (data.isEmpty()) {
            root.remove(DATA_KEY);
        } else {
            root.put(DATA_KEY, data);
        }
        matcher.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
    }

    public static boolean matches(ItemStack matcher, ItemStack target) {
        if (!isRarityMatcher(matcher) || target == null || target.isEmpty()) {
            return false;
        }
        String selected = selectedRarityId(matcher);
        return !selected.isEmpty() && selected.equals(rarityId(target.getRarity()));
    }

    public static String rarityId(Rarity rarity) {
        if (rarity == null) {
            return "";
        }
        if (rarity == Rarity.COMMON) {
            return "minecraft:common";
        }
        if (rarity == Rarity.UNCOMMON) {
            return "minecraft:uncommon";
        }
        if (rarity == Rarity.RARE) {
            return "minecraft:rare";
        }
        if (rarity == Rarity.EPIC) {
            return "minecraft:epic";
        }
        return rarity.getSerializedName();
    }

    public static Component rarityComponent(String rarityId) {
        return switch (rarityId) {
            case "minecraft:common" -> Component.translatable("item.rarity.common");
            case "minecraft:uncommon" -> Component.translatable("item.rarity.uncommon");
            case "minecraft:rare" -> Component.translatable("item.rarity.rare");
            case "minecraft:epic" -> Component.translatable("item.rarity.epic");
            default -> Component.literal(rarityId);
        };
    }

    private static CompoundTag getCustomData(ItemStack matcher) {
        if (matcher == null || matcher.isEmpty()) {
            return new CompoundTag();
        }
        return matcher.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }
}
*///?} else {
/*package com.sophisticatedmatcher.util;

import com.sophisticatedmatcher.item.RarityMatcherItem;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CustomData;

// / ** Stores and evaluates the selected runtime item rarity. * /

public final class RarityMatcherData {
    private static final String DATA_KEY = "sophisticated_matcher";
    private static final String RARITY_KEY = "rarity";

    private RarityMatcherData() {
    }

    public static boolean isRarityMatcher(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() instanceof RarityMatcherItem;
    }

    public static String selectedRarityId(ItemStack matcher) {
        if (!isRarityMatcher(matcher)) {
            return "";
        }
        CompoundTag root = getCustomData(matcher);
        if (!root.contains(DATA_KEY)) {
            return "";
        }
        return root.getCompoundOrEmpty(DATA_KEY).getStringOr(RARITY_KEY, "");
    }

    public static void setFromSample(ItemStack matcher, ItemStack sample) {
        if (!isRarityMatcher(matcher)) {
            return;
        }
        if (sample == null || sample.isEmpty()) {
            clear(matcher);
            return;
        }
        setRarityId(matcher, rarityId(sample.getRarity()));
    }

    private static void setRarityId(ItemStack matcher, String rarityId) {
        if (rarityId == null || rarityId.isEmpty()) {
            clear(matcher);
            return;
        }
        CompoundTag root = getCustomData(matcher);
        CompoundTag data = root.contains(DATA_KEY) ? root.getCompoundOrEmpty(DATA_KEY) : new CompoundTag();
        data.putString(RARITY_KEY, rarityId);
        root.put(DATA_KEY, data);
        matcher.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
    }

    public static void clear(ItemStack matcher) {
        if (!isRarityMatcher(matcher)) {
            return;
        }
        CompoundTag root = getCustomData(matcher);
        if (!root.contains(DATA_KEY)) {
            return;
        }
        CompoundTag data = root.getCompoundOrEmpty(DATA_KEY);
        data.remove(RARITY_KEY);
        if (data.isEmpty()) {
            root.remove(DATA_KEY);
        } else {
            root.put(DATA_KEY, data);
        }
        matcher.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
    }

    public static boolean matches(ItemStack matcher, ItemStack target) {
        if (!isRarityMatcher(matcher) || target == null || target.isEmpty()) {
            return false;
        }
        String selected = selectedRarityId(matcher);
        return !selected.isEmpty() && selected.equals(rarityId(target.getRarity()));
    }

    // / **
//      * Component-map variant used by the Sophisticated Core filter hook, which receives
//      * the candidate item and its component map instead of a second item stack.
//      * /

    public static boolean matches(ItemStack matcher, Item item, DataComponentMap components) {
        if (!isRarityMatcher(matcher) || components == null) {
            return false;
        }
        String selected = selectedRarityId(matcher);
        if (selected.isEmpty()) {
            return false;
        }
        Rarity rarity = components.getOrDefault(DataComponents.RARITY, Rarity.COMMON);
        return selected.equals(rarityId(rarity));
    }

    public static String rarityId(Rarity rarity) {
        if (rarity == null) {
            return "";
        }
        if (rarity == Rarity.COMMON) {
            return "minecraft:common";
        }
        if (rarity == Rarity.UNCOMMON) {
            return "minecraft:uncommon";
        }
        if (rarity == Rarity.RARE) {
            return "minecraft:rare";
        }
        if (rarity == Rarity.EPIC) {
            return "minecraft:epic";
        }
        return rarity.getSerializedName();
    }

    public static Component rarityComponent(String rarityId) {
        return switch (rarityId) {
            case "minecraft:common" -> Component.translatable("item.rarity.common");
            case "minecraft:uncommon" -> Component.translatable("item.rarity.uncommon");
            case "minecraft:rare" -> Component.translatable("item.rarity.rare");
            case "minecraft:epic" -> Component.translatable("item.rarity.epic");
            default -> Component.literal(rarityId);
        };
    }

    private static CompoundTag getCustomData(ItemStack matcher) {
        if (matcher == null || matcher.isEmpty()) {
            return new CompoundTag();
        }
        return matcher.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
    }
}
*///?}
