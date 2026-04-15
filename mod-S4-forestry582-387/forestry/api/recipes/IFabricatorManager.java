// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface IFabricatorManager extends ICraftingProvider<IFabricatorRecipe>
{
    void addRecipe(final ItemStack p0, final FluidStack p1, final ItemStack p2, final Object[] p3);
}
