package dev.cxd.dominium.item.ban_items;

import dev.cxd.dominium.item.CustomRarityItem;
import dev.cxd.dominium.utils.CanBanPeopleItem;
import dev.cxd.dominium.utils.MarkableItem;
import dev.cxd.dominium.utils.ModRarities;
import io.netty.buffer.Unpooled;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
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

public class BrokenEternalDivinityItem extends CustomRarityItem implements MarkableItem, CanBanPeopleItem {

    public BrokenEternalDivinityItem(Settings settings, ModRarities rarity) {
        super(settings, rarity);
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