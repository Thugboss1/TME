// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.sludge;

import java.util.List;
import net.minecraft.util.text.TextFormatting;
import java.text.DecimalFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import com.buuz135.industrial.utils.ItemStackWeightedItem;
import mezz.jei.api.recipe.IRecipeWrapper;

public class SludgeRefinerRecipeWrapper implements IRecipeWrapper
{
    private ItemStackWeightedItem item;
    private int maxWeight;
    
    public SludgeRefinerRecipeWrapper(final ItemStackWeightedItem item, final int maxWeight) {
        this.item = item;
        this.maxWeight = maxWeight;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)FluidStack.class, (Object)new FluidStack((Fluid)FluidsRegistry.SLUDGE, 1000));
        ingredients.setOutput((Class)ItemStack.class, (Object)this.item.getStack());
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final String chance = "Chance: " + new DecimalFormat("##.##").format(this.item.field_76292_a / (double)this.maxWeight * 100.0) + "%";
        minecraft.field_71466_p.func_78276_b(TextFormatting.DARK_GRAY + chance, recipeWidth / 2 - minecraft.field_71466_p.func_78256_a(chance) / 2, 55, 16777215);
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return null;
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
}
