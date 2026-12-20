package com.rjpurse.obsidiantools;

import com.mojang.logging.LogUtils;
import com.rjpurse.obsidiantools.block.ObsidianBlocks;
import com.rjpurse.obsidiantools.blockentity.ObsidianBlockEntities;
import com.rjpurse.obsidiantools.item.ObsidianCreativeTabs;
import com.rjpurse.obsidiantools.item.ObsidianItems;
import com.rjpurse.obsidiantools.menu.ObsidianMenus;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(ObsidianTools.MOD_ID)
public class ObsidianTools {
    public static final String MOD_ID = "obsidiantools";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ObsidianTools(IEventBus modEventBus) {
        ObsidianBlocks.BLOCKS.register(modEventBus);
        ObsidianItems.ITEMS.register(modEventBus);
        ObsidianBlockEntities.BLOCK_ENTITIES.register(modEventBus);
        ObsidianMenus.MENUS.register(modEventBus);
        ObsidianCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ObsidianItems.INGOT_OBSIDIAN);
        } else if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ObsidianItems.SHOVEL_OBSIDIAN);
            event.accept(ObsidianItems.PICKAXE_OBSIDIAN);
            event.accept(ObsidianItems.AXE_OBSIDIAN);
            event.accept(ObsidianItems.HOE_OBSIDIAN);
        } else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ObsidianItems.SWORD_OBSIDIAN);
            event.accept(ObsidianItems.AXE_OBSIDIAN);
            event.accept(ObsidianItems.HELMET_OBSIDIAN);
            event.accept(ObsidianItems.CHESTPLATE_OBSIDIAN);
            event.accept(ObsidianItems.LEGGINGS_OBSIDIAN);
            event.accept(ObsidianItems.BOOTS_OBSIDIAN);
        } else if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ObsidianItems.OBSIDIAN_BRICK);
        } else if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ObsidianItems.OBSIDIAN_FURNACE);
            event.accept(ObsidianItems.PIPE);
        }
    }
}
