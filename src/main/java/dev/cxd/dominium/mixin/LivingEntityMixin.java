package dev.cxd.dominium.mixin;

import dev.cxd.dominium.config.ModConfig;
import dev.cxd.dominium.entity.EternalDivinityChainsEntity;
import dev.cxd.dominium.init.*;
import dev.cxd.dominium.item.ban_items.EternalDivinityItem;
import dev.cxd.dominium.utils.DelayedTaskScheduler;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void dominiumDoNotDieStuff(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;

        if (self instanceof ServerPlayerEntity player) {
            WorldBorder border = player.getEntityWorld().getWorldBorder();
            boolean outside = !border.contains(player.getBlockPos());

            if (outside && !source.isOf(DamageTypes.OUT_OF_WORLD)) {
                float newHealth = player.getHealth() - amount;

                if (newHealth <= 0.5F) {
                    player.setHealth(0.5F);
                    cir.setReturnValue(true);
                    return;
                }
            }
        }

        if (self instanceof ServerPlayerEntity player) {
            StatusEffectInstance damned = player.getStatusEffect(RegistryEntry.of(ModStatusEffects.DAMNED));

            if (damned != null && amount >= player.getHealth() && !source.isOf(DamageTypes.GENERIC_KILL)) {

                player.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN), 180 * 20, damned.getAmplifier(), false, false, true));

                player.setHealth(1.0F);
                cir.setReturnValue(false);

                EternalDivinityChainsEntity chain = ModEntities.ETERNAL_DIVINITY_CHAINS.create(world, SpawnReason.TRIGGERED);
                if (chain != null) {
                    chain.setBoundPlayer(player.getUuid());
                    chain.refreshPositionAndAngles(player.getX(), player.getY(), player.getZ(), 0, 0);
                    world.spawnEntity(chain);
                }

                world.spawnParticles(ParticleTypes.SOUL, player.getX(), player.getY() + 1, player.getZ(), 30, 0.5, 0.5, 0.5, 0.01);

                for (ServerPlayerEntity p : world.getPlayers()) {
                    world.playSound(null, p.getX(), p.getY(), p.getZ(),
                            SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.PLAYERS, 1.0F, 1.0F);
                }

                Text message = Text.literal(player.getName().getString() + " fulfilled their duty")
                        .formatted(Formatting.WHITE);
                for (ServerPlayerEntity p : world.getPlayers()) {
                    p.sendMessage(message, false);
                }

                player.removeStatusEffect(RegistryEntry.of(ModStatusEffects.DAMNED));
                return;
            }

            if (self.hasStatusEffect(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN)) && !source.isOf(DamageTypes.GENERIC_KILL)) {
                cir.setReturnValue(false);
            }

            if (self.hasStatusEffect(RegistryEntry.of(ModStatusEffects.REGRET)) && !source.isOf(DamageTypes.GENERIC_KILL)) {
                cir.setReturnValue(false);
            }
        }

        // Safe check: only proceed if attacker is ServerPlayerEntity
        if (!(source.getAttacker() instanceof ServerPlayerEntity attacker)) {
            return;
        }

        if (!(self instanceof ServerPlayerEntity victim)) {
            return;
        }

        // Now attacker and victim are both safely cast ServerPlayerEntity
        if (attacker.getMainHandStack().isOf(ModItems.GILDED_ONYX) && amount >= victim.getHealth()) {
            victim.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN), 180 * 20, 0, false, false, true));

            victim.setHealth(1.0F);
            cir.setReturnValue(false);

            EternalDivinityChainsEntity chain = ModEntities.ETERNAL_DIVINITY_CHAINS.create(world, SpawnReason.TRIGGERED);
            if (chain != null) {
                chain.setBoundPlayer(victim.getUuid());
                chain.refreshPositionAndAngles(victim.getX(), victim.getY(), victim.getZ(), 0, 0);
                world.spawnEntity(chain);
            }

            for (ServerPlayerEntity p : world.getPlayers()) {
                world.playSound(null, p.getX(), p.getY(), p.getZ(),
                        SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.PLAYERS, 1.0F, 1.0F);
            }
        }

        for (ItemStack stack : attacker.getInventory().getMainStacks()) {
            if (stack.isOf(ModItems.ETERNAL_DIVINITY)) {
                int durability = EternalDivinityItem.getDurability(stack);

                victim.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN), 8 * 20, 0, false, false, true));

                if (amount >= victim.getHealth()) {
                    victim.setHealth(1.0F);
                    cir.setReturnValue(false);

                    ServerWorld serverWorld = (ServerWorld) victim.getEntityWorld();

                    BlockPos groundPos = serverWorld.getTopPosition(Heightmap.Type.MOTION_BLOCKING, victim.getBlockPos());
                    victim.teleport(groundPos.getX() + 0.5, (double) groundPos.getY(), groundPos.getZ() + 0.5, false);
                    victim.setVelocity(Vec3d.ZERO);
                    victim.velocityModified = true;

                    serverWorld.spawnParticles(ModParticles.DOMINIC_SYMBOL,
                            victim.getX(), victim.getY(), victim.getZ(),
                            1, 0, 0, 0, 0);

                    // Capture final variables for lambda
                    final int finalDurability = durability;
                    final ServerPlayerEntity finalVictim = victim;
                    final ServerPlayerEntity finalAttacker = attacker;
                    final ServerWorld finalServerWorld = serverWorld;

                    DelayedTaskScheduler.schedule(victim.getEntityWorld().getServer(), 40, () -> {
                        finalVictim.changeGameMode(GameMode.SPECTATOR);

                        finalAttacker.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.REGRET), 100, 0, true, false, true));

                        if (finalDurability != 1) {
                            Text message = Text.literal(finalVictim.getName().getString() + "'s existence was suspended")
                                    .formatted(Formatting.WHITE);
                            finalVictim.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.GHOSTED), 60 * 20 * ModConfig.eternalDivinityBadKillsSpectatorTime, 0, false, false, true));
                            for (PlayerEntity p : world.getPlayers()) {
                                p.sendMessage(message, false);
                            }
                        }

                        for (PlayerEntity p : world.getPlayers()) {
                            world.playSound(null, p.getX(), p.getY(), p.getZ(),
                                    SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.PLAYERS, 1.0F, 0.75F);
                        }

                        if (finalDurability == 1) {
                            Text message = Text.literal(finalVictim.getName().getString() + "'s existence was forfeited")
                                    .formatted(Formatting.WHITE);
                            for (PlayerEntity p : world.getPlayers()) {
                                p.sendMessage(message, false);
                            }

                            Vec3d pos = finalVictim.getEntityPos();

                            double radius = 8.0D;
                            int noOfExplosions = 24;

                            for (int i = 0; i < noOfExplosions; i++) {
                                double angle = (Math.PI * 2 / 8) * i;
                                double x = pos.x + Math.cos(angle) * radius;
                                double z = pos.z + Math.sin(angle) * radius;
                                double y = pos.y;

                                finalServerWorld.createExplosion(
                                        null,
                                        x, y, z,
                                        12.0f,
                                        true,
                                        World.ExplosionSourceType.TNT
                                );
                            }
                        }
                    });
                    EternalDivinityItem.setDurability(stack, durability - 1);
                }
                break;
            }
        }

        for (ItemStack stack : attacker.getInventory().getMainStacks()) {
            if (stack.isOf(ModItems.BROKEN_ETERNAL_DIVINITY)) {
                victim.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN), 8 * 20, 0, false, false, true));

                if (amount >= victim.getHealth()) {
                    victim.setHealth(1.0F);
                    cir.setReturnValue(false);

                    ServerWorld serverWorld = (ServerWorld) victim.getEntityWorld();
                    MinecraftServer server = victim.getEntityWorld().getServer();

                    BlockPos groundPos = serverWorld.getTopPosition(Heightmap.Type.MOTION_BLOCKING, victim.getBlockPos());
                    victim.teleport(groundPos.getX() + 0.5, (double) groundPos.getY(), groundPos.getZ() + 0.5, false);
                    victim.setVelocity(Vec3d.ZERO);
                    victim.velocityModified = true;

                    serverWorld.spawnParticles(ModParticles.DOMINIC_SYMBOL,
                            victim.getX(), victim.getY(), victim.getZ(),
                            1, 0, 0, 0, 0);

                    // Capture final variables
                    final ServerPlayerEntity finalVictim = victim;
                    final ServerPlayerEntity finalAttacker = attacker;
                    final ItemStack finalStack = stack;

                    DelayedTaskScheduler.schedule(server, 40, () -> {
                        finalVictim.addVelocity(0, 50d, 0);  // Changed from 5d to 0 for straight up
                        finalVictim.velocityModified = true;

                        finalAttacker.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.REGRET), 100, 0, true, false, true));

                        for (PlayerEntity p : world.getPlayers()) {
                            world.playSound(null, p.getX(), p.getY(), p.getZ(),
                                    SoundEvents.ENTITY_WITHER_SPAWN, SoundCategory.PLAYERS, 1.0F, 0.75F);
                        }

                        DelayedTaskScheduler.schedule(server, 100, () -> {
                            server.execute(() -> {
                                finalVictim.setVelocity(0D, 0D, 0D);
                                finalVictim.velocityModified = true;
                                finalVictim.teleport(ModConfig.brokenEternalDivinityCoordonates, 1500D, ModConfig.brokenEternalDivinityCoordonates, false);
                            });
                        });

                        if (ModConfig.shouldBrokenEternalDivinityDestroyItself) {
                            finalStack.decrement(1);
                        }
                    });
                }
                break;
            }
        }
    }
}