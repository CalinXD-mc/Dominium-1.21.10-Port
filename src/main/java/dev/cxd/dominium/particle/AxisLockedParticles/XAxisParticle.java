package dev.cxd.dominium.particle.AxisLockedParticles;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.render.Camera;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.joml.Quaternionf;

@Environment(EnvType.CLIENT)
public class XAxisParticle extends BillboardParticle {
    private int delay;

    XAxisParticle(ClientWorld world, double x, double y, double z, int delay, Sprite sprite) {
        super(world, x, y, z, 0.0, 0.0, 0.0, sprite);
        this.scale = 0.0F;
        this.delay = delay;
        this.gravityStrength = 0.0F;
        this.maxAge = 100;
        this.velocityX = 0.0;
        this.velocityY = 0.0;
        this.velocityZ = 0.0;
    }

    @Override
    public float getSize(float tickProgress) {
        float progress = ((float)this.age + tickProgress) / (float)this.maxAge;
        return 128.0F * MathHelper.clamp(progress, 0.0f, 1.0f);
    }

    @Override
    public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) {
        if (this.delay > 0) {
            return;
        }

        float progress = ((float)this.age + tickProgress) / (float)this.maxAge;
        this.alpha = 1.0f - MathHelper.clamp(progress, 0.0f, 1.0f);

        Quaternionf quaternion1 = new Quaternionf();
        quaternion1.rotationY((float) (Math.PI / 2));
        this.render(submittable, camera, quaternion1, tickProgress);

        Quaternionf quaternion2 = new Quaternionf();
        quaternion2.rotationY((float) (Math.PI / 2 + Math.PI));
        this.render(submittable, camera, quaternion2, tickProgress);
    }

    @Override
    protected RenderType getRenderType() {
        return RenderType.PARTICLE_ATLAS_TRANSLUCENT;
    }

    @Override
    public int getBrightness(float tint) {
        return 240;
    }

    @Override
    public void tick() {
        if (this.delay > 0) {
            --this.delay;
            return;
        }
        super.tick();
    }

    @Environment(value=EnvType.CLIENT)
    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(SimpleParticleType particleType, ClientWorld clientWorld,
                                       double d, double e, double f, double g, double h, double i, Random random) {
            XAxisParticle particle = new XAxisParticle(clientWorld, d, e, f, 0, this.spriteProvider.getSprite(random));
            particle.setAlpha(1.0f);
            return particle;
        }
    }
}