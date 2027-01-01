//? if forge {
package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class RarityMatcherScreen extends AbstractContainerScreen<RarityMatcherMenu> {
    private static final ResourceLocation BACKGROUND = new ResourceLocation(
            SophisticatedMatcherMod.MOD_ID, "textures/gui/background.png");

    public RarityMatcherScreen(RarityMatcherMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(BACKGROUND, leftPos, topPos, 0, 0, imageWidth, imageHeight,
                imageWidth, imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 8, 6, 0xFF404040, false);
        String rarityId = menu.selectedRarityId();
        String prefix = "gui." + SophisticatedMatcherMod.MOD_ID + ".";
        if (!rarityId.isEmpty()) {
            Component selected = Component.translatable(prefix + "rarity_selected",
                    RarityMatcherData.rarityComponent(rarityId));
            graphics.drawString(font, font.plainSubstrByWidth(selected.getString(), 118),
                    50, 24, 0xFF555555, false);
        }

        String firstHint = rarityId.isEmpty() ? "rarity_place_sample" : "rarity_change_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + firstHint).getString(), 160),
                8, 48, 0xFF777777, false);
        String secondHint = rarityId.isEmpty() ? "rarity_shift_hint" : "rarity_clear_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + secondHint).getString(), 160),
                8, 58, 0xFF777777, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class RarityMatcherScreen extends AbstractContainerScreen<RarityMatcherMenu> {
    private static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath(
            SophisticatedMatcherMod.MOD_ID, "textures/gui/background.png");

    public RarityMatcherScreen(RarityMatcherMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(BACKGROUND, leftPos, topPos, 0, 0, imageWidth, imageHeight,
                imageWidth, imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 8, 6, 0xFF404040, false);
        String rarityId = menu.selectedRarityId();
        String prefix = "gui." + SophisticatedMatcherMod.MOD_ID + ".";
        if (!rarityId.isEmpty()) {
            Component selected = Component.translatable(prefix + "rarity_selected",
                    RarityMatcherData.rarityComponent(rarityId));
            graphics.drawString(font, font.plainSubstrByWidth(selected.getString(), 118),
                    50, 24, 0xFF555555, false);
        }

        String firstHint = rarityId.isEmpty() ? "rarity_place_sample" : "rarity_change_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + firstHint).getString(), 160),
                8, 48, 0xFF777777, false);
        String secondHint = rarityId.isEmpty() ? "rarity_shift_hint" : "rarity_clear_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + secondHint).getString(), 160),
                8, 58, 0xFF777777, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
*///?} elif <1.21.11 {
/*package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class RarityMatcherScreen extends AbstractContainerScreen<RarityMatcherMenu> {
    private static final ResourceLocation BACKGROUND = ResourceLocation.fromNamespaceAndPath(
            SophisticatedMatcherMod.MOD_ID, "textures/gui/background.png");

    public RarityMatcherScreen(RarityMatcherMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, leftPos, topPos, 0, 0, imageWidth, imageHeight,
                imageWidth, imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 8, 6, 0xFF404040, false);
        String rarityId = menu.selectedRarityId();
        String prefix = "gui." + SophisticatedMatcherMod.MOD_ID + ".";
        if (!rarityId.isEmpty()) {
            Component selected = Component.translatable(prefix + "rarity_selected",
                    RarityMatcherData.rarityComponent(rarityId));
            graphics.drawString(font, font.plainSubstrByWidth(selected.getString(), 118),
                    50, 24, 0xFF555555, false);
        }

        String firstHint = rarityId.isEmpty() ? "rarity_place_sample" : "rarity_change_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + firstHint).getString(), 160),
                8, 48, 0xFF777777, false);
        String secondHint = rarityId.isEmpty() ? "rarity_shift_hint" : "rarity_clear_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + secondHint).getString(), 160),
                8, 58, 0xFF777777, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
*///?} elif <26 {
/*package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public final class RarityMatcherScreen extends AbstractContainerScreen<RarityMatcherMenu> {
    private static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(
            SophisticatedMatcherMod.MOD_ID, "textures/gui/background.png");

    public RarityMatcherScreen(RarityMatcherMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, leftPos, topPos, 0, 0, imageWidth, imageHeight,
                imageWidth, imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 8, 6, 0xFF404040, false);
        String rarityId = menu.selectedRarityId();
        String prefix = "gui." + SophisticatedMatcherMod.MOD_ID + ".";
        if (!rarityId.isEmpty()) {
            Component selected = Component.translatable(prefix + "rarity_selected",
                    RarityMatcherData.rarityComponent(rarityId));
            graphics.drawString(font, font.plainSubstrByWidth(selected.getString(), 118),
                    50, 24, 0xFF555555, false);
        }

        String firstHint = rarityId.isEmpty() ? "rarity_place_sample" : "rarity_change_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + firstHint).getString(), 160),
                8, 48, 0xFF777777, false);
        String secondHint = rarityId.isEmpty() ? "rarity_shift_hint" : "rarity_clear_hint";
        graphics.drawString(font,
                font.plainSubstrByWidth(Component.translatable(prefix + secondHint).getString(), 160),
                8, 58, 0xFF777777, false);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
*///?} else {
/*package com.sophisticatedmatcher.client;

import com.sophisticatedmatcher.SophisticatedMatcherMod;
import com.sophisticatedmatcher.menu.RarityMatcherMenu;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public final class RarityMatcherScreen extends AbstractContainerScreen<RarityMatcherMenu> {
    private static final Identifier BACKGROUND = Identifier.fromNamespaceAndPath(
            SophisticatedMatcherMod.MOD_ID, "textures/gui/background.png");

    public RarityMatcherScreen(RarityMatcherMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 166);
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, leftPos, topPos, 0, 0,
                imageWidth, imageHeight, imageWidth, imageHeight);
        graphics.nextStratum();
        super.extractContents(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        graphics.text(font, title, 8, 6, 0xFF404040, false);
        String rarityId = menu.selectedRarityId();
        String prefix = "gui." + SophisticatedMatcherMod.MOD_ID + ".";
        if (!rarityId.isEmpty()) {
            Component selected = Component.translatable(prefix + "rarity_selected",
                    RarityMatcherData.rarityComponent(rarityId));
            graphics.text(font, font.plainSubstrByWidth(selected.getString(), 118),
                    50, 24, 0xFF555555, false);
        }

        String firstHint = rarityId.isEmpty() ? "rarity_place_sample" : "rarity_change_hint";
        graphics.text(font,
                font.plainSubstrByWidth(Component.translatable(prefix + firstHint).getString(), 160),
                8, 48, 0xFF777777, false);
        String secondHint = rarityId.isEmpty() ? "rarity_shift_hint" : "rarity_clear_hint";
        graphics.text(font,
                font.plainSubstrByWidth(Component.translatable(prefix + secondHint).getString(), 160),
                8, 58, 0xFF777777, false);
    }
}
*///?}
