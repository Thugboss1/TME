// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.lang.reflect.Field;
import buildcraft.api.transport.pipe.PipeFlow;
import buildcraft.transport.pipe.Pipe;
import buildcraft.lib.fluid.TankManager;
import buildcraft.lib.tile.TileBC_Neptune;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import buildcraft.factory.tile.TileTank;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import buildcraft.transport.pipe.flow.PipeFlowFluids;
import buildcraft.transport.tile.TilePipeHolder;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import net.minecraft.tileentity.TileEntity;

public class CrossBuildCraft extends CrossModBase
{
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        try {
            if (te instanceof TilePipeHolder) {
                final Pipe pipe = ((TilePipeHolder)te).getPipe();
                if (pipe == null) {
                    return null;
                }
                final PipeFlow flow = pipe.getFlow();
                if (flow instanceof PipeFlowFluids) {
                    final Field field = PipeFlowFluids.class.getDeclaredField("currentFluid");
                    field.setAccessible(true);
                    final FluidStack stack = (FluidStack)field.get(flow);
                    if (stack == null) {
                        final List<FluidInfo> result = new ArrayList<FluidInfo>();
                        result.add(new FluidInfo(stack, ((PipeFlowFluids)flow).capacity));
                        return result;
                    }
                    int amount = 0;
                    for (final EnumFacing side : EnumFacing.field_82609_l) {
                        final FluidStack currStack = ((PipeFlowFluids)flow).extractFluidsForce(0, 100000, side, true);
                        amount += currStack.amount;
                    }
                    final List<FluidInfo> result2 = new ArrayList<FluidInfo>();
                    result2.add(new FluidInfo(stack.getFluid(), stack.getLocalizedName(), amount, ((PipeFlowFluids)flow).capacity));
                    return result2;
                }
            }
            if (te instanceof TileTank) {
                final IFluidHandler fluid = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                if (fluid != null) {
                    final IFluidTankProperties[] tanks = fluid.getTankProperties();
                    final List<FluidInfo> result3 = new ArrayList<FluidInfo>();
                    for (final IFluidTankProperties tank : tanks) {
                        result3.add(new FluidInfo(tank.getContents(), tank.getCapacity()));
                    }
                    return result3;
                }
            }
            if (te instanceof TileBC_Neptune) {
                final Field field2 = TileBC_Neptune.class.getDeclaredField("tankManager");
                field2.setAccessible(true);
                final TankManager tankManager = (TankManager)field2.get(te);
                final IFluidTankProperties[] tanks2 = tankManager.getTankProperties();
                if (tanks2.length > 0) {
                    final List<FluidInfo> result4 = new ArrayList<FluidInfo>();
                    for (final IFluidTankProperties tank2 : tanks2) {
                        result4.add(new FluidInfo(tank2.getContents(), tank2.getCapacity()));
                    }
                    return result4;
                }
            }
        }
        catch (final Throwable t) {}
        return null;
    }
}
