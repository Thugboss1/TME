// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface ICarpenterRecipe extends IForestryRecipe
{
    int getPackagingTime();
    
    IDescriptiveRecipe getCraftingGridRecipe();
    
    ItemStack getBox();
    
    @Nullable
    FluidStack getFluidResource();
}
