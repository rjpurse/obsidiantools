package com.rjpurse.obsidiantools.item;

import com.rjpurse.obsidiantools.ObsidianTools;
import com.rjpurse.obsidiantools.block.ObsidianBlocks;
import com.rjpurse.obsidiantools.material.ObsidianArmorMaterials;
import com.rjpurse.obsidiantools.material.ObsidianTiers;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ObsidianItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ObsidianTools.MOD_ID);

    public static final DeferredItem<Item> INGOT_OBSIDIAN =
            ITEMS.registerSimpleItem("ingot_obsidian");

    public static final DeferredItem<Item> SWORD_OBSIDIAN = ITEMS.registerSimpleItem(
            "sword_obsidian",
            props -> props.sword(ObsidianTiers.OBSIDIAN, 3.0F, -2.4F)
    );

    public static final DeferredItem<Item> PICKAXE_OBSIDIAN = ITEMS.registerSimpleItem(
            "pickaxe_obsidian",
            props -> props.pickaxe(ObsidianTiers.OBSIDIAN, 1.0F, -2.8F)
    );

    public static final DeferredItem<Item> AXE_OBSIDIAN = ITEMS.registerSimpleItem(
            "axe_obsidian",
            props -> props.axe(ObsidianTiers.OBSIDIAN, 5.0F, -3.0F)
    );

    public static final DeferredItem<Item> SHOVEL_OBSIDIAN = ITEMS.registerSimpleItem(
            "shovel_obsidian",
            props -> props.shovel(ObsidianTiers.OBSIDIAN, 1.5F, -3.0F)
    );

    public static final DeferredItem<Item> HOE_OBSIDIAN = ITEMS.registerSimpleItem(
            "hoe_obsidian",
            props -> props.hoe(ObsidianTiers.OBSIDIAN, -3.0F, 0.0F)
    );

    public static final DeferredItem<Item> HELMET_OBSIDIAN = ITEMS.registerSimpleItem(
            "helmet_obsidian",
            props -> props.humanoidArmor(ObsidianArmorMaterials.OBSIDIAN, ArmorType.HELMET)
    );

    public static final DeferredItem<Item> CHESTPLATE_OBSIDIAN = ITEMS.registerSimpleItem(
            "chestplate_obsidian",
            props -> props.humanoidArmor(ObsidianArmorMaterials.OBSIDIAN, ArmorType.CHESTPLATE)
    );

    public static final DeferredItem<Item> LEGGINGS_OBSIDIAN = ITEMS.registerSimpleItem(
            "leggings_obsidian",
            props -> props.humanoidArmor(ObsidianArmorMaterials.OBSIDIAN, ArmorType.LEGGINGS)
    );

    public static final DeferredItem<Item> BOOTS_OBSIDIAN = ITEMS.registerSimpleItem(
            "boots_obsidian",
            props -> props.humanoidArmor(ObsidianArmorMaterials.OBSIDIAN, ArmorType.BOOTS)
    );

    public static final DeferredItem<BlockItem> OBSIDIAN_BRICK =
            ITEMS.registerSimpleBlockItem(ObsidianBlocks.OBSIDIAN_BRICK);

    public static final DeferredItem<BlockItem> OBSIDIAN_FURNACE =
            ITEMS.registerSimpleBlockItem(ObsidianBlocks.OBSIDIAN_FURNACE);

    public static final DeferredItem<BlockItem> PIPE =
            ITEMS.registerSimpleBlockItem(ObsidianBlocks.PIPE);

    private ObsidianItems() {
    }
}
