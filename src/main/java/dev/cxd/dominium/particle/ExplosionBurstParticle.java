package dev.cxd.dominium.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

@Environment(EnvType.CLIENT)
public class ExplosionBurstParticle extends BillboardParticle {
    private final SpriteProvider spriteProvider;
    private final float spinSpeed;

    ExplosionBurstParticle(ClientWorld world, double x, double y, double z,
                           double velocityX, double velocityY, double velocityZ,
                           SpriteProvider spriteProvider, Sprite sprite) {
        super(world, x, y, z, velocityX, velocityY, velocityZ, sprite);

        this.spriteProvider = spriteProvider;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;

        this.maxAge = 100;

        this.scale = 0.75f;

        this.velocityMultiplier = 1.0f;

        this.gravityStrength = 0.0f;

        this.alpha = 1.0f;

        this.collidesWithWorld = false;

        this.zRotation = world.random.nextFloat() * ((float) Math.PI * 2F);

        this.spinSpeed = (world.random.nextFloat() - 0.5f) * 0.03f;
    }

    @Override
    public void tick() {
        super.tick();

        this.zRotation += this.spinSpeed;

        float ageProgress = (float)this.age / (float)this.maxAge;
        this.alpha = 1.0f - MathHelper.clamp(ageProgress, 0.0f, 1.0f);

        this.setSprite(spriteProvider.getSprite(this.age, this.maxAge));
    }

    @Override
    protected RenderType getRenderType() {
        return RenderType.PARTICLE_ATLAS_TRANSLUCENT;
    }

    @Override
    public int getBrightness(float tint) {
        return 240;
    }

    @Environment(value=EnvType.CLIENT)
    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(SimpleParticleType particleType, ClientWorld clientWorld,
                                       double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ,
                                       Random random) {
            if (velocityX == 0 && velocityY == 0 && velocityZ == 0) {
                double angle = random.nextDouble() * Math.PI * 2;
                double pitch = (random.nextDouble() - 0.5) * Math.PI;
                double speed = 0.8 + random.nextDouble() * 0.7;

                velocityX = Math.cos(angle) * Math.cos(pitch) * speed;
                velocityY = Math.sin(pitch) * speed;
                velocityZ = Math.sin(angle) * Math.cos(pitch) * speed;
            }

            ExplosionBurstParticle particle = new ExplosionBurstParticle(
                    clientWorld, x, y, z,
                    velocityX, velocityY, velocityZ,
                    this.spriteProvider,
                    this.spriteProvider.getSprite(random)
            );
            particle.setAlpha(1.0f);
            return particle;
        }
    }
}