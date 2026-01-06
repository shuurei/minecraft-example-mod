package io.shuurei.examplemod.blocks;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.blocks.custom.KohlrabiCropBlock;
import io.shuurei.examplemod.blocks.custom.LunariumLamp;
import io.shuurei.examplemod.blocks.custom.MagicBlock;
import io.shuurei.examplemod.items.ModItems;
import io.shuurei.examplemod.sounds.ModSounds;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(
            ForgeRegistries.BLOCKS,
            ExampleMod.MOD_ID
    );

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name,
                () -> new BlockItem(block.get(), new Item.Properties())
        );
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        registerBlockItem(name, registeredBlock);
        return registeredBlock;
    }

    public static final RegistryObject<Block> LUNARIUM_ORE = registerBlock("lunarium_ore",
            () -> new DropExperienceBlock(
                    UniformInt.of(2, 4),
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<Block> LUNARIUM_DEEPSLATE_ORE = registerBlock("lunarium_deepslate_ore",
            () -> new DropExperienceBlock(
                    UniformInt.of(3, 6),
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.DEEPSLATE)
            )
    );

    public static final RegistryObject<Block> LUNARIUM_BLOCK = registerBlock("lunarium_block",
            () -> new Block(
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<Block> RAW_LUNARIUM_BLOCK = registerBlock("raw_lunarium_block",
            () -> new Block(
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<Block> LUNARIUM_LAMP = registerBlock("lunarium_lamp",
            () -> new LunariumLamp(
                    BlockBehaviour.Properties.of()
                            .lightLevel((state) -> state.getValue(LunariumLamp.LIT) ? 15 : 0)
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<Block> MAGIC_BLOCK = registerBlock("magic_block",
            () -> new MagicBlock(
                    BlockBehaviour.Properties.of()
                            .sound(ModSounds.MAGIC_BLOCK_SOUNDS)
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<StairBlock> LUNARIUM_STAIRS = registerBlock("lunarium_stairs",
            () -> new StairBlock(
                    ModBlocks.LUNARIUM_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<SlabBlock> LUNARIUM_SLAB = registerBlock("lunarium_slab",
            () -> new SlabBlock(
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<PressurePlateBlock> LUNARIUM_PRESSURE_PLATE = registerBlock("lunarium_pressure_plate",
            () -> new PressurePlateBlock(
                    BlockSetType.IRON,
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<ButtonBlock> LUNARIUM_BUTTON = registerBlock("lunarium_button",
            () -> new ButtonBlock(
                    BlockSetType.IRON,
                    1,
                    BlockBehaviour.Properties.of()
                            .noCollission()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<FenceBlock> LUNARIUM_FENCE = registerBlock("lunarium_fence",
            () -> new FenceBlock(
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<FenceGateBlock> LUNARIUM_FENCE_GATE = registerBlock("lunarium_fence_gate",
            () -> new FenceGateBlock(
                    WoodType.ACACIA,
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<WallBlock> LUNARIUM_WALL = registerBlock("lunarium_wall",
            () -> new WallBlock(
                    BlockBehaviour.Properties.of()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<DoorBlock> LUNARIUM_DOOR = registerBlock("lunarium_door",
            () -> new DoorBlock(
                    BlockSetType.IRON,
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<TrapDoorBlock> LUNARIUM_TRAPDOOR = registerBlock("lunarium_trapdoor",
            () -> new TrapDoorBlock(
                    BlockSetType.IRON,
                    BlockBehaviour.Properties.of()
                            .noOcclusion()
                            .strength(0.2f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final RegistryObject<Block> KOHLRABI_CROP = BLOCKS.register("kohlrabi_crop",
            () -> new KohlrabiCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT))
    );

    static public void register(IEventBus eventbus) {
        BLOCKS.register(eventbus);
    }
}
