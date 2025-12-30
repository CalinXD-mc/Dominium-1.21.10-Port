package dev.cxd.dominium.init;

import dev.cxd.dominium.Dominium;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {

    public static final SimpleParticleType CHANT = FabricParticleTypes.simple();
    public static final SimpleParticleType DOMINIC_SYMBOL = FabricParticleTypes.simple();
    public static final SimpleParticleType DOMINIC_BALL = FabricParticleTypes.simple();

    public static void initialize() {
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "chant"), CHANT);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "dominic_symbol"), DOMINIC_SYMBOL);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "dominic_ball"), DOMINIC_BALL);
    }
}
