package com.rjpurse.obsidiantools;

import com.mojang.logging.LogUtils;
import com.rjpurse.obsidiantools.block.ObsidianBlocks;
import com.rjpurse.obsidiantools.blockentity.ObsidianBlockEntities;
import com.rjpurse.obsidiantools.client.ObsidianFurnaceScreen;
import com.rjpurse.obsidiantools.item.ObsidianCreativeTabs;
import com.rjpurse.obsidiantools.item.ObsidianItems;
import com.rjpurse.obsidiantools.menu.ObsidianMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(ObsidianTools.MOD_ID)
public class ObsidianTools {
    public static final String MOD_ID = "obsidiantools";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ObsidianTools() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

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

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() ->
                    MenuScreens.register(ObsidianMenus.OBSIDIAN_FURNACE.get(), ObsidianFurnaceScreen::new));
        }
    }
}
