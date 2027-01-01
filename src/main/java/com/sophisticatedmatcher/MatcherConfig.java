//? if forge {
package com.sophisticatedmatcher;

import net.minecraftforge.common.ForgeConfigSpec;

/** Client-only options for tools used while arranging the matcher screen. */
public final class MatcherConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue ENABLE_LAYOUT_DEBUG = BUILDER
            .comment("Start the F8 GUI layout editor enabled; F8 toggles it while a screen is open.")
            .define("enableLayoutDebug", false);

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    private MatcherConfig() {
    }

    public static boolean layoutDebugEnabledByDefault() {
        return ENABLE_LAYOUT_DEBUG.get();
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher;

import net.neoforged.neoforge.common.ModConfigSpec;

// / ** Client-only options for tools used while arranging the matcher screen. * /

public final class MatcherConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE_LAYOUT_DEBUG = BUILDER
            .comment("Start the F8 GUI layout editor enabled; F8 toggles it while a screen is open.")
            .define("enableLayoutDebug", false);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private MatcherConfig() {
    }

    public static boolean layoutDebugEnabledByDefault() {
        return ENABLE_LAYOUT_DEBUG.get();
    }
}
*///?} else {
/*package com.sophisticatedmatcher;

import net.neoforged.neoforge.common.ModConfigSpec;

// / ** Client-only options for tools used while arranging the matcher screen. * /

public final class MatcherConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLE_LAYOUT_DEBUG = BUILDER
            .comment("Start the F8 GUI layout editor enabled; F8 toggles it while a screen is open.")
            .define("enableLayoutDebug", false);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private MatcherConfig() {
    }

    public static boolean layoutDebugEnabledByDefault() {
        return ENABLE_LAYOUT_DEBUG.get();
    }
}
*///?}
