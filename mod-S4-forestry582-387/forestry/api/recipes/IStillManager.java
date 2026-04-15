// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;

public interface IStillManager extends ICraftingProvider<IStillRecipe>
{
    void addRecipe(final int p0, final FluidStack p1, final FluidStack p2);
}
