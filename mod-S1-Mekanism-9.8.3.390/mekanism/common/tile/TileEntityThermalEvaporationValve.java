// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.util.FluidContainerUtils;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.MekanismUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import net.minecraft.util.EnumFacing;
import mekanism.common.base.IComparatorSupport;
import mekanism.api.IHeatTransfer;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityThermalEvaporationValve extends TileEntityThermalEvaporationBlock implements IFluidHandlerWrapper, IHeatTransfer, IComparatorSupport
{
    public boolean prevMaster;
    private int currentRedstoneLevel;
    
    public TileEntityThermalEvaporationValve() {
        this.prevMaster = false;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            if (this.master == null == this.prevMaster) {
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    final Coord4D obj = Coord4D.get(this).offset(side);
                    if (obj.exists(this.field_145850_b) && !obj.isAirBlock((IBlockAccess)this.field_145850_b) && !(obj.getTileEntity((IBlockAccess)this.field_145850_b) instanceof TileEntityThermalEvaporationBlock)) {
                        MekanismUtils.notifyNeighborofChange(this.field_145850_b, obj, this.field_174879_c);
                    }
                }
            }
            this.prevMaster = (this.master != null);
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        final TileEntityThermalEvaporationController controller = this.getController();
        return (controller == null) ? 0 : controller.inputTank.fill(resource, doFill);
    }
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        final TileEntityThermalEvaporationController controller = this.getController();
        return (controller == null) ? null : controller.outputTank.drain(maxDrain, doDrain);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        final TileEntityThermalEvaporationController controller = this.getController();
        return controller != null && controller.hasRecipe(fluid.getFluid());
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        final TileEntityThermalEvaporationController controller = this.getController();
        return controller != null && controller.outputTank.getFluidAmount() > 0 && FluidContainerUtils.canDrain(controller.outputTank.getFluid(), fluid);
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        final TileEntityThermalEvaporationController controller = this.getController();
        if (controller == null) {
            return PipeUtils.EMPTY;
        }
        return new FluidTankInfo[] { new FluidTankInfo((IFluidTank)controller.inputTank), new FluidTankInfo((IFluidTank)controller.outputTank) };
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    @Override
    public double getTemp() {
        return 0.0;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return 1.0;
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return 0.0;
    }
    
    @Override
    public void transferHeatTo(final double heat) {
        final TileEntityThermalEvaporationController controller = this.getController();
        if (controller != null) {
            final TileEntityThermalEvaporationController tileEntityThermalEvaporationController = controller;
            tileEntityThermalEvaporationController.heatToAbsorb += (float)heat;
        }
    }
    
    @Override
    public double[] simulateHeat() {
        return new double[] { 0.0, 0.0 };
    }
    
    @Override
    public double applyTemperatureChange() {
        return 0.0;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return this.getController() != null;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        return null;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.HEAT_TRANSFER_CAPABILITY || (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.getController() != null) || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)Capabilities.HEAT_TRANSFER_CAPABILITY.cast((Object)this);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.getController() != null) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public int getRedstoneLevel() {
        final TileEntityThermalEvaporationController controller = this.getController();
        if (controller != null) {
            return MekanismUtils.redstoneLevelFromContents(controller.inputTank.getFluidAmount(), controller.inputTank.getCapacity());
        }
        return 0;
    }
}
