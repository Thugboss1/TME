// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;

public interface IHygroregulatorRecipe extends IForestryRecipe
{
    FluidStack getResource();
    
    int getTransferTime();
    
    float getHumidChange();
    
    float getTempChange();
}
