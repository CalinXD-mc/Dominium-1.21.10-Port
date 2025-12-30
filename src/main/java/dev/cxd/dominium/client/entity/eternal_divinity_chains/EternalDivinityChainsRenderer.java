package dev.cxd.dominium.client.entity.eternal_divinity_chains;

import dev.cxd.dominium.Dominium;
import dev.cxd.dominium.entity.EternalDivinityChainsEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public class EternalDivinityChainsRenderer extends MobEntityRenderer<EternalDivinityChainsEntity, EternalDivinityChainsRenderState, EternalDivinityChainsModel> {


    public EternalDivinityChainsRenderer(EntityRendererFactory.Context context) {
        super(context, new EternalDivinityChainsModel(context.getPart(EternalDivinityChainsModel.ETERNAL_DIVINITY_CHAINS)), 0.35f);
    }

    @Override
    public Identifier getTexture(EternalDivinityChainsRenderState state) {
        return Identifier.of(Dominium.MOD_ID, "textures/entity/gilded_chains.png");
    }

    @Override
    public void render(EternalDivinityChainsRenderState state, MatrixStack matrixStack,
                       OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) {
        matrixStack.scale(1f, 1f, 1f);
        super.render(state, matrixStack, orderedRenderCommandQueue, cameraRenderState);
    }

    @Override
    public EternalDivinityChainsRenderState createRenderState() {
        return new EternalDivinityChainsRenderState();
    }

    @Override
    public void updateRenderState(EternalDivinityChainsEntity livingEntity, EternalDivinityChainsRenderState livingEntityRenderState, float f) {
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
        livingEntityRenderState.idleAnimationState.copyFrom(livingEntity.idleAnimationState);
        livingEntityRenderState.spawnAnimationState.copyFrom(livingEntity.spawnAnimationState);
    }
}
