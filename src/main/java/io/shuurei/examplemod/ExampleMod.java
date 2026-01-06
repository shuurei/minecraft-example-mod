package io.shuurei.examplemod;

import com.mojang.logging.LogUtils;
import io.shuurei.examplemod.blocks.ModBlocks;
import io.shuurei.examplemod.components.ModDataComponentTypes;
import io.shuurei.examplemod.effects.ModEffects;
import io.shuurei.examplemod.enchantments.ModEnchantmentEffects;
import io.shuurei.examplemod.enchantments.ModEnchantments;
import io.shuurei.examplemod.items.ModCreativeModeTabs;
import io.shuurei.examplemod.items.ModItems;
import io.shuurei.examplemod.potions.ModPotions;
import io.shuurei.examplemod.sounds.ModSounds;
import io.shuurei.examplemod.util.ModItemProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(ExampleMod.MOD_ID)
public class ExampleMod {
    public static final String MOD_ID = "examplemod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ExampleMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        ModSounds.register(modEventBus);
        ModEffects.register(modEventBus);

        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModPotions.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModDataComponentTypes.register(modEventBus);
        ModEnchantmentEffects.register(modEventBus);

        modEventBus.addListener(this::addCreative);

        LOGGER.info(MOD_ID + ": Initialized successfully");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ComposterBlock.COMPOSTABLES.put(ModItems.KOHLRABI.get(), 0.15f);
        });
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.LUNARIUM);
            event.accept(ModItems.RAW_LUNARIUM);
            event.accept(ModItems.CHISEL);
            event.accept(ModItems.KOHLRABI);
            event.accept(ModItems.AURORA_ASHES);
        }

        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.KOHLRABI);
        }

        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.LUNARIUM_BLOCK);
            event.accept(ModBlocks.LUNARIUM_ORE);
            event.accept(ModBlocks.LUNARIUM_DEEPSLATE_ORE);
            event.accept(ModBlocks.RAW_LUNARIUM_BLOCK);
            event.accept(ModBlocks.MAGIC_BLOCK);
        }
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents  {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)  {
            ModItemProperties.addCustomItemProperties();
        }
    }
}
