package com.rjpurse.obsidiantools.menu;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.item.crafting.RecipePropertySet;

public class ObsidianFurnaceMenu extends AbstractFurnaceMenu {
    public ObsidianFurnaceMenu(int containerId, Inventory playerInventory) {
        super(
                ObsidianMenus.OBSIDIAN_FURNACE.get(),
                RecipePropertySet.FURNACE_INPUT,
                RecipeBookType.FURNACE,
                containerId,
                playerInventory
        );
    }

    public ObsidianFurnaceMenu(
            int containerId,
            Inventory playerInventory,
            Container container,
            ContainerData data
    ) {
        super(
                ObsidianMenus.OBSIDIAN_FURNACE.get(),
                RecipePropertySet.FURNACE_INPUT,
                RecipeBookType.FURNACE,
                containerId,
                playerInventory,
                container,
                data
        );
    }
}
