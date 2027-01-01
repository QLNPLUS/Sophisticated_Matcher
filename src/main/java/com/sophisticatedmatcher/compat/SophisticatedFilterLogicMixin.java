//? if forge {
package com.sophisticatedmatcher.compat;

import com.sophisticatedmatcher.item.MatcherItems;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicBase", remap = false)
public abstract class SophisticatedFilterLogicMixin {
    @Inject(method = "stackMatchesFilter", at = @At("HEAD"), cancellable = true, remap = false)
    private void sophisticatedMatcher$match(ItemStack stack, ItemStack filter, CallbackInfoReturnable<Boolean> callback) {
        if (MatcherItems.isMatcher(filter)) {
            callback.setReturnValue(MatcherItems.matches(filter, stack));
        }
    }
}
//?} elif <1.21.11 {
/*package com.sophisticatedmatcher.compat;

import com.sophisticatedmatcher.item.MatcherItems;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogic", remap = false)
public abstract class SophisticatedFilterLogicMixin {
    @Inject(method = "stackMatchesFilter", at = @At("HEAD"), cancellable = true, remap = false)
    private void sophisticatedMatcher$match(ItemStack stack, ItemStack filter, CallbackInfoReturnable<Boolean> callback) {
        if (MatcherItems.isMatcher(filter)) {
            callback.setReturnValue(MatcherItems.matches(filter, stack));
        }
    }
}
*///?} else {
/*package com.sophisticatedmatcher.compat;

import com.sophisticatedmatcher.item.MatcherItems;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogic", remap = false)
public abstract class SophisticatedFilterLogicMixin {
    @Inject(method = "stackMatchesFilter", at = @At("HEAD"), cancellable = true, remap = false)
    private void sophisticatedMatcher$match(ItemStack filter, Item item, int damageValue, boolean empty,
                                             DataComponentMap components, CallbackInfoReturnable<Boolean> callback) {
        if (MatcherItems.isMatcher(filter)) {
            callback.setReturnValue(!empty && MatcherItems.matches(filter, item, components));
        }
    }
}
*///?}
