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

    public static final SimpleParticleType X_LOCKED_PARTICLE = FabricParticleTypes.simple();
    public static final SimpleParticleType Y_LOCKED_PARTICLE = FabricParticleTypes.simple();
    public static final SimpleParticleType Z_LOCKED_PARTICLE = FabricParticleTypes.simple();

    public static final SimpleParticleType EXPLOSION_BURST = FabricParticleTypes.simple();

    public static void initialize() {
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "chant"), CHANT);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "dominic_symbol"), DOMINIC_SYMBOL);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "dominic_ball"), DOMINIC_BALL);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "x_particle"), X_LOCKED_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "y_particle"), Y_LOCKED_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "z_particle"), Z_LOCKED_PARTICLE);
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of(Dominium.MOD_ID, "explosion_burst"), EXPLOSION_BURST);
    }
}
