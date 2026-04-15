// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface IFabricatorSmeltingRecipe extends IForestryRecipe
{
    ItemStack getResource();
    
    int getMeltingPoint();
    
    FluidStack getProduct();
}
