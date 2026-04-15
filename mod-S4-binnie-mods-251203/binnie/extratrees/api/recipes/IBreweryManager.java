// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api.recipes;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.api.ICraftingManager;

public interface IBreweryManager extends ICraftingManager<IBreweryRecipe>
{
    void addRecipe(final FluidStack p0, final FluidStack p1);
    
    void addRecipe(final FluidStack p0, final FluidStack p1, final ItemStack p2);
    
    void addGrainRecipe(final String p0, final FluidStack p1);
    
    void addGrainRecipe(final String p0, final FluidStack p1, final String p2);
    
    void addGrainRecipe(final String p0, final FluidStack p1, @Nullable final String p2, final ItemStack p3);
}
