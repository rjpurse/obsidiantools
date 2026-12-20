package com.rjpurse.obsidiantools.block;

import com.rjpurse.obsidiantools.ObsidianTools;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ObsidianBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ObsidianTools.MOD_ID);

    public static final DeferredBlock<Block> OBSIDIAN_BRICK = BLOCKS.registerSimpleBlock(
            "obsidian_brick",
            props -> props
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(50.0F, 1200.0F)
                    .sound(BlockSoundSets.STONE)
    );

    public static final DeferredBlock<ObsidianFurnaceBlock> OBSIDIAN_FURNACE = BLOCKS.registerBlock(
            "obsidian_furnace",
            ObsidianFurnaceBlock::new,
            props -> props
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(5.0F, 1200.0F)
                    .lightLevel(state -> state.getValue(AbstractFurnaceBlock.LIT) ? 13 : 0)
    );

    public static final DeferredBlock<PipeBlock> PIPE = BLOCKS.registerBlock(
            "pipe",
            PipeBlock::new,
            props -> props
                    .mapColor(MapColor.METAL)
                    .strength(2.0F, 6.0F)
                    .noOcclusion()
                    .sound(BlockSoundSets.METAL)
    );

    private ObsidianBlocks() {
    }
}
