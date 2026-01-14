package dev.cxd.dominium.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

@Environment(EnvType.CLIENT)
public class ScreenShakeManager {
    private static float shakeIntensity = 0.0f;
    private static int shakeDuration = 0;
    private static int totalDuration = 0;
    private static float currentShakeX = 0.0f;
    private static float currentShakeY = 0.0f;
    private static float currentShakeZ = 0.0f;
    private static float targetShakeX = 0.0f;
    private static float targetShakeY = 0.0f;
    private static float targetShakeZ = 0.0f;
    private static final Random random = Random.create();
    private static int noiseUpdateTimer = 0;

    private static final float LERP_SPEED = 0.3f;
    private static final int NOISE_UPDATE_INTERVAL = 2;

    public static void shake(float intensity, int duration) {
        shakeIntensity = Math.max(shakeIntensity, intensity);
        shakeDuration = Math.max(shakeDuration, duration);
        totalDuration = Math.max(totalDuration, duration);
    }

    public static void tick() {
        if (shakeDuration > 0) {
            shakeDuration--;
            noiseUpdateTimer--;

            float progress = 1.0f - ((float) shakeDuration / (float) totalDuration);
            float decayFactor = 1.0f - easeOutCubic(progress);
            float currentIntensity = shakeIntensity * decayFactor;

            if (noiseUpdateTimer <= 0) {
                noiseUpdateTimer = NOISE_UPDATE_INTERVAL;
                targetShakeX = (random.nextFloat() - 0.5f) * 2.0f * currentIntensity;
                targetShakeY = (random.nextFloat() - 0.5f) * 2.0f * currentIntensity;
                targetShakeZ = (random.nextFloat() - 0.5f) * 2.0f * currentIntensity;
            }

            currentShakeX = MathHelper.lerp(LERP_SPEED, currentShakeX, targetShakeX);
            currentShakeY = MathHelper.lerp(LERP_SPEED, currentShakeY, targetShakeY);
            currentShakeZ = MathHelper.lerp(LERP_SPEED, currentShakeZ, targetShakeZ);

        } else {
            targetShakeX = 0.0f;
            targetShakeY = 0.0f;
            targetShakeZ = 0.0f;

            currentShakeX = MathHelper.lerp(LERP_SPEED * 2, currentShakeX, 0.0f);
            currentShakeY = MathHelper.lerp(LERP_SPEED * 2, currentShakeY, 0.0f);
            currentShakeZ = MathHelper.lerp(LERP_SPEED * 2, currentShakeZ, 0.0f);

            if (Math.abs(currentShakeX) < 0.001f) currentShakeX = 0.0f;
            if (Math.abs(currentShakeY) < 0.001f) currentShakeY = 0.0f;
            if (Math.abs(currentShakeZ) < 0.001f) currentShakeZ = 0.0f;

            if (currentShakeX == 0.0f && currentShakeY == 0.0f && currentShakeZ == 0.0f) {
                shakeIntensity = 0.0f;
                totalDuration = 0;
            }
        }
    }

    private static float easeOutCubic(float t) {
        float f = t - 1.0f;
        return f * f * f + 1.0f;
    }

    public static float getShakeX() {
        return currentShakeX;
    }

    public static float getShakeY() {
        return currentShakeY;
    }

    public static float getShakeZ() {
        return currentShakeZ;
    }

    public static boolean isShaking() {
        return shakeDuration > 0 || shakeIntensity > 0.0f;
    }

    public static void reset() {
        shakeIntensity = 0.0f;
        shakeDuration = 0;
        totalDuration = 0;
        currentShakeX = 0.0f;
        currentShakeY = 0.0f;
        currentShakeZ = 0.0f;
        targetShakeX = 0.0f;
        targetShakeY = 0.0f;
        targetShakeZ = 0.0f;
        noiseUpdateTimer = 0;
    }
}