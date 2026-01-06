package io.shuurei.examplemod.items.custom;

import io.shuurei.examplemod.components.ModDataComponentTypes;
import io.shuurei.examplemod.sounds.ModSounds;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;
import java.util.Map;

public class ChiselItem extends Item {
    private static final Map<Block, Block> CHISEL_MAP = Map.of(
                Blocks.STONE, Blocks.STONE_BRICKS,
                Blocks.END_STONE, Blocks.END_STONE_BRICKS,
                Blocks.DEEPSLATE, Blocks.DEEPSLATE_BRICKS,
                Blocks.IRON_BLOCK, Blocks.DIAMOND_BLOCK
            );

    public ChiselItem(Properties properties) {
        super(properties);
    }

    @Override
    @NonNull
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos blockPos = context.getClickedPos();
        Block blockClicked = level.getBlockState(blockPos).getBlock();
        Player player = context.getPlayer();

        if (CHISEL_MAP.containsKey(blockClicked)) {
            if (
                    !level.isClientSide()
                    && player instanceof ServerPlayer serverPlayer
                    && level instanceof ServerLevel serverLevel
            ) {
                serverLevel.setBlockAndUpdate(blockPos, CHISEL_MAP.get(blockClicked).defaultBlockState());

                context.getItemInHand().hurtAndBreak(
                        1,
                        serverLevel,
                        serverPlayer,
                        (item) -> serverPlayer.onEquippedItemBroken(item, EquipmentSlot.MAINHAND)
                );

                serverLevel.playSound(null, blockPos, ModSounds.CHISEL_USE.get(), SoundSource.BLOCKS);

                serverLevel.sendParticles(
                        ParticleTypes.HAPPY_VILLAGER,
                        blockPos.getX() + 0.5,
                        blockPos.getY() + 0.5,
                        blockPos.getZ() + 0.5,
                        50,
                        0.4,
                        0.4,
                        0.4,
                        0
                );

                context.getItemInHand().set(ModDataComponentTypes.COORDINATES.get(), blockPos);

                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component.translatable("tooltip.examplemod.chisel"));
        } else {
            tooltipComponents.add(Component.translatable("tooltip.examplemod.shift_down"));
        }

        if (stack.get(ModDataComponentTypes.COORDINATES.get()) != null) {
            tooltipComponents.add(Component.literal("Last Block changed at : " + stack.get(ModDataComponentTypes.COORDINATES.get()).toShortString()));
        }

        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
