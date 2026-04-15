// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface ICarpenterManager extends ICraftingProvider<ICarpenterRecipe>
{
    void addRecipe(final ItemStack p0, final ItemStack p1, final Object... p2);
    
    void addRecipe(final int p0, final ItemStack p1, final ItemStack p2, final Object... p3);
    
    void addRecipe(final int p0, @Nullable final FluidStack p1, final ItemStack p2, final ItemStack p3, final Object... p4);
}
