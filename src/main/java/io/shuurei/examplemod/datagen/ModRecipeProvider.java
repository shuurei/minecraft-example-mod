package io.shuurei.examplemod.datagen;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.blocks.ModBlocks;
import io.shuurei.examplemod.items.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    protected static <T extends AbstractCookingRecipe> void oreCooking(
            RecipeOutput recipeOutput,
            RecipeSerializer<T> pCookingSerializer,
            AbstractCookingRecipe.Factory<T> factory,
            List<ItemLike> pIngredients,
            RecipeCategory pCategory,
            ItemLike pResult,
            float pExperience,
            int pCookingTime,
            String pGroup,
            String pRecipeName
    ) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(
                    Ingredient
                            .of(itemlike),
                                pCategory,
                                pResult,
                                pExperience,
                                pCookingTime,
                                pCookingSerializer,
                                factory).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike)
                        )
                        .save(recipeOutput, ExampleMod.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }

    protected static void oreSmelting(
            RecipeOutput recipeOutput,
            List<ItemLike> pIngredients,
            RecipeCategory pCategory,
            ItemLike pResult, float pExperience,
            int pCookingTIme,
            String pGroup
    ) {
        oreCooking(
                recipeOutput,
                RecipeSerializer.SMELTING_RECIPE,
                SmeltingRecipe::new,
                pIngredients,
                pCategory,
                pResult,
                pExperience,
                pCookingTIme,
                pGroup,
                "_from_smelting"
        );
    }

    protected static void oreBlasting(
            RecipeOutput recipeOutput,
            List<ItemLike> pIngredients,
            RecipeCategory pCategory,
            ItemLike pResult,
            float pExperience,
            int pCookingTime,
            String pGroup
    ) {
        oreCooking(
                recipeOutput,
                RecipeSerializer.BLASTING_RECIPE,
                BlastingRecipe::new,
                pIngredients,
                pCategory,
                pResult,
                pExperience,
                pCookingTime,
                pGroup,
                "_from_blasting"
        );
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        List<ItemLike> LUNARIUM_SMELTABLES = List.of(
            ModBlocks.LUNARIUM_ORE.get(),
            ModBlocks.LUNARIUM_DEEPSLATE_ORE.get(),
            ModItems.RAW_LUNARIUM.get()
        );

        ShapedRecipeBuilder
            .shaped(RecipeCategory.MISC, ModBlocks.LUNARIUM_BLOCK.get())
            .define('X', ModItems.LUNARIUM.get())
            .pattern("XXX")
            .pattern("XXX")
            .pattern("XXX")
            .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
            .save(recipeOutput);

        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, ModItems.LUNARIUM.get(), 9)
            .requires(ModBlocks.LUNARIUM_BLOCK.get())
            .unlockedBy(getHasName(ModBlocks.LUNARIUM_BLOCK.get()), has(ModBlocks.LUNARIUM_BLOCK.get()))
            .save(recipeOutput);

        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, ModItems.LUNARIUM.get(), 9)
            .requires(ModBlocks.MAGIC_BLOCK.get())
            .unlockedBy(getHasName(ModBlocks.MAGIC_BLOCK.get()), has(ModBlocks.MAGIC_BLOCK.get()))
            .save(recipeOutput, ExampleMod.MOD_ID + ":lunarium_from_magic_block");

        oreSmelting(
            recipeOutput,
            LUNARIUM_SMELTABLES,
            RecipeCategory.MISC,
            ModItems.LUNARIUM.get(),
            0.25f,
            200,
            "lunarium"
        );

        oreBlasting(
            recipeOutput,
            LUNARIUM_SMELTABLES,
            RecipeCategory.MISC,
            ModItems.LUNARIUM.get(),
            0.25f,
            100,
            "lunarium"
        );

        stairBuilder(ModBlocks.LUNARIUM_STAIRS.get(), Ingredient.of(ModItems.LUNARIUM.get()))
                .group("lunarium")
                .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
                .save(recipeOutput);

        slab(recipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.LUNARIUM_SLAB.get(), ModItems.LUNARIUM.get());

        buttonBuilder(ModBlocks.LUNARIUM_BUTTON.get(), Ingredient.of(ModItems.LUNARIUM.get()))
                .group("lunarium")
                .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
                .save(recipeOutput);

        pressurePlate(recipeOutput, ModBlocks.LUNARIUM_PRESSURE_PLATE.get(), ModItems.LUNARIUM.get());

        fenceBuilder(ModBlocks.LUNARIUM_FENCE.get(), Ingredient.of(ModItems.LUNARIUM.get()))
                .group("lunarium")
                .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
                .save(recipeOutput);

        fenceGateBuilder(ModBlocks.LUNARIUM_FENCE_GATE.get(), Ingredient.of(ModItems.LUNARIUM.get()))
                .group("lunarium")
                .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
                .save(recipeOutput);

        wall(recipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.LUNARIUM_WALL.get(), ModItems.LUNARIUM.get());

        doorBuilder(ModBlocks.LUNARIUM_DOOR.get(), Ingredient.of(ModItems.LUNARIUM.get()))
                .group("lunarium")
                .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
                .save(recipeOutput);

        trapdoorBuilder(ModBlocks.LUNARIUM_TRAPDOOR.get(), Ingredient.of(ModItems.LUNARIUM.get()))
                .group("lunarium")
                .unlockedBy(getHasName(ModItems.LUNARIUM.get()), has(ModItems.LUNARIUM.get()))
                .save(recipeOutput);
    }
}
