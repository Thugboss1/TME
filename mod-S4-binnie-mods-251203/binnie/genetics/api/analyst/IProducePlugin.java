// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.analyst;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public interface IProducePlugin
{
    void getFluids(final ItemStack p0, final NonNullList<FluidStack> p1);
    
    void getFluids(final FluidStack p0, final NonNullList<FluidStack> p1);
    
    void getItems(final ItemStack p0, final NonNullList<ItemStack> p1);
}
