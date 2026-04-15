// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface IFabricatorSmeltingManager extends ICraftingProvider<IFabricatorSmeltingRecipe>
{
    void addSmelting(final ItemStack p0, final FluidStack p1, final int p2);
}
