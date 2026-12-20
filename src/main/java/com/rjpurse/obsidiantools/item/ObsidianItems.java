package com.rjpurse.obsidiantools.item;

import com.rjpurse.obsidiantools.ObsidianTools;
import com.rjpurse.obsidiantools.block.ObsidianBlocks;
import com.rjpurse.obsidiantools.material.ObsidianArmorMaterials;
import com.rjpurse.obsidiantools.material.ObsidianTiers;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ObsidianItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ObsidianTools.MOD_ID);

    public static final RegistryObject<Item> INGOT_OBSIDIAN = ITEMS.register(
            "ingot_obsidian",
            () -> new Item(new Item.Properties())
    );

    public static final RegistryObject<Item> SWORD_OBSIDIAN = ITEMS.register(
            "sword_obsidian",
            () -> new SwordItem(ObsidianTiers.OBSIDIAN, 3, -2.4F, new Item.Properties())
    );

    public static final RegistryObject<Item> PICKAXE_OBSIDIAN = ITEMS.register(
            "pickaxe_obsidian",
            () -> new PickaxeItem(ObsidianTiers.OBSIDIAN, 1, -2.8F, new Item.Properties())
    );

    public static final RegistryObject<Item> AXE_OBSIDIAN = ITEMS.register(
            "axe_obsidian",
            () -> new AxeItem(ObsidianTiers.OBSIDIAN, 5.0F, -3.0F, new Item.Properties())
    );

    public static final RegistryObject<Item> SHOVEL_OBSIDIAN = ITEMS.register(
            "shovel_obsidian",
            () -> new ShovelItem(ObsidianTiers.OBSIDIAN, 1.5F, -3.0F, new Item.Properties())
    );

    public static final RegistryObject<Item> HOE_OBSIDIAN = ITEMS.register(
            "hoe_obsidian",
            () -> new HoeItem(ObsidianTiers.OBSIDIAN, -3, 0.0F, new Item.Properties())
    );

    public static final RegistryObject<Item> HELMET_OBSIDIAN = ITEMS.register(
            "helmet_obsidian",
            () -> new ArmorItem(ObsidianArmorMaterials.OBSIDIAN, ArmorItem.Type.HELMET, new Item.Properties())
    );

    public static final RegistryObject<Item> CHESTPLATE_OBSIDIAN = ITEMS.register(
            "chestplate_obsidian",
            () -> new ArmorItem(ObsidianArmorMaterials.OBSIDIAN, ArmorItem.Type.CHESTPLATE, new Item.Properties())
    );

    public static final RegistryObject<Item> LEGGINGS_OBSIDIAN = ITEMS.register(
            "leggings_obsidian",
            () -> new ArmorItem(ObsidianArmorMaterials.OBSIDIAN, ArmorItem.Type.LEGGINGS, new Item.Properties())
    );

    public static final RegistryObject<Item> BOOTS_OBSIDIAN = ITEMS.register(
            "boots_obsidian",
            () -> new ArmorItem(ObsidianArmorMaterials.OBSIDIAN, ArmorItem.Type.BOOTS, new Item.Properties())
    );

    public static final RegistryObject<Item> OBSIDIAN_BRICK = ITEMS.register(
            "obsidian_brick",
            () -> new BlockItem(ObsidianBlocks.OBSIDIAN_BRICK.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> OBSIDIAN_FURNACE = ITEMS.register(
            "obsidian_furnace",
            () -> new BlockItem(ObsidianBlocks.OBSIDIAN_FURNACE.get(), new Item.Properties())
    );

    public static final RegistryObject<Item> PIPE = ITEMS.register(
            "pipe",
            () -> new BlockItem(ObsidianBlocks.PIPE.get(), new Item.Properties())
    );

    private ObsidianItems() {
    }
}
