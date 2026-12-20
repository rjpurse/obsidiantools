package com.rjpurse.obsidiantools.blockentity;

import com.rjpurse.obsidiantools.menu.ObsidianFurnaceMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ObsidianFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    private static final float SPEED_MULTIPLIER = 4.0F;

    public ObsidianFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(ObsidianBlockEntities.OBSIDIAN_FURNACE.get(), pos, state, RecipeType.SMELTING);
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.obsidiantools.obsidian_furnace");
    }

    @Override
    protected AbstractContainerMenu createMenu(int containerId, Inventory playerInventory) {
        return new ObsidianFurnaceMenu(containerId, playerInventory, this, this.dataAccess);
    }

    @Override
    protected float getSpeedMultiplier(ServerLevel level, ItemStack fuelItem) {
        return super.getSpeedMultiplier(level, fuelItem) * SPEED_MULTIPLIER;
    }
}
