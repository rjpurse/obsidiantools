package com.rjpurse.obsidiantools.client;

import com.rjpurse.obsidiantools.ObsidianTools;
import com.rjpurse.obsidiantools.menu.ObsidianFurnaceMenu;
import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen;
import net.minecraft.client.gui.screens.recipebook.SmeltingRecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class ObsidianFurnaceScreen extends AbstractFurnaceScreen<ObsidianFurnaceMenu> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(ObsidianTools.MOD_ID, "textures/gui/obsidian_furnace.png");

    public ObsidianFurnaceScreen(ObsidianFurnaceMenu menu, Inventory playerInventory, Component title) {
        super(menu, new SmeltingRecipeBookComponent(), playerInventory, title, TEXTURE);
    }
}
