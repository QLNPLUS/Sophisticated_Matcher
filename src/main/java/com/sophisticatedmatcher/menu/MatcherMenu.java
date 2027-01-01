//? if forge {
package com.sophisticatedmatcher.menu;

import com.sophisticatedmatcher.item.MatcherItems;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class MatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);

    public MatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.MATCHER.get(), containerId);
        addSlot(new PreviewSlot(preview, 0, 21, 20));
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(inventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }

    public ItemStack previewStack() {
        return preview.getItem(0);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (!carried.isEmpty() && slots.get(PREVIEW_SLOT).mayPlace(carried)) {
                preview.setItem(0, carried.copyWithCount(1));
                broadcastChanges();
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index == PREVIEW_SLOT) {
            return ItemStack.EMPTY;
        }
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack source = slot.getItem();
        if (slots.get(PREVIEW_SLOT).mayPlace(source)) {
            preview.setItem(0, source.copyWithCount(1));
            broadcastChanges();
            return ItemStack.EMPTY;
        }
        ItemStack copy = source.copy();
        if (index < PLAYER_SLOT_START + 36) {
            if (!moveItemStackTo(source, PLAYER_SLOT_START, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(source, PLAYER_SLOT_START, PLAYER_SLOT_START + 36, false)) {
            return ItemStack.EMPTY;
        }
        if (source.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    public static ItemStack findMatcher(Player player) {
        if (MatcherItems.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (MatcherItems.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
    }

    private static final class PreviewSlot extends Slot {
        public PreviewSlot(Container container, int slot, int x, int y) {
            super(container, slot, x, y);
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return !stack.isEmpty() && !MatcherItems.isMatcher(stack);
        }

        @Override
        public boolean isHighlightable() {
            return false;
        }
    }
}
//?} elif <1.21.2 {
/*package com.sophisticatedmatcher.menu;

import com.sophisticatedmatcher.item.MatcherItems;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class MatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);

    public MatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.MATCHER.get(), containerId);
        Player player = inventory.player;
        ItemStack matcher = findMatcher(player);
        if (matcher != null) {
            ItemStack savedPreview = MatcherData.preview(matcher, player.level().registryAccess());
            if (!savedPreview.isEmpty()) {
                preview.setItem(0, savedPreview.copyWithCount(1));
            }
        }
        addSlot(new PreviewSlot(preview, 0, 21, 20));
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(inventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }

    public ItemStack previewStack() {
        return preview.getItem(0);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (!carried.isEmpty() && !MatcherItems.isMatcher(carried)) {
                preview.setItem(0, carried.copyWithCount(1));
                broadcastChanges();
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index == PREVIEW_SLOT) {
            return ItemStack.EMPTY;
        }
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack source = slot.getItem();
        ItemStack copy = source.copy();
        if (index < PLAYER_SLOT_START + 36) {
            if (!moveItemStackTo(source, PLAYER_SLOT_START, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(source, PLAYER_SLOT_START, PLAYER_SLOT_START + 36, false)) {
            return ItemStack.EMPTY;
        }
        if (source.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    public static ItemStack findMatcher(Player player) {
        if (MatcherItems.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (MatcherItems.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
    }

    private static final class PreviewSlot extends Slot {
        public PreviewSlot(Container container, int slot, int x, int y) {
            super(container, slot, x, y);
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return !stack.isEmpty() && !MatcherItems.isMatcher(stack);
        }

        @Override
        public boolean isHighlightable() {
            return false;
        }
    }
}
*///?} elif <26 {
/*package com.sophisticatedmatcher.menu;

import com.sophisticatedmatcher.item.MatcherItems;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class MatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);

    public MatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.MATCHER.get(), containerId);
        Player player = inventory.player;
        ItemStack matcher = findMatcher(player);
        if (matcher != null) {
            ItemStack savedPreview = MatcherData.preview(matcher, player.level().registryAccess());
            if (!savedPreview.isEmpty()) {
                preview.setItem(0, savedPreview.copyWithCount(1));
            }
        }
        addSlot(new PreviewSlot(preview, 0, 21, 20));
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(inventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }

    public ItemStack previewStack() {
        return preview.getItem(0);
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (!carried.isEmpty() && !MatcherItems.isMatcher(carried)) {
                preview.setItem(0, carried.copyWithCount(1));
                broadcastChanges();
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index == PREVIEW_SLOT) {
            return ItemStack.EMPTY;
        }
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack source = slot.getItem();
        ItemStack copy = source.copy();
        if (index < PLAYER_SLOT_START + 36) {
            if (!moveItemStackTo(source, PLAYER_SLOT_START, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(source, PLAYER_SLOT_START, PLAYER_SLOT_START + 36, false)) {
            return ItemStack.EMPTY;
        }
        if (source.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    public static ItemStack findMatcher(Player player) {
        if (MatcherItems.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (MatcherItems.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
    }

    private static final class PreviewSlot extends Slot {
        public PreviewSlot(Container container, int slot, int x, int y) {
            super(container, slot, x, y);
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return !stack.isEmpty() && !MatcherItems.isMatcher(stack);
        }

        @Override
        public boolean isHighlightable() {
            return false;
        }
    }
}
*///?} else {
/*package com.sophisticatedmatcher.menu;

import com.sophisticatedmatcher.item.MatcherItems;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.MatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class MatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);

    public MatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.MATCHER.get(), containerId);
        Player player = inventory.player;
        ItemStack matcher = findMatcher(player);
        if (matcher != null) {
            ItemStack savedPreview = MatcherData.preview(matcher, player.level().registryAccess());
            if (!savedPreview.isEmpty()) {
                preview.setItem(0, savedPreview.copyWithCount(1));
            }
        }
        addSlot(new PreviewSlot(preview, 0, 21, 20));
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(inventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }

    public ItemStack previewStack() {
        return preview.getItem(0);
    }

    @Override
    public void clicked(int slotId, int button, ContainerInput clickType, Player player) {
        if (slotId == PREVIEW_SLOT && clickType == ContainerInput.PICKUP) {
            ItemStack carried = getCarried();
            if (!carried.isEmpty() && !MatcherItems.isMatcher(carried)) {
                preview.setItem(0, carried.copyWithCount(1));
                broadcastChanges();
            }
            return;
        }
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        if (index == PREVIEW_SLOT) {
            return ItemStack.EMPTY;
        }
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack source = slot.getItem();
        ItemStack copy = source.copy();
        if (index < PLAYER_SLOT_START + 36) {
            if (!moveItemStackTo(source, PLAYER_SLOT_START, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!moveItemStackTo(source, PLAYER_SLOT_START, PLAYER_SLOT_START + 36, false)) {
            return ItemStack.EMPTY;
        }
        if (source.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    public static ItemStack findMatcher(Player player) {
        if (MatcherItems.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (MatcherItems.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
    }

    private static final class PreviewSlot extends Slot {
        public PreviewSlot(Container container, int slot, int x, int y) {
            super(container, slot, x, y);
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return !stack.isEmpty() && !MatcherItems.isMatcher(stack);
        }

        @Override
        public boolean isHighlightable() {
            return false;
        }
    }
}
*///?}
