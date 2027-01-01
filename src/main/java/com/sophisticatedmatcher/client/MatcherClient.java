//? if forge {
package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.registry.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = "sophisticated_matcher", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class MatcherClient {
    private MatcherClient() {
    }

    @SubscribeEvent
    public static void registerScreens(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenus.MATCHER.get(), MatcherEditorScreen::new);
            MenuScreens.register(ModMenus.MULTI.get(), MultiMatcherScreen::new);
            MenuScreens.register(ModMenus.RARITY.get(), RarityMatcherScreen::new);
        });
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.registry.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = "sophisticated_matcher", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class MatcherClient {
    private MatcherClient() {
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.MATCHER.get(), MatcherEditorScreen::new);
        event.register(ModMenus.MULTI.get(), MultiMatcherScreen::new);
        event.register(ModMenus.RARITY.get(), RarityMatcherScreen::new);
    }
}
*///?} else {
/*package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.registry.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = "sophisticated_matcher", value = Dist.CLIENT)
public final class MatcherClient {
    private MatcherClient() {
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.MATCHER.get(), MatcherEditorScreen::new);
        event.register(ModMenus.MULTI.get(), MultiMatcherScreen::new);
        event.register(ModMenus.RARITY.get(), RarityMatcherScreen::new);
    }
}
*///?}
