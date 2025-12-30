package dev.cxd.dominium.item;

import dev.cxd.dominium.utils.ModRarities;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class SoulOrbItem extends CustomRarityItem {
    public SoulOrbItem(Settings settings, ModRarities rarity) {
        super(settings, rarity);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
        if (MinecraftClient.getInstance().options.advancedItemTooltips) {
            textConsumer.accept(Text.literal("Obtained by Killing a Player on Soul Sand.").formatted(Formatting.GRAY));
        }
        super.appendTooltip(stack, context, displayComponent, textConsumer, type);
    }
}
