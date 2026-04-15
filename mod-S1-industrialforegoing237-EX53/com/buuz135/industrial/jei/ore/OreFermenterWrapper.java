// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ore;

import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntryFermenter;
import mezz.jei.api.recipe.IRecipeWrapper;

public class OreFermenterWrapper implements IRecipeWrapper
{
    private final OreFluidEntryFermenter recipe;
    
    public OreFermenterWrapper(final OreFluidEntryFermenter recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)FluidStack.class, (Object)this.recipe.getInput());
        ingredients.setOutput((Class)FluidStack.class, (Object)this.recipe.getOutput());
    }
}
