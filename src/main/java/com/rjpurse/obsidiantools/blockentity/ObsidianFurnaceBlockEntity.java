package com.rjpurse.obsidiantools.blockentity;

import com.rjpurse.obsidiantools.menu.ObsidianFurnaceMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ObsidianFurnaceBlockEntity extends AbstractFurnaceBlockEntity {
    private static final int SPEED_MULTIPLIER = 4;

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

    public static void serverTick(
            Level level,
            BlockPos pos,
            BlockState state,
            ObsidianFurnaceBlockEntity blockEntity
    ) {
        int totalBefore = blockEntity.dataAccess.get(3);
        if (totalBefore > 50) {
            blockEntity.dataAccess.set(3, Math.max(1, totalBefore / SPEED_MULTIPLIER));
        }

        AbstractFurnaceBlockEntity.serverTick(level, pos, state, blockEntity);

        int totalAfter = blockEntity.dataAccess.get(3);
        if (totalAfter > 50) {
            blockEntity.dataAccess.set(3, Math.max(1, totalAfter / SPEED_MULTIPLIER));
        }
    }
}
