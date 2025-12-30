package dev.cxd.dominium.client.entity.eternal_divinity_chains;

import dev.cxd.dominium.Dominium;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class EternalDivinityChainsModel extends EntityModel<EternalDivinityChainsRenderState> {

	public static final EntityModelLayer ETERNAL_DIVINITY_CHAINS = new EntityModelLayer(Identifier.of(Dominium.MOD_ID, "eternal_divinity_chains"), "main");

	private final ModelPart root;

	private final Animation idlingAnimation;
	private final Animation spawnAnimation;

	public EternalDivinityChainsModel(ModelPart root) {
		super(root);
		this.root = root.getChild("root");

		this.idlingAnimation = EternalDivinityChainsAnimations.IDLE.createAnimation(root);
		this.spawnAnimation = EternalDivinityChainsAnimations.SPAWN.createAnimation(root);
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.of(0.0F, 12.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		ModelPartData chain1 = root.addChild("chain1", ModelPartBuilder.create(), ModelTransform.of(0.0F, -1.5F, 0.0F, -0.4363F, 0.0F, 0.0F));

		ModelPartData bone1 = chain1.addChild("bone1", ModelPartBuilder.create().uv(0, 0).cuboid(-8.0F, -1.5F, -8.0F, 16.0F, 3.0F, 16.0F, new Dilation(0.001F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

		ModelPartData chain2 = root.addChild("chain2", ModelPartBuilder.create(), ModelTransform.of(0.0F, -1.5F, 0.0F, 0.4363F, 0.0F, 0.0F));

		ModelPartData bone2 = chain2.addChild("bone2", ModelPartBuilder.create().uv(0, 19).cuboid(-8.0F, -1.5F, -8.0F, 16.0F, 3.0F, 16.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}


	@Override
	public void setAngles(EternalDivinityChainsRenderState state) {
		super.setAngles(state);

		this.spawnAnimation.apply(state.spawnAnimationState, state.age, 1f);
		this.idlingAnimation.apply(state.idleAnimationState, state.age, 1f);

	}
}