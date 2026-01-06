package io.shuurei.examplemod.items;

import io.shuurei.examplemod.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModToolTiers {
    static public final Tier LUNARIUM = new ForgeTier(
            1400,
            4,
            3f,
            20,
            ModTags.Blocks.NEEDS_LUNARIUM_TOOL,
            () -> Ingredient.of(ModItems.LUNARIUM.get()),
            ModTags.Blocks.INCORRECT_FOR_LUNARIUM_TOOL
    );
}
