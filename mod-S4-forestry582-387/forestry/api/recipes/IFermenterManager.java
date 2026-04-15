// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface IFermenterManager extends ICraftingProvider<IFermenterRecipe>
{
    void addRecipe(final ItemStack p0, final int p1, final float p2, final FluidStack p3, final FluidStack p4);
    
    void addRecipe(final ItemStack p0, final int p1, final float p2, final FluidStack p3);
    
    void addRecipe(final String p0, final int p1, final float p2, final FluidStack p3, final FluidStack p4);
    
    void addRecipe(final String p0, final int p1, final float p2, final FluidStack p3);
}
