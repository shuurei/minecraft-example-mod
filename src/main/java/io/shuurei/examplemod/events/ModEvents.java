package io.shuurei.examplemod.events;

import io.shuurei.examplemod.ExampleMod;
import io.shuurei.examplemod.items.ModItems;
import io.shuurei.examplemod.items.custom.HammerItem;
import io.shuurei.examplemod.managers.RenderManager;
import io.shuurei.examplemod.potions.ModPotions;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.event.brewing.BrewingRecipeRegisterEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashSet;
import java.util.Set;

@Mod.EventBusSubscriber(modid = ExampleMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

    @SubscribeEvent
    public static void onHammerUsage(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack mainHandItem = player.getMainHandItem();

        if (mainHandItem.getItem() instanceof HammerItem hammer && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if (HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            for (BlockPos pos : HammerItem.getBlocksToBeDestroyed(1, initialBlockPos, serverPlayer)) {
                if (pos == initialBlockPos || !hammer.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }

    @SubscribeEvent
    public static void onBrewingRecipeRegister(BrewingRecipeRegisterEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();

        builder.addMix(Potions.AWKWARD, ModItems.LUNARIUM.get(), ModPotions.SLIMEY_POTION.getHolder().get());
    }

    @SubscribeEvent
    public static void onPlayerUseItemFinish(LivingEntityUseItemEvent.Start event) {
        LivingEntity entity = event.getEntity();

        if (entity instanceof net.minecraft.world.entity.player.Player) {
            if (event.getItem().getItem() == Items.APPLE) {
                RenderManager.setSunScale(RenderManager.getSunScale() + 1.0f);
            }

            if (event.getItem().getItem() == Items.CARROT) {
                RenderManager.setSunScale(RenderManager.getSunScale() - 0.25f);
            }

            if (event.getItem().getItem() == Items.GOLDEN_APPLE) {
                System.out.println(event.getEntity().level().getSkyDarken());
            }
        }
    }
}