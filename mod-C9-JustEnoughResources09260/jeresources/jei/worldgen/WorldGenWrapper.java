// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.worldgen;

import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.ScaledResolution;
import java.util.Iterator;
import net.minecraft.enchantment.Enchantment;
import com.google.common.base.Objects;
import jeresources.api.drop.LootDrop;
import jeresources.config.Settings;
import jeresources.api.conditionals.Conditional;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.LinkedList;
import jeresources.util.TranslationHelper;
import jeresources.util.Font;
import jeresources.util.RenderHelper;
import net.minecraft.client.Minecraft;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import jeresources.entry.WorldGenEntry;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.recipe.IRecipeWrapper;

public class WorldGenWrapper implements IRecipeWrapper, ITooltipCallback<ItemStack>
{
    protected static final int X_OFFSET = 29;
    protected static final int Y_OFFSET = 52;
    protected static final int X_AXIS_SIZE = 128;
    protected static final int Y_AXIS_SIZE = 40;
    private final WorldGenEntry worldGenEntry;
    
    public WorldGenWrapper(final WorldGenEntry worldGenEntry) {
        this.worldGenEntry = worldGenEntry;
    }
    
    public int getLineColor() {
        return this.worldGenEntry.getColour();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)this.worldGenEntry.getBlock());
        ingredients.setOutputs(VanillaTypes.ITEM, (List)this.worldGenEntry.getBlockAndDrops());
    }
    
    public ItemStack getBlock() {
        return this.worldGenEntry.getBlock();
    }
    
    public List<ItemStack> getDrops() {
        return this.worldGenEntry.getDrops();
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final float[] array = this.worldGenEntry.getChances();
        double max = 0.0;
        for (final double d : array) {
            if (d > max) {
                max = d;
            }
        }
        double xPrev = 29.0;
        double yPrev = 52.0;
        final double space = 128.0 / ((array.length - 1) * 1.0);
        for (int i = 0; i < array.length; ++i) {
            final double value = array[i];
            final double y = 52.0 - value / max * 40.0;
            if (i > 0) {
                final double x = xPrev + space;
                RenderHelper.drawLine(xPrev, yPrev, x, y, this.getLineColor());
                xPrev = x;
            }
            yPrev = y;
        }
        final int xPercents = 27;
        final int yPercents = 45;
        final String minPercent = "0%";
        final int minPercentWidth = Font.small.getStringWidth("0%");
        Font.small.print("0%", 27 - minPercentWidth, 45);
        final String maxPercent = String.format("%.2f", max * 100.0) + "%";
        final int maxPercentWidth = Font.small.getStringWidth(maxPercent);
        Font.small.print(maxPercent, 27 - maxPercentWidth, 5);
        final int yLabels = 52;
        final int xLabels = 29;
        final int minLabel = this.worldGenEntry.getMinY();
        final int minLabelWidth = Font.small.getStringWidth(String.valueOf(minLabel));
        final int minLabelOffset = 29 - minLabelWidth / 2;
        Font.small.print(minLabel, minLabelOffset, 52);
        final int maxLabel = this.worldGenEntry.getMaxY();
        final int maxLabelWidth = Font.small.getStringWidth(String.valueOf(maxLabel));
        final int maxLabelOffset = 157 - maxLabelWidth / 2;
        Font.small.print(maxLabel, maxLabelOffset, 52);
        final int midLabel = (maxLabel + minLabel) / 2;
        final int midLabelWidth = Font.small.getStringWidth(String.valueOf(midLabel));
        final int midLabelOffset = 93 - midLabelWidth / 2;
        Font.small.print(midLabel, midLabelOffset, 52);
        Font.small.print(TranslationHelper.translateToLocal("jer.worldgen.drops"), 5, 58);
        final String dimension = TranslationHelper.tryDimensionTranslate(this.worldGenEntry.getDimension());
        final int x2 = (recipeWidth - Font.normal.getStringWidth(dimension)) / 2;
        Font.normal.print(dimension, x2, 0);
    }
    
    @Nullable
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        List<String> tooltip = new LinkedList<String>();
        if (this.onGraph(mouseX, mouseY)) {
            tooltip = this.getLineTooltip(mouseX, tooltip);
        }
        return tooltip;
    }
    
    public void onTooltip(final int slotIndex, final boolean input, final ItemStack ingredient, final List<String> tooltip) {
        tooltip.addAll(this.getItemStackTooltip(slotIndex, ingredient));
    }
    
    private List<String> getItemStackTooltip(final int slot, final ItemStack itemStack) {
        final List<String> tooltip = new LinkedList<String>();
        if (itemStack != null && slot == 0) {
            if (this.worldGenEntry.isSilkTouchNeeded()) {
                tooltip.add(Conditional.silkTouch.toString());
            }
            final List<String> biomes = this.worldGenEntry.getBiomeRestrictions();
            if (biomes.size() > 0) {
                tooltip.add(TranslationHelper.translateToLocal("jer.worldgen.biomes") + ":");
                tooltip.addAll(biomes);
            }
            if (Settings.showDevData) {
                tooltip.add(TranslationHelper.translateToLocal("jer.worldgen.averageChunk") + ":");
                tooltip.add("" + this.worldGenEntry.getAverageBlockCountPerChunk());
            }
        }
        else {
            tooltip.add(TranslationHelper.translateToLocal("jer.worldgen.average"));
            String previousChanceString = null;
            for (final LootDrop dropItem : this.worldGenEntry.getLootDrops(itemStack)) {
                final String chanceString = dropItem.chanceString();
                if (Objects.equal((Object)chanceString, (Object)previousChanceString)) {
                    continue;
                }
                previousChanceString = chanceString;
                String line = "  ";
                if (dropItem.fortuneLevel > 0) {
                    line += Enchantment.func_180305_b("fortune").func_77316_c(dropItem.fortuneLevel);
                }
                else {
                    line += TranslationHelper.translateToLocal("jer.worldgen.base");
                }
                line = line + ": " + chanceString;
                tooltip.add(line);
            }
        }
        return tooltip;
    }
    
    private List<String> getLineTooltip(final int mouseX, final List<String> tooltip) {
        final double exactMouseX = getExactMouseX(mouseX);
        final float[] chances = this.worldGenEntry.getChances();
        final double space = 128.0 / (chances.length * 1.0);
        final int index = (int)((exactMouseX - 29.0 + 1.0) / space);
        final int yValue = index + this.worldGenEntry.getMinY();
        if (index >= 0 && index < chances.length) {
            final float chance = chances[index] * 100.0f;
            final String percent = (chance > 0.01f || chance == 0.0f) ? String.format(" (%.2f%%)", chance) : " <0.01%";
            tooltip.add("Y: " + yValue + percent);
        }
        return tooltip;
    }
    
    private static double getExactMouseX(final int mouseX) {
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution scaledresolution = new ScaledResolution(mc);
        final int scaledWidth = scaledresolution.func_78326_a();
        final double mouseXExact = Mouse.getX() * scaledWidth / (double)mc.field_71443_c;
        final double mouseXFraction = mouseXExact - Math.floor(mouseXExact);
        return mouseX + mouseXFraction;
    }
    
    private boolean onGraph(final int mouseX, final int mouseY) {
        return mouseX >= 28 && mouseX < 157 && mouseY >= 11 && mouseY < 52;
    }
}
