package dev.cxd.dominium.item.ban_items;

import dev.cxd.dominium.init.ModItems;
import dev.cxd.dominium.item.CustomRarityItem;
import dev.cxd.dominium.utils.CanBanPeopleItem;
import dev.cxd.dominium.utils.MarkableItem;
import dev.cxd.dominium.utils.ModRarities;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class EternalDivinityItem extends CustomRarityItem implements MarkableItem, CanBanPeopleItem {

    public EternalDivinityItem(Settings settings, ModRarities rarity) {
        super(settings, rarity);
    }

    public static int getDurability(ItemStack stack) {
        NbtComponent data = stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        if (data.copyNbt().contains("CustomDurability")) {
            return data.copyNbt().getInt("CustomDurability").get();
        }
        return 3;
    }

    public static void setDurability(ItemStack stack, int durability) {
        NbtComponent currentData = stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        NbtComponent newData = currentData.apply(nbt -> nbt.putInt("CustomDurability", durability));
        stack.set(DataComponentTypes.CUSTOM_DATA, newData);
    }

    private void decreaseDurability(ItemStack stack) {
        int durability = getDurability(stack) - 1;
        setDurability(stack, durability);
        if (durability <= 0) stack.setCount(0);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {
        super.inventoryTick(stack, world, entity, slot);

        if (!stack.isOf(ModItems.ETERNAL_DIVINITY)) return;
        int durability = EternalDivinityItem.getDurability(stack);
        if (durability != 0) return;

        stack.setCount(0);
    }

    @Override
    public boolean isItemBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getItemBarStep(ItemStack stack) {
        int max = 3;
        int current = getDurability(stack);
        return Math.round(13.0F * current / max);
    }

    @Override
    public int getItemBarColor(ItemStack stack) {
        return 0xF4CD69; // orange bar color
    }

    @Override
    public void setMark(ItemStack stack, String mark) {
        NbtComponent currentData = stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        NbtComponent newData = currentData.apply(nbt -> nbt.putString("Mark", mark));
        stack.set(DataComponentTypes.CUSTOM_DATA, newData);
    }

    @Override
    public String getMark(ItemStack stack) {
        NbtComponent data = stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        return data.copyNbt().getString("Mark").orElse("");
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
        String mark = getMark(stack);
        if (!mark.isEmpty()) {
            textConsumer.accept(Text.literal(mark).formatted(Formatting.GOLD));
        }
        super.appendTooltip(stack, context, displayComponent, textConsumer, type);
    }
}
