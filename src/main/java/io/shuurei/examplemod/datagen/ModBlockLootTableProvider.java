package io.shuurei.examplemod.datagen;

import io.shuurei.examplemod.blocks.ModBlocks;
import io.shuurei.examplemod.blocks.custom.KohlrabiCropBlock;
import io.shuurei.examplemod.items.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }

    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(
                        pBlock,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                                .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.MAGIC_BLOCK.get());
        dropSelf(ModBlocks.LUNARIUM_LAMP.get());
        dropSelf(ModBlocks.LUNARIUM_BLOCK.get());
        dropSelf(ModBlocks.RAW_LUNARIUM_BLOCK.get());
        dropSelf(ModBlocks.LUNARIUM_DEEPSLATE_ORE.get());

        dropSelf(ModBlocks.LUNARIUM_STAIRS.get());
        this.add(ModBlocks.LUNARIUM_SLAB.get(),
                (block) -> createSlabItemTable(ModBlocks.LUNARIUM_SLAB.get())
        );

        dropSelf(ModBlocks.LUNARIUM_BUTTON.get());
        dropSelf(ModBlocks.LUNARIUM_PRESSURE_PLATE.get());

        dropSelf(ModBlocks.LUNARIUM_FENCE.get());
        dropSelf(ModBlocks.LUNARIUM_FENCE_GATE.get());
        dropSelf(ModBlocks.LUNARIUM_WALL.get());

        dropSelf(ModBlocks.LUNARIUM_TRAPDOOR.get());
        this.add(ModBlocks.LUNARIUM_DOOR.get(),
                (block) -> createDoorTable(ModBlocks.LUNARIUM_DOOR.get())
        );

        this.add(ModBlocks.LUNARIUM_ORE.get(),
                (block) -> createMultipleOreDrops(
                        ModBlocks.LUNARIUM_ORE.get(),
                        ModItems.RAW_LUNARIUM.get(),
                        2, 6
                )
        );

        LootItemCondition.Builder lootItemConditionBuilder = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.KOHLRABI_CROP.get())
                .setProperties(
                        StatePropertiesPredicate.Builder
                                .properties()
                                .hasProperty(KohlrabiCropBlock.AGE, KohlrabiCropBlock.MAX_AGE)
                );

        this.add(
                ModBlocks.KOHLRABI_CROP.get(),
                this.createCropDrops(
                        ModBlocks.KOHLRABI_CROP.get(),
                        ModItems.KOHLRABI.get(),
                        ModItems.KOHLRABI_SEEDS.get(),
                        lootItemConditionBuilder
                )
        );
    }
}
