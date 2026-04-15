// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface ISqueezerManager extends ICraftingProvider<ISqueezerRecipe>
{
    void addRecipe(final int p0, final NonNullList<ItemStack> p1, final FluidStack p2, final ItemStack p3, final int p4);
    
    void addRecipe(final int p0, final ItemStack p1, final FluidStack p2, final ItemStack p3, final int p4);
    
    void addRecipe(final int p0, final NonNullList<ItemStack> p1, final FluidStack p2);
    
    void addRecipe(final int p0, final ItemStack p1, final FluidStack p2);
    
    void addContainerRecipe(final int p0, final ItemStack p1, final ItemStack p2, final float p3);
}
