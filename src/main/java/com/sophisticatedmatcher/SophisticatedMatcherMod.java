//? if forge {
package com.sophisticatedmatcher;

import com.sophisticatedmatcher.registry.ModCreativeTabs;
import com.sophisticatedmatcher.registry.ModItems;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.creative.CreativeTabCompat;
import com.sophisticatedmatcher.network.MatcherNetwork;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SophisticatedMatcherMod.MOD_ID)
public final class SophisticatedMatcherMod {
    public static final String MOD_ID = "sophisticated_matcher";

    public SophisticatedMatcherMod() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        modEventBus.addListener(CreativeTabCompat::addItems);
        MatcherNetwork.init();
        ModLoadingContext.get().registerConfig(
                ModConfig.Type.CLIENT, MatcherConfig.SPEC, "sophisticated_matcher-client.toml");
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher;

import com.sophisticatedmatcher.creative.CreativeTabCompat;
import com.sophisticatedmatcher.network.MatcherNetwork;
import com.sophisticatedmatcher.registry.ModCreativeTabs;
import com.sophisticatedmatcher.registry.ModItems;
import com.sophisticatedmatcher.registry.ModMenus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.Mod;

@Mod(SophisticatedMatcherMod.MOD_ID)
public final class SophisticatedMatcherMod {
    public static final String MOD_ID = "sophisticated_matcher";

    public SophisticatedMatcherMod(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        modEventBus.addListener(CreativeTabCompat::addItems);
        modEventBus.addListener(MatcherNetwork::register);
        modContainer.registerConfig(
                ModConfig.Type.CLIENT, MatcherConfig.SPEC, "sophisticated_matcher-client.toml");
    }
}
*///?} else {
/*package com.sophisticatedmatcher;

import com.sophisticatedmatcher.creative.CreativeTabCompat;
import com.sophisticatedmatcher.network.MatcherNetwork;
import com.sophisticatedmatcher.registry.ModCreativeTabs;
import com.sophisticatedmatcher.registry.ModItems;
import com.sophisticatedmatcher.registry.ModMenus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.Mod;

@Mod(SophisticatedMatcherMod.MOD_ID)
public final class SophisticatedMatcherMod {
    public static final String MOD_ID = "sophisticated_matcher";

    public SophisticatedMatcherMod(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        modEventBus.addListener(CreativeTabCompat::addItems);
        modEventBus.addListener(MatcherNetwork::register);
        modContainer.registerConfig(
                ModConfig.Type.CLIENT, MatcherConfig.SPEC, "sophisticated_matcher-client.toml");
    }
}
*///?}
