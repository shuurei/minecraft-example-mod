package io.shuurei.examplemod.datagen;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.blocks.ModBlocks;
import io.shuurei.examplemod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ExampleMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.LUNARIUM_BLOCK.get())
                .add(ModBlocks.RAW_LUNARIUM_BLOCK.get())
                .add(ModBlocks.LUNARIUM_ORE.get())
                .add(ModBlocks.LUNARIUM_DEEPSLATE_ORE.get())
                .add(ModBlocks.MAGIC_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.LUNARIUM_DEEPSLATE_ORE.get());

        tag(BlockTags.FENCES)
                .add(ModBlocks.LUNARIUM_FENCE.get());

        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.LUNARIUM_FENCE_GATE.get());

        tag(BlockTags.WALLS)
                .add(ModBlocks.LUNARIUM_WALL.get());

        tag(ModTags.Blocks.NEEDS_LUNARIUM_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL)
                .add(Blocks.OBSIDIAN)
                .add(ModBlocks.RAW_LUNARIUM_BLOCK.get());

        tag(ModTags.Blocks.INCORRECT_FOR_LUNARIUM_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_LUNARIUM_TOOL);
    }
}
