// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.base.FluidHandlerWrapper;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.FluidRegistry;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.EmitUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import mekanism.common.content.boiler.BoilerSteamTank;
import mekanism.common.content.boiler.BoilerWaterTank;
import mekanism.common.content.boiler.BoilerTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityBoilerValve extends TileEntityBoilerCasing implements IFluidHandlerWrapper, IComputerIntegration, IComparatorSupport
{
    private static final String[] methods;
    public BoilerTank waterTank;
    public BoilerTank steamTank;
    private int currentRedstoneLevel;
    
    public TileEntityBoilerValve() {
        super("BoilerValve");
        this.waterTank = new BoilerWaterTank(this);
        this.steamTank = new BoilerSteamTank(this);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K && this.structure != null && ((SynchronizedBoilerData)this.structure).upperRenderLocation != null && this.func_174877_v().func_177956_o() >= ((SynchronizedBoilerData)this.structure).upperRenderLocation.y - 1) {
            if (((SynchronizedBoilerData)this.structure).steamStored != null && ((SynchronizedBoilerData)this.structure).steamStored.amount > 0) {
                EmitUtils.forEachSide(this.func_145831_w(), this.func_174877_v(), EnumSet.allOf(EnumFacing.class), (tile, side) -> {
                    if (!(tile instanceof TileEntityBoilerValve)) {
                        final IFluidHandler handler = CapabilityUtils.getCapability((ICapabilityProvider)tile, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d());
                        if (handler != null && PipeUtils.canFill(handler, ((SynchronizedBoilerData)this.structure).steamStored)) {
                            final FluidStack steamStored = ((SynchronizedBoilerData)this.structure).steamStored;
                            steamStored.amount -= handler.fill(((SynchronizedBoilerData)this.structure).steamStored, true);
                            if (((SynchronizedBoilerData)this.structure).steamStored.amount <= 0) {
                                ((SynchronizedBoilerData)this.structure).steamStored = null;
                            }
                        }
                    }
                    return;
                });
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if ((this.field_145850_b.field_72995_K || this.structure == null) && (!this.field_145850_b.field_72995_K || !this.clientHasStructure)) {
            return PipeUtils.EMPTY;
        }
        if (((SynchronizedBoilerData)this.structure).upperRenderLocation != null && this.func_174877_v().func_177956_o() >= ((SynchronizedBoilerData)this.structure).upperRenderLocation.y - 1) {
            return new FluidTankInfo[] { this.steamTank.getInfo() };
        }
        return new FluidTankInfo[] { this.waterTank.getInfo() };
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return new FluidTankInfo[] { this.steamTank.getInfo(), this.waterTank.getInfo() };
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.waterTank.fill(resource, doFill);
    }
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.steamTank.drain(maxDrain, doDrain);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && ((SynchronizedBoilerData)this.structure).upperRenderLocation != null && this.func_174877_v().func_177956_o() < ((SynchronizedBoilerData)this.structure).upperRenderLocation.y - 1 && fluid.getFluid() == FluidRegistry.WATER;
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && ((SynchronizedBoilerData)this.structure).upperRenderLocation != null && this.func_174877_v().func_177956_o() >= ((SynchronizedBoilerData)this.structure).upperRenderLocation.y - 1 && FluidContainerUtils.canDrain(((SynchronizedBoilerData)this.structure).steamStored, fluid);
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityBoilerValve.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (method == 0) {
            return new Object[] { this.structure != null };
        }
        if (this.structure == null) {
            return new Object[] { "Unformed" };
        }
        switch (method) {
            case 1: {
                return new Object[] { (((SynchronizedBoilerData)this.structure).steamStored != null) ? ((SynchronizedBoilerData)this.structure).steamStored.amount : 0 };
            }
            case 2: {
                return new Object[] { (((SynchronizedBoilerData)this.structure).waterStored != null) ? ((SynchronizedBoilerData)this.structure).waterStored.amount : 0 };
            }
            case 3: {
                return new Object[] { ((SynchronizedBoilerData)this.structure).lastBoilRate };
            }
            case 4: {
                return new Object[] { ((SynchronizedBoilerData)this.structure).lastMaxBoil };
            }
            case 5: {
                return new Object[] { ((SynchronizedBoilerData)this.structure).temperature };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.waterTank.getFluidAmount(), this.waterTank.getCapacity());
    }
    
    static {
        methods = new String[] { "isFormed", "getSteam", "getWater", "getBoilRate", "getMaxBoilRate", "getTemp" };
    }
}
