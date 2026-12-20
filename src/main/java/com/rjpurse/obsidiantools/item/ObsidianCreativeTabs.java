package com.rjpurse.obsidiantools.item;

import com.rjpurse.obsidiantools.ObsidianTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ObsidianCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ObsidianTools.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> OBSIDIAN_TOOLS_TAB =
            CREATIVE_MODE_TABS.register("obsidiantools", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.obsidiantools"))
                    .icon(() -> new ItemStack(Blocks.OBSIDIAN))
                    .displayItems((parameters, output) -> {
                        output.accept(ObsidianItems.INGOT_OBSIDIAN.get());
                        output.accept(ObsidianItems.SWORD_OBSIDIAN.get());
                        output.accept(ObsidianItems.PICKAXE_OBSIDIAN.get());
                        output.accept(ObsidianItems.AXE_OBSIDIAN.get());
                        output.accept(ObsidianItems.SHOVEL_OBSIDIAN.get());
                        output.accept(ObsidianItems.HOE_OBSIDIAN.get());
                        output.accept(ObsidianItems.HELMET_OBSIDIAN.get());
                        output.accept(ObsidianItems.CHESTPLATE_OBSIDIAN.get());
                        output.accept(ObsidianItems.LEGGINGS_OBSIDIAN.get());
                        output.accept(ObsidianItems.BOOTS_OBSIDIAN.get());
                        output.accept(ObsidianItems.OBSIDIAN_BRICK.get());
                        output.accept(ObsidianItems.OBSIDIAN_FURNACE.get());
                        output.accept(ObsidianItems.PIPE.get());
                    })
                    .build());

    private ObsidianCreativeTabs() {
    }
}
