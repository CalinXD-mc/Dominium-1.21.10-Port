package dev.cxd.dominium.init;

import dev.cxd.dominium.config.ModConfig;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.*;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.UUID;

public class ModEvents {
    public static void initialize() {
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (entity instanceof ServerPlayerEntity player) {
                World world = player.getEntityWorld();
                BlockPos pos = player.getBlockPos();
                Block block = world.getBlockState(pos.down()).getBlock();

                if (block == Blocks.SOUL_SAND || block == Blocks.SOUL_SOIL) {
                    int count = 2 + world.getRandom().nextInt(4); // 2–5 inclusive
                    ItemStack stack = new ItemStack(ModItems.SOUL_ORB, count);

                    world.spawnEntity(new ItemEntity(
                            world,
                            player.getX(), player.getY(), player.getZ(),
                            stack
                    ));
                }
            }
        });
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if(ModConfig.shouldSpectatorsInteractWithBlocks) {
                if (player.isSpectator()) {
                    BlockPos pos = hitResult.getBlockPos();
                    BlockState state = world.getBlockState(pos);
                    Block block = state.getBlock();

                    if (block instanceof ButtonBlock ||
                            block instanceof DoorBlock ||
                            block instanceof TrapdoorBlock ||
                            block instanceof FenceGateBlock ||
                            block instanceof LeverBlock ||
                            block instanceof BellBlock ||
                            block instanceof NoteBlock) {

                        ActionResult result = state.onUse(world, player, hitResult);
                        return result.isAccepted() ? ActionResult.SUCCESS : ActionResult.PASS;
                    }
                }
            }
            return ActionResult.PASS;
        });
    }
}
