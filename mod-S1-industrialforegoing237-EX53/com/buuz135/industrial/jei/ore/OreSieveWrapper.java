// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.jei.ore;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntrySieve;
import mezz.jei.api.recipe.IRecipeWrapper;

public class OreSieveWrapper implements IRecipeWrapper
{
    private final OreFluidEntrySieve recipe;
    
    public OreSieveWrapper(final OreFluidEntrySieve recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)FluidStack.class, (Object)this.recipe.getInput());
        ingredients.setInput((Class)ItemStack.class, (Object)this.recipe.getSieveItem());
        ingredients.setOutput((Class)ItemStack.class, (Object)this.recipe.getOutput());
    }
}
