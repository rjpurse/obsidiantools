package com.rjpurse.obsidiantools.blockentity;

import com.rjpurse.obsidiantools.ObsidianTools;
import com.rjpurse.obsidiantools.block.ObsidianBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ObsidianBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, ObsidianTools.MOD_ID);

    public static final RegistryObject<BlockEntityType<ObsidianFurnaceBlockEntity>> OBSIDIAN_FURNACE =
            BLOCK_ENTITIES.register(
                    "obsidian_furnace",
                    () -> BlockEntityType.Builder.of(
                            ObsidianFurnaceBlockEntity::new,
                            ObsidianBlocks.OBSIDIAN_FURNACE.get()
                    ).build(null)
            );

    private ObsidianBlockEntities() {
    }
}
