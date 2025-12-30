package dev.cxd.dominium.init;

public class DominiumInitializer {
    public static void init() {
        ModBlocks.initialize();
        ModBlocks.initialize();
        ModComponents.initialize();
        ModEntities.initialize();
        ModEvents.initialize();
        ModItemGroups.initialize();
        ModItems.initialize();
        ModParticles.initialize();
        ModSounds.initialize();
        ModStatusEffects.initialize();
    }
}