package com.rjpurse.obsidiantools.menu;

import com.rjpurse.obsidiantools.ObsidianTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ObsidianMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, ObsidianTools.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<ObsidianFurnaceMenu>> OBSIDIAN_FURNACE =
            MENUS.register(
                    "obsidian_furnace",
                    () -> new MenuType<>(ObsidianFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS)
            );

    private ObsidianMenus() {
    }
}
