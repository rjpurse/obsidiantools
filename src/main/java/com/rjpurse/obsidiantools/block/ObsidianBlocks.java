package com.rjpurse.obsidiantools.block;

import com.rjpurse.obsidiantools.ObsidianTools;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ObsidianBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ObsidianTools.MOD_ID);

    public static final RegistryObject<Block> OBSIDIAN_BRICK = BLOCKS.register(
            "obsidian_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .sound(SoundType.STONE))
    );

    public static final RegistryObject<Block> OBSIDIAN_FURNACE = BLOCKS.register(
            "obsidian_furnace",
            () -> new ObsidianFurnaceBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 1200.0F)
                    .lightLevel(state -> state.getValue(AbstractFurnaceBlock.LIT) ? 13 : 0))
    );

    public static final RegistryObject<Block> PIPE = BLOCKS.register(
            "pipe",
            () -> new PipeBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(2.0F, 6.0F)
                    .noOcclusion()
                    .sound(SoundType.METAL))
    );

    private ObsidianBlocks() {
    }
}
