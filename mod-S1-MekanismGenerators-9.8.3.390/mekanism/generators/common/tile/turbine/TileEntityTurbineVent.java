// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.turbine;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.base.FluidHandlerWrapper;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import mekanism.common.util.EmitUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityTurbineVent extends TileEntityTurbineCasing implements IFluidHandlerWrapper
{
    public FluidTankInfo fakeInfo;
    
    public TileEntityTurbineVent() {
        super("TurbineVent");
        this.fakeInfo = new FluidTankInfo((FluidStack)null, 1000);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K && this.structure != null && ((SynchronizedTurbineData)this.structure).flowRemaining > 0) {
            final FluidStack fluidStack = new FluidStack(FluidRegistry.WATER, ((SynchronizedTurbineData)this.structure).flowRemaining);
            EmitUtils.forEachSide(this.func_145831_w(), this.func_174877_v(), (Iterable)EnumSet.allOf(EnumFacing.class), (tile, side) -> {
                final IFluidHandler handler = (IFluidHandler)CapabilityUtils.getCapability((ICapabilityProvider)tile, CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d());
                if (handler != null && PipeUtils.canFill(handler, fluidStack)) {
                    final SynchronizedTurbineData synchronizedTurbineData = (SynchronizedTurbineData)this.structure;
                    synchronizedTurbineData.flowRemaining -= handler.fill(fluidStack, true);
                }
            });
        }
    }
    
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) ? new FluidTankInfo[] { this.fakeInfo } : PipeUtils.EMPTY;
    }
    
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    @Nullable
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        final int amount = Math.min(maxDrain, ((SynchronizedTurbineData)this.structure).flowRemaining);
        if (amount <= 0) {
            return null;
        }
        final FluidStack fluidStack = new FluidStack(FluidRegistry.WATER, amount);
        if (doDrain) {
            final SynchronizedTurbineData synchronizedTurbineData = (SynchronizedTurbineData)this.structure;
            synchronizedTurbineData.flowRemaining -= amount;
        }
        return fluidStack;
    }
    
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return this.structure != null && (fluid == null || fluid.getFluid() == FluidRegistry.WATER);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper((IFluidHandlerWrapper)this, side));
        }
        return (T)super.getCapability((Capability)capability, side);
    }
}
