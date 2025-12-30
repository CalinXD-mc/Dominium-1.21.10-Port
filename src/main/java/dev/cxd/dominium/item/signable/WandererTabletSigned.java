package dev.cxd.dominium.item.signable;

import dev.cxd.dominium.init.ModComponents;
import dev.cxd.dominium.item.CustomRarityItem;
import dev.cxd.dominium.utils.ModRarities;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.function.Consumer;

public class WandererTabletSigned extends CustomRarityItem {
    public WandererTabletSigned(Settings settings, ModRarities rarity) {
        super(settings, rarity);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
        String desc = ModComponents.getPlayerNameForSoulOwning(stack).orElse("");
        String debugOne = ModComponents.getVesselUuid(stack).orElse("");

        if ((desc == null || desc.isEmpty()) && (debugOne == null || debugOne.isEmpty())) {
            textConsumer.accept(Text.literal("ERM, /give?").formatted(Formatting.GOLD, Formatting.ITALIC));
        } else {
            if (desc != null && !desc.isEmpty()) {
                textConsumer.accept(Text.literal("Bound to " + desc).formatted(Formatting.AQUA));
            }
            if (debugOne != null && !debugOne.isEmpty() && type.isAdvanced()) {
                textConsumer.accept(Text.literal("Debug UUID: " + debugOne).formatted(Formatting.DARK_GRAY));
            }
        }

        super.appendTooltip(stack, context, displayComponent, textConsumer, type);
    }
}