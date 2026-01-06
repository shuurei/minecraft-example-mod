package io.shuurei.examplemod.datagen;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.blocks.ModBlocks;
import io.shuurei.examplemod.blocks.custom.KohlrabiCropBlock;
import io.shuurei.examplemod.blocks.custom.LunariumLamp;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ExampleMod.MOD_ID, exFileHelper);
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void blockItem(RegistryObject<? extends Block> blockRegistryObject) {
        simpleBlockItem(blockRegistryObject.get(), new ModelFile.UncheckedModelFile(
                ExampleMod.MOD_ID + ":block/" + ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath()
        ));
    }

    private void blockItem(RegistryObject<? extends Block> blockRegistryObject, String appendix) {
        simpleBlockItem(blockRegistryObject.get(), new ModelFile.UncheckedModelFile(
                ExampleMod.MOD_ID + ":block/" + ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath() + appendix)
        );
    }

    private void lampBlock() {
        getVariantBuilder(ModBlocks.LUNARIUM_LAMP.get()).forAllStates((state) -> {
            if (state.getValue(LunariumLamp.LIT)) {
                return new ConfiguredModel[]{
                    new ConfiguredModel(
                        models().cubeAll("lunarium_lamp_on",
                        ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "block/lunarium_lamp_on"))
                    )
                };
            } else {
                return new ConfiguredModel[]{
                    new ConfiguredModel(
                        models().cubeAll("lunarium_lamp_off",
                        ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID,  "block/lunarium_lamp_off"))
                    )
                };
            }
        });

        simpleBlockItem(ModBlocks.LUNARIUM_LAMP.get(),
                models().cubeAll("alexandrite_lamp_on",
                ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "block/lunarium_lamp_on"))
        );
    }

    public void makeCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, block, modelName, textureName);

        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(((KohlrabiCropBlock) block).getAgeProperty()),
                ResourceLocation.fromNamespaceAndPath(ExampleMod.MOD_ID, "block/" + textureName + state.getValue(((KohlrabiCropBlock) block).getAgeProperty()))).renderType("cutout"));

        return models;
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.LUNARIUM_BLOCK);

        blockWithItem(ModBlocks.LUNARIUM_ORE);
        blockWithItem(ModBlocks.LUNARIUM_DEEPSLATE_ORE);
        blockWithItem(ModBlocks.RAW_LUNARIUM_BLOCK);

        blockWithItem(ModBlocks.MAGIC_BLOCK);

        stairsBlock(ModBlocks.LUNARIUM_STAIRS.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));
        slabBlock(ModBlocks.LUNARIUM_SLAB.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));

        buttonBlock(ModBlocks.LUNARIUM_BUTTON.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));
        pressurePlateBlock(ModBlocks.LUNARIUM_PRESSURE_PLATE.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));

        fenceBlock(ModBlocks.LUNARIUM_FENCE.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));
        fenceGateBlock(ModBlocks.LUNARIUM_FENCE_GATE.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));
        wallBlock(ModBlocks.LUNARIUM_WALL.get(), blockTexture(ModBlocks.LUNARIUM_BLOCK.get()));

        doorBlockWithRenderType(ModBlocks.LUNARIUM_DOOR.get(), modLoc("block/lunarium_door_bottom"), modLoc("block/lunarium_door_top"), "cutout");
        trapdoorBlockWithRenderType(ModBlocks.LUNARIUM_TRAPDOOR.get(), modLoc("block/lunarium_trapdoor"), true, "cutout");

        blockItem(ModBlocks.LUNARIUM_STAIRS);
        blockItem(ModBlocks.LUNARIUM_SLAB);
        blockItem(ModBlocks.LUNARIUM_PRESSURE_PLATE);
        blockItem(ModBlocks.LUNARIUM_FENCE_GATE);
        blockItem(ModBlocks.LUNARIUM_TRAPDOOR, "_bottom");

        lampBlock();

        makeCrop(((CropBlock) ModBlocks.KOHLRABI_CROP.get()), "kohlrabi_crop_stage", "kohlrabi_crop_stage");
    }
}
