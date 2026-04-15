// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IFermenterRecipe extends IForestryRecipe, Comparable<IFermenterRecipe>
{
    ItemStack getResource();
    
    @Nullable
    String getResourceOreName();
    
    FluidStack getFluidResource();
    
    int getFermentationValue();
    
    float getModifier();
    
    Fluid getOutput();
}
