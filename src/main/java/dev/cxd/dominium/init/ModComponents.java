package dev.cxd.dominium.init;

import dev.cxd.dominium.Dominium;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import org.ladysnake.cca.api.v3.world.WorldComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.world.WorldComponentInitializer;

import java.util.Optional;

public class ModComponents implements WorldComponentInitializer {

    @Override
    public void registerWorldComponentFactories(WorldComponentFactoryRegistry registry) {}

    // Helper method to get custom data component
    private static NbtComponent getCustomData(ItemStack stack) {
        return stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
    }

    // Helper method to set custom data component
    private static void setCustomData(ItemStack stack, NbtComponent data) {
        stack.set(DataComponentTypes.CUSTOM_DATA, data);
    }

    public static void setVesselUuid(ItemStack stack, String uuid) {
        NbtComponent currentData = getCustomData(stack);
        NbtComponent newData = currentData.apply(nbt -> nbt.putString("vessel_uuid", uuid));
        setCustomData(stack, newData);
    }

    public static Optional<String> getVesselUuid(ItemStack stack) {
        return getCustomData(stack).copyNbt().getString("vessel_uuid");
    }

    public static void setPlayerNameForSoulOwning(ItemStack stack, String name) {
        NbtComponent currentData = getCustomData(stack);
        NbtComponent newData = currentData.apply(nbt -> nbt.putString("player_name_for_soul_owning", name));
        setCustomData(stack, newData);
    }

    public static Optional<String> getPlayerNameForSoulOwning(ItemStack stack) {
        return getCustomData(stack).copyNbt().getString("player_name_for_soul_owning");
    }

    public static Optional<Integer> getContractSigned(ItemStack stack) {
        return getCustomData(stack).copyNbt().getInt("contract_signed");
    }

    public static void setContractSigned(ItemStack stack, int signed) {
        NbtComponent currentData = getCustomData(stack);
        NbtComponent newData = currentData.apply(nbt -> nbt.putInt("contract_signed", signed));
        setCustomData(stack, newData);
    }

    public static Optional<Integer> getWandererTabletSigned(ItemStack stack) {
        return getCustomData(stack).copyNbt().getInt("wandering_tablet_signed");
    }

    public static void setWandererTabletSigned(ItemStack stack, int signed) {
        NbtComponent currentData = getCustomData(stack);
        NbtComponent newData = currentData.apply(nbt -> nbt.putInt("wandering_tablet_signed", signed));
        setCustomData(stack, newData);
    }

    public static void initialize() {
        Dominium.LOGGER.info("Initializing Mod Components for " + Dominium.MOD_ID);
    }
}