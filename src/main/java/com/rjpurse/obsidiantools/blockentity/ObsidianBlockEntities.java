package com.rjpurse.obsidiantools.blockentity;

import com.rjpurse.obsidiantools.ObsidianTools;
import com.rjpurse.obsidiantools.block.ObsidianBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ObsidianBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ObsidianTools.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ObsidianFurnaceBlockEntity>> OBSIDIAN_FURNACE =
            BLOCK_ENTITIES.register(
                    "obsidian_furnace",
                    () -> new BlockEntityType<>(
                            ObsidianFurnaceBlockEntity::new,
                            ObsidianBlocks.OBSIDIAN_FURNACE.get()
                    )
            );

    private ObsidianBlockEntities() {
    }
}
