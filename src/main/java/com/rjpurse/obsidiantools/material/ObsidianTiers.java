package com.rjpurse.obsidiantools.material;

import com.rjpurse.obsidiantools.ObsidianTools;
import com.rjpurse.obsidiantools.item.ObsidianItems;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

public final class ObsidianTiers {
    public static final Tier OBSIDIAN = TierSortingRegistry.registerTier(
            new ForgeTier(
                    3,
                    1500,
                    14.0F,
                    8.0F,
                    15,
                    BlockTags.NEEDS_DIAMOND_TOOL,
                    () -> Ingredient.of(ObsidianItems.INGOT_OBSIDIAN.get())
            ),
            new ResourceLocation(ObsidianTools.MOD_ID, "obsidian"),
            List.of(Tiers.DIAMOND),
            List.of(Tiers.NETHERITE)
    );

    private ObsidianTiers() {
    }
}
