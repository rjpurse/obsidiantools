package com.rjpurse.obsidiantools;

import com.rjpurse.obsidiantools.client.ObsidianFurnaceScreen;
import com.rjpurse.obsidiantools.menu.ObsidianMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = ObsidianTools.MOD_ID, dist = Dist.CLIENT)
public class ObsidianToolsClient {
    public static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(ObsidianTools.MOD_ID);

    static {
        MENU_SCREENS.registerScreen(ObsidianMenus.OBSIDIAN_FURNACE, ObsidianFurnaceScreen::new);
    }

    public ObsidianToolsClient(IEventBus modEventBus) {
        MENU_SCREENS.register(modEventBus);
    }
}
