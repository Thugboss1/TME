// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.tconstruct.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;

public class MeltingRecipeTweaker extends MeltingRecipe
{
    public MeltingRecipeTweaker(final RecipeMatch input, final Fluid output) {
        super(input, output);
    }
    
    public MeltingRecipeTweaker(final RecipeMatch input, final FluidStack output) {
        super(input, output);
    }
    
    public MeltingRecipeTweaker(final RecipeMatch input, final Fluid output, final int temperature) {
        super(input, output, temperature);
    }
    
    public MeltingRecipeTweaker(final RecipeMatch input, final FluidStack output, final int temperature) {
        super(input, output, temperature);
    }
}
