// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import scala.runtime.BoxedUnit;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import scala.Some;
import scala.None$;
import net.minecraftforge.fluids.capability.IFluidHandler;
import scala.Option;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.capabilities.CapAdapters$;
import net.minecraftforge.common.capabilities.Capability;
import net.bdew.lib.capabilities.Capabilities$;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class FluidHelper$
{
    public static final FluidHelper$ MODULE$;
    
    static {
        new FluidHelper$();
    }
    
    public boolean hasFluidHandler(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        return tile != null && (tile.hasCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER(), side) || CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_FLUID_HANDLER()).canWrap(tile, side));
    }
    
    public boolean hasFluidHandler(final ItemStack stack) {
        return !stack.func_190926_b() && (stack.hasCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM(), (EnumFacing)null) || CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_FLUID_HANDLER()).canWrap(stack));
    }
    
    public Option<IFluidHandler> getFluidHandler(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return (Option<IFluidHandler>)None$.MODULE$;
        }
        if (tile.hasCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER(), side)) {
            final IFluidHandler cap = (IFluidHandler)tile.getCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER(), side);
            if (cap != null) {
                return (Option<IFluidHandler>)new Some((Object)cap);
            }
        }
        return CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_FLUID_HANDLER()).wrap(tile, side);
    }
    
    public Option<IFluidHandlerItem> getFluidHandler(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return (Option<IFluidHandlerItem>)None$.MODULE$;
        }
        if (stack.hasCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM(), (EnumFacing)null)) {
            final IFluidHandlerItem cap = (IFluidHandlerItem)stack.getCapability((Capability)Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM(), (EnumFacing)null);
            if (cap != null) {
                return (Option<IFluidHandlerItem>)new Some((Object)cap);
            }
        }
        return CapAdapters$.MODULE$.get(Capabilities$.MODULE$.CAP_FLUID_HANDLER_ITEM()).wrap(stack);
    }
    
    public FluidStack pushFluid(final IFluidHandler from, final IFluidHandler to, final boolean doPush, final int max) {
        final FluidStack drained = from.drain(max, false);
        FluidStack fluidStack;
        if (drained == null) {
            fluidStack = null;
        }
        else {
            final int filled = to.fill(drained.copy(), doPush);
            if (filled > 0) {
                if (doPush) {
                    from.drain(filled, true);
                }
                else {
                    final BoxedUnit unit = BoxedUnit.UNIT;
                }
                final FluidStack tmp = drained.copy();
                tmp.amount = filled;
                fluidStack = tmp;
            }
            else {
                fluidStack = null;
            }
        }
        return fluidStack;
    }
    
    public boolean pushFluid$default$3() {
        return true;
    }
    
    public int pushFluid$default$4() {
        return Integer.MAX_VALUE;
    }
    
    private FluidHelper$() {
        MODULE$ = this;
    }
}
