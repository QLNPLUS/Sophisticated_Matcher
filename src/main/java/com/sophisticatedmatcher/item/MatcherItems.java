//? if forge {
package com.sophisticatedmatcher.item;

import com.sophisticatedmatcher.util.MatcherData;
import com.sophisticatedmatcher.util.MultiMatcherData;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.world.item.ItemStack;

/** Dispatches filter matching to the supported matcher item types. */
public final class MatcherItems {
    private MatcherItems() {
    }

    public static boolean isMatcher(ItemStack stack) {
        return NbtMatcherItem.isMatcher(stack)
                || MultiMatcherData.isMultiMatcher(stack)
                || RarityMatcherData.isRarityMatcher(stack);
    }

    public static boolean matches(ItemStack filter, ItemStack target) {
        if (RarityMatcherData.isRarityMatcher(filter)) {
            return RarityMatcherData.matches(filter, target);
        }
        if (MultiMatcherData.isMultiMatcher(filter)) {
            return MultiMatcherData.matches(filter, target);
        }
        if (NbtMatcherItem.isMatcher(filter)) {
            return MatcherData.matches(filter, target);
        }
        return false;
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.item;

import com.sophisticatedmatcher.util.MatcherData;
import com.sophisticatedmatcher.util.MultiMatcherData;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.world.item.ItemStack;

// / ** Dispatches filter matching to the single- or multi-rule matcher item. * /

public final class MatcherItems {
    private MatcherItems() {
    }

    public static boolean isMatcher(ItemStack stack) {
        return NbtMatcherItem.isMatcher(stack) || MultiMatcherData.isMultiMatcher(stack)
                || RarityMatcherData.isRarityMatcher(stack);
    }

    public static boolean matches(ItemStack filter, ItemStack target) {
        if (RarityMatcherData.isRarityMatcher(filter)) {
            return RarityMatcherData.matches(filter, target);
        }
        if (MultiMatcherData.isMultiMatcher(filter)) {
            return MultiMatcherData.matches(filter, target);
        }
        if (NbtMatcherItem.isMatcher(filter)) {
            return MatcherData.matches(filter, target);
        }
        return false;
    }
}
*///?} else {
/*package com.sophisticatedmatcher.item;

import com.sophisticatedmatcher.util.MatcherData;
import com.sophisticatedmatcher.util.MultiMatcherData;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// / ** Dispatches filter matching to the single- or multi-rule matcher item. * /

public final class MatcherItems {
    private MatcherItems() {
    }

    public static boolean isMatcher(ItemStack stack) {
        return NbtMatcherItem.isMatcher(stack) || MultiMatcherData.isMultiMatcher(stack)
                || RarityMatcherData.isRarityMatcher(stack);
    }

    public static boolean matches(ItemStack filter, ItemStack target) {
        if (RarityMatcherData.isRarityMatcher(filter)) {
            return RarityMatcherData.matches(filter, target);
        }
        if (MultiMatcherData.isMultiMatcher(filter)) {
            return MultiMatcherData.matches(filter, target);
        }
        if (NbtMatcherItem.isMatcher(filter)) {
            return MatcherData.matches(filter, target);
        }
        return false;
    }

    // / **
//      * Dispatch for the Sophisticated Core filter hook on this branch, which passes the
//      * candidate item and its component map instead of a second item stack.
//      * /

    public static boolean matches(ItemStack filter, Item item, DataComponentMap components) {
        if (RarityMatcherData.isRarityMatcher(filter)) {
            return RarityMatcherData.matches(filter, item, components);
        }
        if (MultiMatcherData.isMultiMatcher(filter)) {
            return MultiMatcherData.matches(filter, item, components);
        }
        if (NbtMatcherItem.isMatcher(filter)) {
            return MatcherData.matches(filter, item, components);
        }
        return false;
    }
}
*///?}
