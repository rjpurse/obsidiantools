package com.rjpurse.obsidiantools.material;

import com.rjpurse.obsidiantools.ObsidianTools;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public final class ObsidianTiers {
    public static final TagKey<Item> OBSIDIAN_TOOL_MATERIALS = ItemTags.create(
            Identifier.fromNamespaceAndPath(ObsidianTools.MOD_ID, "obsidian_tool_materials")
    );

    public static final ToolMaterial OBSIDIAN = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            1500,
            14.0F,
            8.0F,
            15,
            OBSIDIAN_TOOL_MATERIALS
    );

    private ObsidianTiers() {
    }
}
