package dev.cxd.dominium.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.render.Camera;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ShriekParticleEffect;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public class ChantDirectionalLockedParticle extends BillboardParticle {
    private static final Vector3f field_38334 = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();
    private static final Vector3f field_38335 = new Vector3f(-1.0F, -1.0F, 0.0F);
    private static final float X_ROTATION = 1.0472F;
    private int delay;
    private boolean isActive;

    ChantDirectionalLockedParticle(ClientWorld world, double x, double y, double z, int delay, Sprite sprite) {
        super(world, x, y, z, 0.0, 0.0, 0.0, sprite);
        this.scale = 4.0F;
        this.delay = delay;
        this.gravityStrength = 0.0F;
        this.maxAge = 200;
        this.velocityX = 0.0;
        this.velocityY = 0.0;
        this.velocityZ = 0.0;
        this.isActive = true;
    }

    @Override
    public float getSize(float tickProgress) {
        return this.scale * MathHelper.clamp(((float)this.age + tickProgress) / (float)this.maxAge * 0.75f, 0.0f, 1.0f);
    }

    @Override
    public void render(BillboardParticleSubmittable submittable, Camera camera, float tickProgress) {
        if (this.delay > 0) {
            return;
        }

        this.alpha = 1.0f - MathHelper.clamp(((float) this.age + tickProgress) / (float) this.maxAge, 0.0f, 1.0f);

        Quaternionf q1 = new Quaternionf();
        q1.rotationX((float) (Math.PI / 2));
        this.render(submittable, camera, q1, tickProgress);

        Quaternionf q2 = new Quaternionf();
        q2.rotationYXZ((float) -Math.PI, (float) -(Math.PI / 2), 0.0f);
        this.render(submittable, camera, q2, tickProgress);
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

    public void activate() {
        this.isActive = true;
    }

    @Environment(value=EnvType.CLIENT)
    public static class Factory
            implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {this.spriteProvider = spriteProvider;}

        @Override
        public Particle createParticle(SimpleParticleType shriekParticleEffect, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i, Random random) {
            ChantDirectionalLockedParticle shriekParticle = new ChantDirectionalLockedParticle(clientWorld, d, e, f, 1, this.spriteProvider.getSprite(random));
            shriekParticle.setAlpha(1.0f);
            return shriekParticle;
        }
    }
}
