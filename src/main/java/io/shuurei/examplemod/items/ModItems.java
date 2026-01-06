package io.shuurei.examplemod.items;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.blocks.ModBlocks;
import io.shuurei.examplemod.items.custom.ChiselItem;
import io.shuurei.examplemod.items.custom.FuelItem;
import io.shuurei.examplemod.items.custom.HammerItem;
import io.shuurei.examplemod.items.custom.ModArmorItem;
import io.shuurei.examplemod.sounds.ModSounds;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(
            ForgeRegistries.ITEMS,
            ExampleMod.MOD_ID
    );

    public static final RegistryObject<Item> LUNARIUM_HORSE_ARMOR = ITEMS.register("lunarium_horse_armor",
            () -> new AnimalArmorItem(
                    ModArmorMaterials.LUNARIUM_ARMOR_MATERIAL,
                    AnimalArmorItem.BodyType.EQUESTRIAN,
                    false,
                    new Item.Properties().stacksTo(1)
            )
    );

    public static final RegistryObject<Item> LUNARIUM = ITEMS.register("lunarium",
            () -> new Item(new Item.Properties())
    );

    public static final RegistryObject<Item> RAW_LUNARIUM = ITEMS.register("raw_lunarium",
            () -> new Item(new Item.Properties())
    );

    public static final RegistryObject<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(32))
    );

    public static final RegistryObject<Item> KOHLRABI = ITEMS.register("kohlrabi",
            () -> new Item(new Item.Properties().food(ModFoodProperties.KOHLRABI))
    );

    public static final RegistryObject<Item> AURORA_ASHES = ITEMS.register("aurora_ashes",
            () -> new FuelItem(new Item.Properties(), 1200)
    );

    public static final RegistryObject<SwordItem> LUNARIUM_SWORD = ITEMS.register("lunarium_sword",
            () -> new SwordItem(ModToolTiers.LUNARIUM,
                    new Item.Properties()
                            .attributes(SwordItem.createAttributes(
                                    ModToolTiers.LUNARIUM,
                                    3,
                                    -2.4f
                            ))
            )
    );

    public static final RegistryObject<PickaxeItem> LUNARIUM_PICKAXE = ITEMS.register("lunarium_pickaxe",
            () -> new PickaxeItem(ModToolTiers.LUNARIUM,
                    new Item.Properties()
                            .attributes(PickaxeItem.createAttributes(
                                    ModToolTiers.LUNARIUM,
                                    1,
                                    -2.8f
                            ))
            )
    );

    public static final RegistryObject<AxeItem> LUNARIUM_AXE = ITEMS.register("lunarium_axe",
            () -> new AxeItem(ModToolTiers.LUNARIUM,
                    new Item.Properties()
                            .attributes(AxeItem.createAttributes(
                                    ModToolTiers.LUNARIUM,
                                    1.5f,
                                    -3.0f
                            ))
            )
    );

    public static final RegistryObject<ShovelItem> LUNARIUM_SHOVEL = ITEMS.register("lunarium_shovel",
            () -> new ShovelItem(ModToolTiers.LUNARIUM,
                    new Item.Properties()
                            .attributes(ShovelItem.createAttributes(
                                    ModToolTiers.LUNARIUM,
                                    1,
                                    -2.8f
                            ))
            )
    );

    public static final RegistryObject<HoeItem> LUNARIUM_HOE = ITEMS.register("lunarium_hoe",
            () -> new HoeItem(ModToolTiers.LUNARIUM,
                    new Item.Properties()
                            .attributes(HoeItem.createAttributes(
                                    ModToolTiers.LUNARIUM,
                                    0,
                                    -3.0f
                            ))
            )
    );

    public static final RegistryObject<Item> LUNARIUM_HAMMER = ITEMS.register("lunarium_hammer",
            () -> new HammerItem(ModToolTiers.LUNARIUM,
                    new Item.Properties()
                            .attributes(HammerItem.createAttributes(
                                    ModToolTiers.LUNARIUM,
                                    7,
                                    -3.5f
                            ))
            )
    );

    public static final RegistryObject<Item> LUNARIUM_HELMET = ITEMS.register("lunarium_helmet",
            () -> new ModArmorItem(
                    ModArmorMaterials.LUNARIUM_ARMOR_MATERIAL,
                    ArmorItem.Type.HELMET,
                    new Item.Properties()
                            .durability(ArmorItem.Type.HELMET.getDurability(18)))
    );

    public static final RegistryObject<Item> LUNARIUM_CHESTPLATE = ITEMS.register("lunarium_chestplate",
            () -> new ArmorItem(
                    ModArmorMaterials.LUNARIUM_ARMOR_MATERIAL,
                    ArmorItem.Type.CHESTPLATE,
                    new Item.Properties()
                            .durability(ArmorItem.Type.CHESTPLATE.getDurability(18)))
    );

    public static final RegistryObject<Item> LUNARIUM_LEGGINGS = ITEMS.register("lunarium_leggings",
            () -> new ArmorItem(
                    ModArmorMaterials.LUNARIUM_ARMOR_MATERIAL,
                    ArmorItem.Type.LEGGINGS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.LEGGINGS.getDurability(18)))
    );

    public static final RegistryObject<Item> LUNARIUM_BOOTS = ITEMS.register("lunarium_boots",
            () -> new ArmorItem(
                    ModArmorMaterials.LUNARIUM_ARMOR_MATERIAL,
                    ArmorItem.Type.BOOTS,
                    new Item.Properties()
                            .durability(ArmorItem.Type.BOOTS.getDurability(18)))
    );

    public static final RegistryObject<BowItem> LUNARIUM_BOW = ITEMS.register("lunarium_bow",
            () -> new BowItem(
                    new Item.Properties()
                            .durability(500)
            )
    );

    public static final RegistryObject<Item> BAR_BRAWL_MUSIC_DISC = ITEMS.register("bar_brawl_music_disc",
            () -> new Item(
                    new Item.Properties()
                            .jukeboxPlayable(ModSounds.BAR_BRAWL_KEY)
                            .stacksTo(1)
            )
    );

    public static final RegistryObject<Item> KOHLRABI_SEEDS = ITEMS.register("kohlrabi_seeds",
            () -> new ItemNameBlockItem(ModBlocks.KOHLRABI_CROP.get(), new Item.Properties())
    );


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
