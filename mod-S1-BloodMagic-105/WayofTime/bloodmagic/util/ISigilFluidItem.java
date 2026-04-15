// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface ISigilFluidItem
{
    FluidStack getFluid(final ItemStack p0);
    
    int getCapacity(final ItemStack p0);
    
    int fill(final ItemStack p0, final FluidStack p1, final boolean p2);
    
    FluidStack drain(final ItemStack p0, final int p1, final boolean p2);
}
