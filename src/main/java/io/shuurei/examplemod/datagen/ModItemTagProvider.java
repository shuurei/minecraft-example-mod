package io.shuurei.examplemod.datagen;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.items.ModItems;
import io.shuurei.examplemod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, ExampleMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS)
            .add(Items.REDSTONE)
            .add(ModItems.RAW_LUNARIUM.get());

        tag(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.LUNARIUM_HELMET.get())
                .add(ModItems.LUNARIUM_CHESTPLATE.get())
                .add(ModItems.LUNARIUM_LEGGINGS.get())
                .add(ModItems.LUNARIUM_BOOTS.get());
    }
}
