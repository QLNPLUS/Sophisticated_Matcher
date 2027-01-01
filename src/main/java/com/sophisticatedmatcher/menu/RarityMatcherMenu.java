//? if forge {
package com.sophisticatedmatcher.menu;

import com.sophisticatedmatcher.item.MatcherItems;
import com.sophisticatedmatcher.item.RarityMatcherItem;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class RarityMatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);
    private final Player player;

    public RarityMatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.RARITY.get(), containerId);
        player = inventory.player;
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

    public String selectedRarityId() {
        return RarityMatcherData.selectedRarityId(findRarityMatcher(player));
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (clickType == ClickType.PICKUP && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            } else if (clickType == ClickType.PICKUP && button == 0 && carried.isEmpty()
                    && (!previewStack().isEmpty() || !selectedRarityId().isEmpty())) {
                preview.setItem(0, ItemStack.EMPTY);
                clearSelection();
                broadcastChanges();
                return;
            } else if (clickType == ClickType.QUICK_CRAFT && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            }
        }
        super.clicked(slotId, button, clickType, player);
    }

    private void saveSample(ItemStack sample) {
        if (player.level().isClientSide) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.setFromSample(matcher, sample);
            player.getInventory().setChanged();
        }
    }

    private void clearSelection() {
        if (player.level().isClientSide) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.clear(matcher);
            player.getInventory().setChanged();
        }
    }

    public static ItemStack findRarityMatcher(Player player) {
        if (RarityMatcherItem.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (RarityMatcherItem.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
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
            ItemStack sample = source.copyWithCount(1);
            preview.setItem(0, sample);
            saveSample(sample);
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

    private static final class PreviewSlot extends Slot {
        private PreviewSlot(Container container, int slot, int x, int y) {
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
import com.sophisticatedmatcher.item.RarityMatcherItem;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class RarityMatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);
    private final Player player;

    public RarityMatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.RARITY.get(), containerId);
        player = inventory.player;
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

    public String selectedRarityId() {
        return RarityMatcherData.selectedRarityId(findRarityMatcher(player));
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (clickType == ClickType.PICKUP && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            } else if (clickType == ClickType.PICKUP && button == 0 && carried.isEmpty()
                    && (!previewStack().isEmpty() || !selectedRarityId().isEmpty())) {
                preview.setItem(0, ItemStack.EMPTY);
                clearSelection();
                broadcastChanges();
                return;
            } else if (clickType == ClickType.QUICK_CRAFT && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            }
        }
        super.clicked(slotId, button, clickType, player);
    }

    private void saveSample(ItemStack sample) {
        if (player.level().isClientSide) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.setFromSample(matcher, sample);
            player.getInventory().setChanged();
        }
    }

    private void clearSelection() {
        if (player.level().isClientSide) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.clear(matcher);
            player.getInventory().setChanged();
        }
    }

    public static ItemStack findRarityMatcher(Player player) {
        if (RarityMatcherItem.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (RarityMatcherItem.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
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
            ItemStack sample = source.copyWithCount(1);
            preview.setItem(0, sample);
            saveSample(sample);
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

    private static final class PreviewSlot extends Slot {
        private PreviewSlot(Container container, int slot, int x, int y) {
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
import com.sophisticatedmatcher.item.RarityMatcherItem;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class RarityMatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);
    private final Player player;

    public RarityMatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.RARITY.get(), containerId);
        player = inventory.player;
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

    public String selectedRarityId() {
        return RarityMatcherData.selectedRarityId(findRarityMatcher(player));
    }

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (clickType == ClickType.PICKUP && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            } else if (clickType == ClickType.PICKUP && button == 0 && carried.isEmpty()
                    && (!previewStack().isEmpty() || !selectedRarityId().isEmpty())) {
                preview.setItem(0, ItemStack.EMPTY);
                clearSelection();
                broadcastChanges();
                return;
            } else if (clickType == ClickType.QUICK_CRAFT && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            }
        }
        super.clicked(slotId, button, clickType, player);
    }

    private void saveSample(ItemStack sample) {
        if (player.level().isClientSide()) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.setFromSample(matcher, sample);
            player.getInventory().setChanged();
        }
    }

    private void clearSelection() {
        if (player.level().isClientSide()) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.clear(matcher);
            player.getInventory().setChanged();
        }
    }

    public static ItemStack findRarityMatcher(Player player) {
        if (RarityMatcherItem.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (RarityMatcherItem.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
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
            ItemStack sample = source.copyWithCount(1);
            preview.setItem(0, sample);
            saveSample(sample);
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

    private static final class PreviewSlot extends Slot {
        private PreviewSlot(Container container, int slot, int x, int y) {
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
import com.sophisticatedmatcher.item.RarityMatcherItem;
import com.sophisticatedmatcher.registry.ModMenus;
import com.sophisticatedmatcher.util.RarityMatcherData;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class RarityMatcherMenu extends AbstractContainerMenu {
    private static final int PREVIEW_SLOT = 0;
    private static final int PLAYER_SLOT_START = 1;

    private final SimpleContainer preview = new SimpleContainer(1);
    private final Player player;

    public RarityMatcherMenu(int containerId, Inventory inventory) {
        super(ModMenus.RARITY.get(), containerId);
        player = inventory.player;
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

    public String selectedRarityId() {
        return RarityMatcherData.selectedRarityId(findRarityMatcher(player));
    }

    @Override
    public void clicked(int slotId, int button, ContainerInput clickType, Player player) {
        if (slotId == PREVIEW_SLOT) {
            ItemStack carried = getCarried();
            if (clickType == ContainerInput.PICKUP && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            } else if (clickType == ContainerInput.PICKUP && button == 0 && carried.isEmpty()
                    && (!previewStack().isEmpty() || !selectedRarityId().isEmpty())) {
                preview.setItem(0, ItemStack.EMPTY);
                clearSelection();
                broadcastChanges();
                return;
            } else if (clickType == ContainerInput.QUICK_CRAFT && !carried.isEmpty()) {
                Slot previewSlot = slots.get(PREVIEW_SLOT);
                if (previewSlot.mayPlace(carried)) {
                    ItemStack sample = carried.copyWithCount(1);
                    preview.setItem(0, sample);
                    saveSample(sample);
                    broadcastChanges();
                    return;
                }
            }
        }
        super.clicked(slotId, button, clickType, player);
    }

    private void saveSample(ItemStack sample) {
        if (player.level().isClientSide()) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.setFromSample(matcher, sample);
            player.getInventory().setChanged();
        }
    }

    private void clearSelection() {
        if (player.level().isClientSide()) {
            return;
        }
        ItemStack matcher = findRarityMatcher(player);
        if (matcher != null) {
            RarityMatcherData.clear(matcher);
            player.getInventory().setChanged();
        }
    }

    public static ItemStack findRarityMatcher(Player player) {
        if (RarityMatcherItem.isMatcher(player.getMainHandItem())) {
            return player.getMainHandItem();
        }
        if (RarityMatcherItem.isMatcher(player.getOffhandItem())) {
            return player.getOffhandItem();
        }
        return null;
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
            ItemStack sample = source.copyWithCount(1);
            preview.setItem(0, sample);
            saveSample(sample);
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

    private static final class PreviewSlot extends Slot {
        private PreviewSlot(Container container, int slot, int x, int y) {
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
