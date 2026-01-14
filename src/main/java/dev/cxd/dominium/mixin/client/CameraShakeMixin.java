package dev.cxd.dominium.mixin.client;

import dev.cxd.dominium.client.ScreenShakeManager;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public class CameraShakeMixin {

    @Inject(method = "update", at = @At("TAIL"))
    private void onUpdate(BlockView area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (ScreenShakeManager.isShaking()) {
            Camera camera = (Camera) (Object) this;
            CameraAccessor accessor = (CameraAccessor) camera;

            accessor.invokeSetPos(
                    camera.getPos().x + ScreenShakeManager.getShakeX(),
                    camera.getPos().y + ScreenShakeManager.getShakeY(),
                    camera.getPos().z + ScreenShakeManager.getShakeZ()
            );
        }
    }
}