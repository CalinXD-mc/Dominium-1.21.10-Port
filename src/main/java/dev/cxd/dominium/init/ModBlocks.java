package dev.cxd.dominium.init;

import dev.cxd.dominium.Dominium;
import dev.cxd.dominium.block.*;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {

    public static final Block SOUL_SANDSTONE = registerBlock("soul_sandstone",
            settings -> new Block(settings
                    .mapColor(MapColor.BROWN)
                    .sounds(BlockSoundGroup.STONE)
                    .strength(0.8F, 0.8F)
                    .requiresTool()
            ));

    public static final Block SMOOTH_SOUL_SANDSTONE = registerBlock("smooth_soul_sandstone",
            settings -> new Block(settings
                    .mapColor(MapColor.BROWN)
                    .sounds(BlockSoundGroup.STONE)
                    .strength(2.0F, 6.0F)
                    .requiresTool()
            ));

    public static final Block SMOOTH_SOUL_SANDSTONE_STAIRS = registerBlock("smooth_soul_sandstone_stairs",
            settings -> new StairsBlock(
                    ModBlocks.SMOOTH_SOUL_SANDSTONE.getDefaultState(),
                    settings
            ));

    public static final Block SMOOTH_SOUL_SANDSTONE_SLAB = registerBlock("smooth_soul_sandstone_slab",
            settings -> new SlabBlock(settings));

    public static final Block SMOOTH_SOUL_SANDSTONE_WALL = registerBlock("smooth_soul_sandstone_wall",
            settings -> new WallBlock(settings));

    public static final Block SOUL_GLASS = registerBlock("soul_glass",
            settings -> new SoulGlass(settings
                    .nonOpaque()
                    .sounds(BlockSoundGroup.GLASS)
            ));

    public static final Block WAYSTONE = registerBlock("waystone",
            settings -> new WaystoneBlock(settings
                    .mapColor(MapColor.GRAY)
                    .sounds(BlockSoundGroup.LODESTONE)
                    .strength(4.0F, 50.0F)
                    .requiresTool()
                    .nonOpaque()
                    .solidBlock(Blocks::never)
                    .blockVision(Blocks::never)
            ));

    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> factory) {
        Identifier id = Identifier.of(Dominium.MOD_ID, name);

        AbstractBlock.Settings settings = AbstractBlock.Settings.create()
                .registryKey(RegistryKey.of(RegistryKeys.BLOCK, id));

        Block block = factory.apply(settings);

        Registry.register(Registries.BLOCK, id, block);
        registerBlockItem(name, block);

        return block;
    }

    private static void registerBlockItem(String name, Block block) {
        Identifier id = Identifier.of(Dominium.MOD_ID, name);

        Registry.register(
                Registries.ITEM,
                id,
                new BlockItem(block, new Item.Settings()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, id)))
        );
    }

    public static void initialize() {
        Dominium.LOGGER.info("Initializing Mod Blocks for " + Dominium.MOD_ID);
    }
}
