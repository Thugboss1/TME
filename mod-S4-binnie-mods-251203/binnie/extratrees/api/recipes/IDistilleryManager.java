// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import java.util.Collection;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.api.ICraftingManager;

public interface IDistilleryManager extends ICraftingManager<IDistilleryRecipe>
{
    void addRecipe(final FluidStack p0, final FluidStack p1, final int p2);
    
    Collection<IDistilleryRecipe> recipes(final int p0);
}
