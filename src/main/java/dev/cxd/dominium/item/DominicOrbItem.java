package dev.cxd.dominium.item;

import dev.cxd.dominium.config.ModConfig;
import dev.cxd.dominium.utils.ModRarities;import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.function.Consumer;

public class DominicOrbItem extends CustomRarityItem {
    public DominicOrbItem(Settings settings, ModRarities rarity) {
        super(settings, rarity);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
        if (ModConfig.dominicOrbsInSurvival) {
            if (type.isAdvanced()) {
                textConsumer.accept(Text.literal("Obtained by killing Withers.").formatted(Formatting.GRAY, Formatting.OBFUSCATED));
            }
        } else {
            if (type.isAdvanced()) {
                textConsumer.accept(Text.literal("Obtained by Something a Something with Something.").formatted(Formatting.GRAY, Formatting.OBFUSCATED));
            }
        }
        super.appendTooltip(stack, context, displayComponent, textConsumer, type);
    }
}