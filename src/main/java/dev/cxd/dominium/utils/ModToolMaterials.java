package dev.cxd.dominium.utils;

import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

public class ModToolMaterials {
    //DOMINIC(MiningLevels.NETHERITE, 4062, 2.0F, -1.0F, 15, () -> Ingredient.ofItems(Items.GOLD_INGOT));

    public static ToolMaterial DOMINIC = new ToolMaterial(BlockTags.NEEDS_DIAMOND_TOOL, 4062, 2.0F, -1.0F, 15, ItemTags.GOLD_TOOL_MATERIALS);
}
