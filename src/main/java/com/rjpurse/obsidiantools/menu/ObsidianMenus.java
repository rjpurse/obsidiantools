package com.rjpurse.obsidiantools.menu;

import com.rjpurse.obsidiantools.ObsidianTools;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ObsidianMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, ObsidianTools.MOD_ID);

    public static final RegistryObject<MenuType<ObsidianFurnaceMenu>> OBSIDIAN_FURNACE =
            MENUS.register(
                    "obsidian_furnace",
                    () -> new MenuType<>(ObsidianFurnaceMenu::new, FeatureFlags.DEFAULT_FLAGS)
            );

    private ObsidianMenus() {
    }
}
