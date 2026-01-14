package dev.cxd.dominium.entity;

import dev.cxd.dominium.init.*;
import dev.cxd.dominium.network.ScreenShakeS2CPacket;
import dev.cxd.dominium.utils.CanBanPeopleItem;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;

import java.awt.*;
import java.util.UUID;

public class EternalDivinityChainsEntity extends MobEntity {

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    public final AnimationState spawnAnimationState = new AnimationState();

    private UUID boundPlayer;
    private int lifetimeTicks;

    public EternalDivinityChainsEntity(EntityType<? extends MobEntity> entityType, World world) {
        super(entityType, world);
        this.noClip = true;
        this.setNoGravity(true);
    }

    public void setBoundPlayer(UUID uuid) {
        if (uuid == null) return;
        this.boundPlayer = uuid;
    }

    public UUID getBoundPlayer() {
        return boundPlayer;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.getEntityWorld().isClient()) {
            this.setupAnimationStates();
        }

        if (this.isRemoved()) return;

        if (boundPlayer == null) {
            if (age > 5) {
                if (!getEntityWorld().isClient()) {
                    discard();
                }
            }
            return;
        }

        PlayerEntity bound = getEntityWorld().getPlayerByUuid(boundPlayer);

        if (bound == null) {
            if (age > 40) {
                if (!getEntityWorld().isClient()) {
                    discard();
                }
            }
            return;
        }

        this.setPos(bound.getX(), bound.getY(), bound.getZ());

        setVelocity(Vec3d.ZERO);

        if (!getEntityWorld().isClient()) {
            StatusEffectInstance soulStrain = bound.getStatusEffect(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN));

            if (soulStrain != null) {
                lifetimeTicks = soulStrain.getDuration();
            } else {
                bound.velocityModified = true;
                bound.setVelocity(0, 0, 0);
                bound.stopRiding();
                discard();
                return;
            }
        }

        lifetimeTicks--;
        if (lifetimeTicks <= 0) {
            if (!getEntityWorld().isClient()) {
                if (bound != null) {
                    bound.velocityModified = true;
                    bound.setVelocity(0, 0, 0);
                    bound.stopRiding();
                }
                discard();
            }
        }

        if (!getEntityWorld().isClient()) {
            bound.setVelocity(Vec3d.ZERO);
            bound.velocityModified = true;
            bound.fallDistance = 0;
        }
    }

    private void setupAnimationStates() {
        if (this.age == 1) {
            this.spawnAnimationState.start(this.age);
        }

        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 20;
            this.idleAnimationState.start(this.age);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
    }


    @Override
    public void onRemoved() {
        super.onRemoved();
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void pushAwayFrom(Entity entity) {

    }

    @Override
    public boolean hasNoGravity() {
        return true;
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!getEntityWorld().isClient()) {
            if (boundPlayer != null) {
                PlayerEntity bound = getEntityWorld().getPlayerByUuid(boundPlayer);

                if (bound != null && !player.getUuid().equals(boundPlayer)) {
                    var stack = player.getStackInHand(hand);

                    if (!stack.isEmpty() && stack.getItem() instanceof CanBanPeopleItem) {
                        if (bound.hasStatusEffect(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN))) {
                            if (bound instanceof ServerPlayerEntity serverBound) {
                                serverBound.removeStatusEffect(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN));

                                spawnBanParticles(bound.getEntityPos());

                                banOrSpectator(serverBound);
                            }

                            World world = player.getEntityWorld();
                            BlockPos blockPos = player.getBlockPos();
                            Vec3d originalPosition = Vec3d.ofCenter(blockPos);

                            Color startColor = new Color(248, 209, 109);
                            Color endColor = new Color(211, 149, 77);

                            if (bound instanceof ServerPlayerEntity serverBound) {
                                serverBound.removeStatusEffect(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN));

                                Text message = Text.literal(serverBound.getName().getString() + "'s existence was forfeited").formatted(Formatting.WHITE);
                                for (PlayerEntity p : serverBound.getEntityWorld().getPlayers()) {
                                    p.sendMessage(message, false);
                                }

                                for (PlayerEntity p : serverBound.getEntityWorld().getPlayers()) {
                                    p.playSound(ModSounds.DOMINIC_BOOM, 1.0F, 0.5F);
                                }
                                banOrSpectator(serverBound);
                            }

                            player.addStatusEffect(new StatusEffectInstance(RegistryEntry.of(ModStatusEffects.REGRET), 20 * 5, 0, false, false, true));

                            ItemStack stackInHand = player.getStackInHand(hand);

                            this.discard();

                            return ActionResult.SUCCESS;
                        }
                    }
                }
            }
        }

        return super.interactMob(player, hand);
    }

    public static void banOrSpectator(ServerPlayerEntity player) {
        player.changeGameMode(GameMode.SPECTATOR);
    }

    @Override
    public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
        return !source.isOf(DamageTypes.GENERIC_KILL);
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        if (source.getAttacker() instanceof PlayerEntity player) {
            var stack = player.getMainHandStack();
            if (stack.getItem() instanceof CanBanPeopleItem && boundPlayer != null) {
                PlayerEntity bound = getEntityWorld().getPlayerByUuid(boundPlayer);
                if (bound instanceof ServerPlayerEntity serverBound) {
                    serverBound.removeStatusEffect(RegistryEntry.of(ModStatusEffects.SOUL_STRAIN));
                }
                this.discard();
                return true;
            }
        }

        if (source.isOf(DamageTypes.GENERIC_KILL)) return super.damage(world, source, amount);
        return false;
    }

    private void spawnBanParticles(Vec3d position) {
        if (getEntityWorld() instanceof ServerWorld serverWorld) {
            serverWorld.spawnParticles(
                    ModParticles.X_LOCKED_PARTICLE,
                    position.x, position.y + 1.0, position.z,
                    1, 0, 0, 0, 0
            );

            serverWorld.spawnParticles(
                    ModParticles.Y_LOCKED_PARTICLE,
                    position.x, position.y + 1.0, position.z,
                    1, 0, 0, 0, 0
            );

            serverWorld.spawnParticles(
                    ModParticles.Z_LOCKED_PARTICLE,
                    position.x, position.y + 1.0, position.z,
                    1, 0, 0, 0, 0
            );

            int particleCount = 300;
            for (int i = 0; i < particleCount; i++) {
                double angle = serverWorld.random.nextDouble() * Math.PI * 2;
                double pitch = (serverWorld.random.nextDouble() - 0.5) * Math.PI;
                double speed = 0.2 + serverWorld.random.nextDouble() * 0.4;

                double velocityX = Math.cos(angle) * Math.cos(pitch) * speed;
                double velocityY = Math.sin(pitch) * speed;
                double velocityZ = Math.sin(angle) * Math.cos(pitch) * speed;

                serverWorld.spawnParticles(
                        ModParticles.EXPLOSION_BURST,
                        position.x, position.y + 1.0, position.z,
                        1, velocityX, velocityY, velocityZ, 0
                );
            }

            for (ServerPlayerEntity player : serverWorld.getPlayers()) {
                if (player.squaredDistanceTo(position) <= 64 * 64) {
                    ScreenShakeS2CPacket.send(player, 1.0f, 130);
                }
            }
        }
    }

    public static DefaultAttributeContainer.Builder createAttributes() {
        return DefaultAttributeContainer.builder()
                .add(EntityAttributes.MAX_HEALTH, 777.0)
                .add(EntityAttributes.ARMOR, 2000.0)
                .add(EntityAttributes.ARMOR_TOUGHNESS, 2000.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.0)
                .add(EntityAttributes.WAYPOINT_RECEIVE_RANGE, 0.0)
                .add(EntityAttributes.WAYPOINT_TRANSMIT_RANGE, 0.0)
                .add(EntityAttributes.SCALE, 1.0)
                .add(EntityAttributes.FOLLOW_RANGE, 0.0);
    }

}