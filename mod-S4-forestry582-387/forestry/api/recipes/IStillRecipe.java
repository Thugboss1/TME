// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;

public interface IStillRecipe extends IForestryRecipe
{
    int getCyclesPerUnit();
    
    FluidStack getInput();
    
    FluidStack getOutput();
}
