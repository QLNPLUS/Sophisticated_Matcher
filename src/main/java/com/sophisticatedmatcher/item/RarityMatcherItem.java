//? if forge {
package com.sophisticatedmatcher.item;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public final class RarityMatcherItem extends Item {
    public RarityMatcherItem(Properties properties) {
        super(properties);
    }

    public static boolean isMatcher(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() instanceof RarityMatcherItem;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            MenuProvider provider = new SimpleMenuProvider(
                    (id, inventory, ignored) -> new RarityMatcherMenu(id, inventory),
                    Component.translatable("container." + SophisticatedMatcherMod.MOD_ID + ".rarity_matcher"));
            player.openMenu(provider);
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        String rarityId = RarityMatcherData.selectedRarityId(stack);
        if (rarityId.isEmpty()) {
            tooltip.add(Component.translatable("tooltip." + SophisticatedMatcherMod.MOD_ID + ".rarity_empty")
                    .withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.add(Component.translatable("tooltip." + SophisticatedMatcherMod.MOD_ID + ".rarity_selected",
                            RarityMatcherData.rarityComponent(rarityId))
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.item;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public final class RarityMatcherItem extends Item {
    public RarityMatcherItem(Properties properties) {
        super(properties);
    }

    public static boolean isMatcher(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() instanceof RarityMatcherItem;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            MenuProvider provider = new SimpleMenuProvider(
                    (id, inventory, ignored) -> new RarityMatcherMenu(id, inventory),
                    Component.translatable("container." + SophisticatedMatcherMod.MOD_ID + ".rarity_matcher"));
            player.openMenu(provider);
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        String rarityId = RarityMatcherData.selectedRarityId(stack);
        if (rarityId.isEmpty()) {
            tooltip.add(Component.translatable("tooltip." + SophisticatedMatcherMod.MOD_ID + ".rarity_empty")
                    .withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.add(Component.translatable("tooltip." + SophisticatedMatcherMod.MOD_ID + ".rarity_selected",
                            RarityMatcherData.rarityComponent(rarityId))
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
*///?} else {
/*package com.sophisticatedmatcher.item;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.function.Consumer;

public final class RarityMatcherItem extends Item {
    public RarityMatcherItem(Properties properties) {
        super(properties);
    }

    public static boolean isMatcher(ItemStack stack) {
        return stack != null && !stack.isEmpty() && stack.getItem() instanceof RarityMatcherItem;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            MenuProvider provider = new SimpleMenuProvider(
                    (id, inventory, ignored) -> new RarityMatcherMenu(id, inventory),
                    Component.translatable("container." + SophisticatedMatcherMod.MOD_ID + ".rarity_matcher"));
            player.openMenu(provider);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);
        String rarityId = RarityMatcherData.selectedRarityId(stack);
        if (rarityId.isEmpty()) {
            tooltip.accept(Component.translatable("tooltip." + SophisticatedMatcherMod.MOD_ID + ".rarity_empty")
                    .withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.accept(Component.translatable("tooltip." + SophisticatedMatcherMod.MOD_ID + ".rarity_selected",
                            RarityMatcherData.rarityComponent(rarityId))
                    .withStyle(ChatFormatting.GRAY));
        }
    }
}
*///?}
