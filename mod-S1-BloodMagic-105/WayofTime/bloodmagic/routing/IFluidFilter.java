// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface IFluidFilter extends IRoutingFilter
{
    void initializeFilter(final List<ItemStack> p0, final TileEntity p1, final IFluidHandler p2, final boolean p3);
    
    FluidStack transferStackThroughOutputFilter(final FluidStack p0);
    
    int transferThroughInputFilter(final IFluidFilter p0, final int p1);
    
    boolean doesStackMatchFilter(final FluidStack p0);
    
    boolean doStacksMatch(final FluidStack p0, final FluidStack p1);
}
