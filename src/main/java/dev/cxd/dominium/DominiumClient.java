package dev.cxd.dominium;

import dev.cxd.dominium.client.entity.eternal_divinity_chains.EternalDivinityChainsModel;
import dev.cxd.dominium.client.entity.eternal_divinity_chains.EternalDivinityChainsRenderer;
import dev.cxd.dominium.init.ModBlocks;
import dev.cxd.dominium.init.ModEntities;
import dev.cxd.dominium.init.ModParticles;
import dev.cxd.dominium.network.ScreenShakeS2CPacket;
import dev.cxd.dominium.particle.AxisLockedParticles.XAxisParticle;
import dev.cxd.dominium.particle.AxisLockedParticles.YAxisParticle;
import dev.cxd.dominium.particle.AxisLockedParticles.ZAxisParticle;
import dev.cxd.dominium.particle.ChantDirectionalLockedParticle;
import dev.cxd.dominium.particle.DominicSymbolParticle;
import dev.cxd.dominium.particle.ExplosionBurstParticle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.particle.GlowParticle;
import net.minecraft.client.render.BlockRenderLayer;

@Environment(EnvType.CLIENT)
public class DominiumClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        BlockRenderLayerMap.putBlock(ModBlocks.SOUL_GLASS, BlockRenderLayer.TRANSLUCENT);

        EntityRendererRegistry.register(ModEntities.ETERNAL_DIVINITY_CHAINS, EternalDivinityChainsRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(EternalDivinityChainsModel.ETERNAL_DIVINITY_CHAINS, EternalDivinityChainsModel::getTexturedModelData);

        ParticleFactoryRegistry.getInstance().register(ModParticles.CHANT, ChantDirectionalLockedParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.DOMINIC_SYMBOL, DominicSymbolParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.DOMINIC_BALL, GlowParticle.ElectricSparkFactory::new);

        ParticleFactoryRegistry.getInstance().register(ModParticles.X_LOCKED_PARTICLE, XAxisParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.Y_LOCKED_PARTICLE, YAxisParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(ModParticles.Z_LOCKED_PARTICLE, ZAxisParticle.Factory::new);

        ParticleFactoryRegistry.getInstance().register(ModParticles.EXPLOSION_BURST, ExplosionBurstParticle.Factory::new);

        ScreenShakeS2CPacket.registerClient();
    }
}
