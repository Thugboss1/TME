// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes.jei;

import java.text.NumberFormat;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import java.util.Collection;
import java.util.List;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;

public class ForestryTooltipCallback implements ITooltipCallback<ItemStack>
{
    private final ArrayListMultimap<Integer, String> tooltips;
    
    public ForestryTooltipCallback() {
        this.tooltips = (ArrayListMultimap<Integer, String>)ArrayListMultimap.create();
    }
    
    public void onTooltip(final int index, final boolean input, final ItemStack ingredient, final List<String> tooltip) {
        final List<String> tip = this.tooltips.get((Object)index);
        if (!tip.isEmpty()) {
            tooltip.addAll(tip);
        }
    }
    
    public void addFortuneTooltip(final int index) {
        this.tooltips.get((Object)index).add(TextFormatting.GRAY + Translator.translateToLocalFormatted("for.jei.fortune", new Object[0]));
    }
    
    public void addChanceTooltip(final int index, float chance) {
        if (chance < 0.0f) {
            chance = 0.0f;
        }
        else if (chance > 1.0) {
            chance = 1.0f;
        }
        final NumberFormat percentFormat = NumberFormat.getPercentInstance();
        percentFormat.setMaximumFractionDigits(2);
        final String chanceString = String.valueOf(percentFormat.format(chance));
        this.tooltips.get((Object)index).add(TextFormatting.GRAY + Translator.translateToLocalFormatted("for.jei.chance", chanceString));
    }
}
