package io.shuurei.examplemod.items;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(
            Registries.CREATIVE_MODE_TAB,
            ExampleMod.MOD_ID
    );

    public static final RegistryObject<CreativeModeTab> ITEMS_TAB = CREATIVE_MODE_TABS.register("items_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.LUNARIUM.get()))
                    .title(Component.translatable("creativetab.examplemod.items_tab"))
                    .displayItems((__, output) -> {
                        output.accept(ModItems.LUNARIUM.get());
                        output.accept(ModItems.RAW_LUNARIUM.get());
                        output.accept(ModItems.CHISEL.get());
                        output.accept(ModItems.KOHLRABI.get());
                        output.accept(ModItems.AURORA_ASHES.get());

                        output.accept(ModItems.LUNARIUM_SWORD.get());
                        output.accept(ModItems.LUNARIUM_PICKAXE.get());
                        output.accept(ModItems.LUNARIUM_AXE.get());
                        output.accept(ModItems.LUNARIUM_SHOVEL.get());
                        output.accept(ModItems.LUNARIUM_HOE.get());
                        output.accept(ModItems.LUNARIUM_HOE.get());
                        output.accept(ModItems.LUNARIUM_HAMMER.get());
                        output.accept(ModItems.LUNARIUM_BOW.get());

                        output.accept(ModItems.LUNARIUM_HELMET.get());
                        output.accept(ModItems.LUNARIUM_CHESTPLATE.get());
                        output.accept(ModItems.LUNARIUM_LEGGINGS.get());
                        output.accept(ModItems.LUNARIUM_BOOTS.get());
                        output.accept(ModItems.LUNARIUM_HORSE_ARMOR.get());

                        output.accept(ModItems.BAR_BRAWL_MUSIC_DISC.get());
                    })
                    .build()
    );

    public static final RegistryObject<CreativeModeTab> BLOCKs_TAB = CREATIVE_MODE_TABS.register("blocks_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(ITEMS_TAB.getId())
                    .icon(() -> new ItemStack(ModBlocks.LUNARIUM_BLOCK.get()))
                    .title(Component.translatable("creativetab.examplemod.blocks_tab"))
                    .displayItems((__, output) -> {
                        output.accept(ModBlocks.LUNARIUM_ORE.get());
                        output.accept(ModBlocks.LUNARIUM_DEEPSLATE_ORE.get());
                        output.accept(ModBlocks.RAW_LUNARIUM_BLOCK.get());
                        output.accept(ModBlocks.LUNARIUM_BLOCK.get());
                        output.accept(ModBlocks.LUNARIUM_LAMP.get());
                        output.accept(ModBlocks.MAGIC_BLOCK.get());

                        output.accept(ModBlocks.LUNARIUM_STAIRS.get());
                        output.accept(ModBlocks.LUNARIUM_SLAB.get());

                        output.accept(ModBlocks.LUNARIUM_BUTTON.get());
                        output.accept(ModBlocks.LUNARIUM_PRESSURE_PLATE.get());

                        output.accept(ModBlocks.LUNARIUM_FENCE.get());
                        output.accept(ModBlocks.LUNARIUM_FENCE_GATE.get());
                        output.accept(ModBlocks.LUNARIUM_WALL.get());

                        output.accept(ModBlocks.LUNARIUM_DOOR.get());
                        output.accept(ModBlocks.LUNARIUM_TRAPDOOR.get());
                    })
                    .build()
    );

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
