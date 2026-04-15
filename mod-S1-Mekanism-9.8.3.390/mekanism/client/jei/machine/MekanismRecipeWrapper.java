// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine;

import mezz.jei.api.recipe.IRecipeWrapper;
import mekanism.common.recipe.machines.MachineRecipe;

public abstract class MekanismRecipeWrapper<RECIPE extends MachineRecipe> implements IRecipeWrapper
{
    protected final RECIPE recipe;
    
    protected MekanismRecipeWrapper(final RECIPE recipe) {
        this.recipe = recipe;
    }
    
    public RECIPE getRecipe() {
        return this.recipe;
    }
}
