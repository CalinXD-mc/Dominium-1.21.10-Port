package dev.cxd.dominium.item.ban_items;

import dev.cxd.dominium.utils.CanBanPeopleItem;
import dev.cxd.dominium.utils.MarkableItem;
import dev.cxd.dominium.utils.ModRarities;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class GildedOnyxItem extends Item implements CanBanPeopleItem, MarkableItem {
    private final ModRarities rarity;

    public GildedOnyxItem(Settings settings, int attackDamage, float attackSpeed, ToolMaterial toolMaterial, ModRarities rarity) {
        super(settings.sword(toolMaterial, attackDamage, attackSpeed));
        this.rarity = rarity;
    }


    @Override
    public Text getName(ItemStack stack) {
        Text baseName = super.getName(stack);

        return baseName.copy().setStyle(Style.EMPTY.withColor(rarity.color));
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
