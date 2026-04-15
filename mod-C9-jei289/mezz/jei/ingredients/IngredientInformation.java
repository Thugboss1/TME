// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.Arrays;
import java.util.Collections;
import mezz.jei.color.ColorNamer;
import java.awt.Color;
import mezz.jei.Internal;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import net.minecraft.util.StringUtils;
import mezz.jei.util.Translator;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import mezz.jei.config.Config;
import java.util.List;
import java.util.Set;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;

public final class IngredientInformation
{
    private IngredientInformation() {
    }
    
    public static <T> String getDisplayName(final T ingredient, final IIngredientHelper<T> ingredientHelper) {
        final String displayName = ingredientHelper.getDisplayName(ingredient);
        return removeChatFormatting(displayName);
    }
    
    public static <T> List<String> getTooltipStrings(final T ingredient, final IIngredientRenderer<T> ingredientRenderer, final Set<String> toRemove) {
        final ITooltipFlag.TooltipFlags tooltipFlag = Config.getSearchAdvancedTooltips() ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL;
        final Minecraft minecraft = Minecraft.func_71410_x();
        final List<String> tooltip = ingredientRenderer.getTooltip(minecraft, ingredient, (ITooltipFlag)tooltipFlag);
        final List<String> cleanTooltip = new ArrayList<String>(tooltip.size());
        for (String line : tooltip) {
            line = removeChatFormatting(line);
            line = Translator.toLowercaseWithLocale(line);
            for (final String excludeWord : toRemove) {
                line = line.replace(excludeWord, "");
            }
            if (!StringUtils.func_151246_b(line)) {
                cleanTooltip.add(line);
            }
        }
        return cleanTooltip;
    }
    
    private static String removeChatFormatting(final String string) {
        final String withoutFormattingCodes = TextFormatting.func_110646_a(string);
        return (withoutFormattingCodes == null) ? "" : withoutFormattingCodes;
    }
    
    public static <V> Collection<String> getColorStrings(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        final Iterable<Color> colors = ingredientHelper.getColors(ingredient);
        final ColorNamer colorNamer = Internal.getColorNamer();
        return colorNamer.getColorNames(colors, true);
    }
    
    public static <V> List<String> getUniqueIdsWithWildcard(final IIngredientHelper<V> ingredientHelper, final V ingredient) {
        final String uid = ingredientHelper.getUniqueId(ingredient);
        final String uidWild = ingredientHelper.getWildcardId(ingredient);
        if (uid.equals(uidWild)) {
            return Collections.singletonList(uid);
        }
        return Arrays.asList(uid, uidWild);
    }
}
