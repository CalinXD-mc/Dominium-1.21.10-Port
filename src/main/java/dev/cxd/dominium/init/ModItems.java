package dev.cxd.dominium.init;

import dev.cxd.dominium.Dominium;
import dev.cxd.dominium.item.*;
import dev.cxd.dominium.item.ban_items.*;
import dev.cxd.dominium.item.experimental.MarkerItem;
import dev.cxd.dominium.item.signable.*;
import dev.cxd.dominium.item.CustomRarityItem;
import dev.cxd.dominium.utils.ModRarities;
import dev.cxd.dominium.utils.ModToolMaterials;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    //Materials
    public static final Item ANCIENT_BONE_ALLOY = registerItem("ancient_bone_alloy",
            setting -> new CustomRarityItem(setting.maxCount(64).fireproof(), ModRarities.DOMINIC));

    public static final Item ANCIENT_BONE_ALLOY_CHUNK = registerItem("ancient_bone_alloy_chunk",
            setting -> new CustomRarityItem(setting.maxCount(64).fireproof(), ModRarities.DOMINIC));

    public static final Item ETERNAL_DIVINITY_PIECE1 = registerItem("broken_piece_1",
            setting -> new CustomRarityItem(setting.maxCount(1).fireproof(), ModRarities.DOMINIC));

    public static final Item ETERNAL_DIVINITY_PIECE2 = registerItem("broken_piece_2",
            setting -> new CustomRarityItem(setting.maxCount(1).fireproof(), ModRarities.DOMINIC));

    public static final Item ETERNAL_DIVINITY_PIECE3 = registerItem("broken_piece_3",
            setting -> new CustomRarityItem(setting.maxCount(1).fireproof(), ModRarities.DOMINIC));


    //Signable
    public static final Item CONTRACT = registerItem("contract",
            setting -> new ContractUnsignedItem(setting.maxCount(1), ModRarities.CONTRACT));

    public static final Item CONTRACT_SIGNED = registerItem("contract_signed",
            setting -> new ContractSigned(setting.maxCount(1), ModRarities.CONTRACT));

    public static final Item WANDERER_TABLET = registerItem("wanderer_tablet",
            setting -> new WandererTabletUnsigned(setting.maxCount(1), ModRarities.CONTRACT));

    public static final Item SIGNED_WANDERER_TABLET = registerItem("wanderer_tablet_signed",
            setting -> new WandererTabletSigned(setting.maxCount(1), ModRarities.CONTRACT));


    //Orbs
    public static final Item DOMINIC_ORB = registerItem("dominic_orb",
            setting -> new DominicOrbItem(setting.maxCount(16).fireproof(), ModRarities.DOMINIC));

    public static final Item SOUL_ORB = registerItem("soul_orb",
            setting -> new SoulOrbItem(setting.maxCount(16).fireproof(), ModRarities.CONTRACT));

    public static final Item GILDED_ONYX = registerItem("gilded_onyx",
            setting -> new GildedOnyxItem(
                    setting.maxCount(1),
                    10,
                    -3.0f,
                    ModToolMaterials.DOMINIC,
                    ModRarities.DOMINIC
            ));

    public static final Item ETERNAL_DIVINITY = registerItem("eternal_divinity",
            setting -> new EternalDivinityItem(setting.maxCount(1).fireproof(), ModRarities.DOMINIC));

    public static final Item BROKEN_ETERNAL_DIVINITY = registerItem("broken_eternal_divinity",
            setting -> new BrokenEternalDivinityItem(setting.maxCount(1).fireproof(), ModRarities.DOMINIC));


    //Misc
    public static final Item ITEM_MARKER = registerItem("item_marker",
            setting -> new MarkerItem(setting.maxCount(1), " "));

    private static Item registerItem(String name, Function<Item.Settings, Item> function) {
        Identifier id = Identifier.of(Dominium.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, id, function.apply(new Item.Settings().registryKey(key)));
    }

    public static void initialize() {
        Dominium.LOGGER.info("Initializing Mod Items for " + Dominium.MOD_ID);
    }

}