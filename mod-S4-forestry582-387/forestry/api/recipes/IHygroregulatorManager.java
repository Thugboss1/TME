// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;

public interface IHygroregulatorManager extends ICraftingProvider<IHygroregulatorRecipe>
{
    void addRecipe(final FluidStack p0, final int p1, final float p2, final float p3);
}
