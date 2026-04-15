// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.routing;

import WayofTime.bloodmagic.routing.IFluidFilter;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;

public interface IFluidFilterProvider extends IRoutingFilterProvider
{
    IFluidFilter getInputFluidFilter(final ItemStack p0, final TileEntity p1, final IFluidHandler p2);
    
    IFluidFilter getOutputFluidFilter(final ItemStack p0, final TileEntity p1, final IFluidHandler p2);
}
