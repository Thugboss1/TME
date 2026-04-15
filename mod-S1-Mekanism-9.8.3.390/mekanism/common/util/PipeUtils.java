// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import mekanism.common.base.target.Target;
import java.util.HashSet;
import mekanism.common.base.target.FluidHandlerTarget;
import net.minecraftforge.fluids.FluidStack;
import java.util.Set;
import java.util.EnumSet;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidTankInfo;

public final class PipeUtils
{
    public static final FluidTankInfo[] EMPTY;
    
    public static boolean isValidAcceptorOnSide(final TileEntity tile, final EnumFacing side) {
        if (tile == null || CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()) || !CapabilityUtils.hasCapability((ICapabilityProvider)tile, (Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d())) {
            return false;
        }
        final IFluidHandler container = CapabilityUtils.getCapability((ICapabilityProvider)tile, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d());
        if (container == null) {
            return false;
        }
        final IFluidTankProperties[] infoArray = container.getTankProperties();
        if (infoArray != null && infoArray.length > 0) {
            for (final IFluidTankProperties info : infoArray) {
                if (info != null) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static IFluidHandler[] getConnectedAcceptors(final BlockPos pos, final World world) {
        final IFluidHandler[] acceptors = { null, null, null, null, null, null };
        EmitUtils.forEachSide(world, pos, EnumSet.allOf(EnumFacing.class), (tile, side) -> acceptors[side.ordinal()] = CapabilityUtils.getCapability((ICapabilityProvider)tile, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d()));
        return acceptors;
    }
    
    public static int emit(final Set<EnumFacing> sides, final FluidStack stack, final TileEntity from) {
        if (stack == null || stack.amount == 0) {
            return 0;
        }
        final FluidHandlerTarget target = new FluidHandlerTarget(stack);
        EmitUtils.forEachSide(from.func_145831_w(), from.func_174877_v(), sides, (acceptor, side) -> {
            final EnumFacing accessSide = side.func_176734_d();
            CapabilityUtils.runIfCap((ICapabilityProvider)acceptor, (net.minecraftforge.common.capabilities.Capability<Object>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, accessSide, handler -> {
                if (canFill(handler, stack)) {
                    ((Target<IFluidHandler, TYPE, EXTRA>)target).addHandler(accessSide, handler);
                }
            });
            return;
        });
        final int curHandlers = ((Target<IFluidHandler, TYPE, EXTRA>)target).getHandlers().size();
        if (curHandlers > 0) {
            final Set<FluidHandlerTarget> targets = new HashSet<FluidHandlerTarget>();
            targets.add(target);
            return EmitUtils.sendToAcceptors(targets, curHandlers, stack.amount, stack);
        }
        return 0;
    }
    
    public static FluidStack copy(final FluidStack fluid, final int amount) {
        final FluidStack ret = fluid.copy();
        ret.amount = amount;
        return ret;
    }
    
    public static boolean canFill(final IFluidHandler handler, final FluidStack stack) {
        for (final IFluidTankProperties props : handler.getTankProperties()) {
            if (props.canFillFluidType(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean canDrain(final IFluidHandler handler, final FluidStack stack) {
        for (final IFluidTankProperties props : handler.getTankProperties()) {
            if (props.canDrainFluidType(stack)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        EMPTY = new FluidTankInfo[0];
    }
}
