// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface ISqueezerRecipe extends IForestryRecipe
{
    NonNullList<ItemStack> getResources();
    
    int getProcessingTime();
    
    ItemStack getRemnants();
    
    float getRemnantsChance();
    
    FluidStack getFluidOutput();
}
