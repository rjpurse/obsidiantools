package com.rjpurse.obsidiantools.material;

import com.rjpurse.obsidiantools.ObsidianTools;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class ObsidianArmorMaterials {
    public static final TagKey<Item> REPAIRS_OBSIDIAN_ARMOR = ItemTags.create(
            Identifier.fromNamespaceAndPath(ObsidianTools.MOD_ID, "repairs_obsidian_armor")
    );

    public static final ResourceKey<EquipmentAsset> OBSIDIAN_ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID,
            Identifier.fromNamespaceAndPath(ObsidianTools.MOD_ID, "obsidian")
    );

    public static final ArmorMaterial OBSIDIAN = new ArmorMaterial(
            33,
            new EnumMap<>(Map.of(
                    ArmorType.BOOTS, 3,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.HELMET, 3,
                    ArmorType.BODY, 11
            )),
            15,
            SoundEvents.ARMOR_EQUIP_DIAMOND,
            0.0F,
            0.0F,
            REPAIRS_OBSIDIAN_ARMOR,
            OBSIDIAN_ASSET
    );

    private ObsidianArmorMaterials() {
    }
}
