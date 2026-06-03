package com.github.hannahsludge.mmcm.client.mixin.inventory_menu;

import com.github.hannahsludge.mmcm.MiningMastersCompanionMod;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(AbstractContainerScreen.class)
public class ContainerScreenMixin {
    // TODO: Make this mixin configurable via json.
    @Unique
    private static final List<Item> mmcm$cursorItemBlacklist = new ArrayList<>();

    static {
        mmcm$cursorItemBlacklist.add(Items.GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.RED_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.ORANGE_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.YELLOW_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.LIME_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.GREEN_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.CYAN_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.LIGHT_BLUE_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.BLUE_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.PURPLE_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.MAGENTA_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.PINK_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.BROWN_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.WHITE_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.LIGHT_GRAY_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.GRAY_STAINED_GLASS_PANE);
        mmcm$cursorItemBlacklist.add(Items.BLACK_STAINED_GLASS_PANE);

    };
    @Inject(method = "slotClicked", at = @At("HEAD"), cancellable = true)
    void preventGlassPaneClick(Slot slot, int i, int j, ClickType clickType, CallbackInfo ci) {
        MiningMastersCompanionMod.LOGGER.info("TESTING...");
        if (slot != null && slot.hasItem()) {
           for (Item itemType : mmcm$cursorItemBlacklist) {
               if (slot.container.countItem(itemType) > 0) {
                   MiningMastersCompanionMod.LOGGER.info("Item Pickup Cancelled!");
                   ci.cancel();
                   return;
               }
           }
        }
    }
}
