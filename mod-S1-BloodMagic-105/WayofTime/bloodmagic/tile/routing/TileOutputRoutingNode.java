// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.routing;

import WayofTime.bloodmagic.item.routing.IFluidFilterProvider;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import WayofTime.bloodmagic.routing.IFluidFilter;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.item.routing.IItemFilterProvider;
import net.minecraft.item.ItemStack;
import java.util.List;
import WayofTime.bloodmagic.routing.DefaultItemFilter;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.routing.IItemFilter;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.routing.IOutputFluidRoutingNode;
import WayofTime.bloodmagic.routing.IOutputItemRoutingNode;

public class TileOutputRoutingNode extends TileFilteredRoutingNode implements IOutputItemRoutingNode, IOutputFluidRoutingNode
{
    public TileOutputRoutingNode() {
        super(6, "outputNode");
    }
    
    @Override
    public boolean isOutput(final EnumFacing side) {
        return true;
    }
    
    @Override
    public IItemFilter getOutputFilterForSide(final EnumFacing side) {
        final TileEntity tile = this.func_145831_w().func_175625_s(this.field_174879_c.func_177972_a(side));
        if (tile != null) {
            final IItemHandler handler = Utils.getInventory(tile, side.func_176734_d());
            if (handler != null) {
                final ItemStack filterStack = this.getFilterStack(side);
                if (filterStack.func_190926_b()) {
                    final IItemFilter filter = new DefaultItemFilter();
                    filter.initializeFilter(null, tile, handler, true);
                    return filter;
                }
                if (!(filterStack.func_77973_b() instanceof IItemFilterProvider)) {
                    return null;
                }
                final IItemFilterProvider filter2 = (IItemFilterProvider)filterStack.func_77973_b();
                return filter2.getOutputItemFilter(filterStack, tile, handler);
            }
        }
        return null;
    }
    
    @Override
    public boolean isFluidOutput(final EnumFacing side) {
        return true;
    }
    
    @Override
    public IFluidFilter getOutputFluidFilterForSide(final EnumFacing side) {
        final TileEntity tile = this.func_145831_w().func_175625_s(this.field_174879_c.func_177972_a(side));
        if (tile == null || !tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side)) {
            return null;
        }
        final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side);
        final ItemStack filterStack = this.getFilterStack(side);
        if (filterStack == null || !(filterStack.func_77973_b() instanceof IFluidFilterProvider)) {
            return null;
        }
        return ((IFluidFilterProvider)filterStack.func_77973_b()).getOutputFluidFilter(filterStack, tile, handler);
    }
    
    public boolean isTankConnectedToSide(final EnumFacing side) {
        return true;
    }
}
