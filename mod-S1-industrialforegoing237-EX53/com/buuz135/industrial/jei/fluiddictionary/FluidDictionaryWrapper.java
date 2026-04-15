// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.fluiddictionary;

import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import com.buuz135.industrial.api.recipe.FluidDictionaryEntry;
import mezz.jei.api.recipe.IRecipeWrapper;

public class FluidDictionaryWrapper implements IRecipeWrapper
{
    private final FluidDictionaryEntry entry;
    
    public FluidDictionaryWrapper(final FluidDictionaryEntry entry) {
        this.entry = entry;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)FluidStack.class, (Object)new FluidStack(FluidRegistry.getFluid(this.entry.getFluidOrigin()), 100));
        ingredients.setOutput((Class)FluidStack.class, (Object)new FluidStack(FluidRegistry.getFluid(this.entry.getFluidResult()), (int)(100.0 * this.entry.getRatio())));
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Arrays.asList(new String[0]);
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
}
