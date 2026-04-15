// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.turbine;

import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.energy.CapabilityEnergy;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.LangUtils;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.tile.TileEntityGasTank;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.integration.ic2.IC2Integration;
import ic2.api.energy.tile.IEnergyConductor;
import ic2.api.energy.tile.IEnergyAcceptor;
import ic2.api.energy.tile.IEnergyEmitter;
import mekanism.common.integration.redstoneflux.RFIntegration;
import net.minecraftforge.fml.common.Optional;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.energy.EnergyNet;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import net.minecraft.util.EnumFacing;
import mekanism.common.util.CableUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import mekanism.common.integration.tesla.TeslaIntegration;
import mekanism.common.capabilities.CapabilityWrapperManager;
import mekanism.generators.common.content.turbine.TurbineFluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.base.IEnergyWrapper;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityTurbineValve extends TileEntityTurbineCasing implements IFluidHandlerWrapper, IEnergyWrapper, IComputerIntegration, IComparatorSupport
{
    private static final String[] methods;
    public boolean ic2Registered;
    public TurbineFluidTank fluidTank;
    private CapabilityWrapperManager<IEnergyWrapper, TeslaIntegration> teslaManager;
    private CapabilityWrapperManager<IEnergyWrapper, ForgeEnergyIntegration> forgeEnergyManager;
    private int currentRedstoneLevel;
    
    public TileEntityTurbineValve() {
        super("TurbineValve");
        this.ic2Registered = false;
        this.teslaManager = (CapabilityWrapperManager<IEnergyWrapper, TeslaIntegration>)new CapabilityWrapperManager((Class)IEnergyWrapper.class, (Class)TeslaIntegration.class);
        this.forgeEnergyManager = (CapabilityWrapperManager<IEnergyWrapper, ForgeEnergyIntegration>)new CapabilityWrapperManager((Class)IEnergyWrapper.class, (Class)ForgeEnergyIntegration.class);
        this.fluidTank = new TurbineFluidTank(this);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.ic2Registered && MekanismUtils.useIC2()) {
            this.register();
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.structure != null) {
                CableUtils.emit((IEnergyWrapper)this);
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public boolean sideIsOutput(final EnumFacing side) {
        return this.structure != null && !((SynchronizedTurbineData)this.structure).locations.contains(Coord4D.get((TileEntity)this).offset(side));
    }
    
    public boolean sideIsConsumer(final EnumFacing side) {
        return false;
    }
    
    @Optional.Method(modid = "ic2")
    public void register() {
        if (!this.field_145850_b.field_72995_K) {
            final IEnergyTile registered = EnergyNet.instance.getTile(this.field_145850_b, this.func_174877_v());
            if (registered != this) {
                if (registered != null && this.ic2Registered) {
                    MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent(registered));
                    this.ic2Registered = false;
                }
                else {
                    MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
                    this.ic2Registered = true;
                }
            }
        }
    }
    
    @Optional.Method(modid = "ic2")
    public void deregister() {
        if (!this.field_145850_b.field_72995_K) {
            final IEnergyTile registered = EnergyNet.instance.getTile(this.field_145850_b, this.func_174877_v());
            if (registered != null && this.ic2Registered) {
                MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent(registered));
                this.ic2Registered = false;
            }
        }
    }
    
    public double getMaxOutput() {
        return (this.structure != null) ? ((SynchronizedTurbineData)this.structure).getEnergyCapacity() : 0.0;
    }
    
    public void onAdded() {
        super.onAdded();
        if (MekanismUtils.useIC2()) {
            this.register();
        }
    }
    
    public void onChunkUnload() {
        if (MekanismUtils.useIC2()) {
            this.deregister();
        }
        super.onChunkUnload();
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (MekanismUtils.useIC2()) {
            this.deregister();
        }
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        if (this.sideIsOutput(from)) {
            final double toSend = Math.min(this.getEnergy(), Math.min(this.getMaxOutput(), RFIntegration.fromRF(maxExtract)));
            if (!simulate) {
                this.setEnergy(this.getEnergy() - toSend);
            }
            return RFIntegration.toRF(toSend);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.structure != null;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(final EnumFacing from) {
        return RFIntegration.toRF(this.getEnergy());
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(final EnumFacing from) {
        return RFIntegration.toRF(this.getMaxEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        return 4;
    }
    
    @Optional.Method(modid = "ic2")
    public int getSourceTier() {
        return 4;
    }
    
    @Optional.Method(modid = "ic2")
    public int addEnergy(final int amount) {
        return 0;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean isTeleporterCompatible(final EnumFacing side) {
        return this.canOutputEnergy(side);
    }
    
    public boolean canOutputEnergy(final EnumFacing side) {
        return this.sideIsOutput(side);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        return false;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing direction) {
        return this.sideIsOutput(direction) && receiver instanceof IEnergyConductor;
    }
    
    @Optional.Method(modid = "ic2")
    public int getStored() {
        return IC2Integration.toEUAsInt(this.getEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public void setStored(final int energy) {
        this.setEnergy(IC2Integration.fromEU((double)energy));
    }
    
    @Optional.Method(modid = "ic2")
    public int getCapacity() {
        return IC2Integration.toEUAsInt(this.getMaxEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public int getOutput() {
        return IC2Integration.toEUAsInt(this.getMaxOutput());
    }
    
    @Optional.Method(modid = "ic2")
    public double getDemandedEnergy() {
        return 0.0;
    }
    
    @Optional.Method(modid = "ic2")
    public double getOfferedEnergy() {
        return IC2Integration.toEU(Math.min(this.getEnergy(), this.getMaxOutput()));
    }
    
    public boolean canReceiveEnergy(final EnumFacing side) {
        return false;
    }
    
    @Optional.Method(modid = "ic2")
    public double getOutputEnergyUnitsPerTick() {
        return IC2Integration.toEU(this.getMaxOutput());
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing direction, final double amount, final double voltage) {
        return amount;
    }
    
    @Optional.Method(modid = "ic2")
    public void drawEnergy(final double amount) {
        if (this.structure != null) {
            final double toDraw = Math.min(IC2Integration.fromEU(amount), this.getMaxOutput());
            this.setEnergy(Math.max(this.getEnergy() - toDraw, 0.0));
        }
    }
    
    public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        return 0.0;
    }
    
    public double pullEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        final double toGive = Math.min(this.getEnergy(), amount);
        if (toGive < 1.0E-4 || (side != null && !this.sideIsOutput(side))) {
            return 0.0;
        }
        if (!simulate) {
            this.setEnergy(this.getEnergy() - toGive);
        }
        return toGive;
    }
    
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) ? new FluidTankInfo[] { this.fluidTank.getInfo() } : PipeUtils.EMPTY;
    }
    
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        int filled = this.fluidTank.fill(resource, doFill);
        if (doFill) {
            final SynchronizedTurbineData synchronizedTurbineData = (SynchronizedTurbineData)this.structure;
            synchronizedTurbineData.newSteamInput += filled;
        }
        if (filled < ((SynchronizedTurbineData)this.structure).getFluidCapacity() && ((SynchronizedTurbineData)this.structure).dumpMode != TileEntityGasTank.GasMode.IDLE) {
            filled = Math.min(((SynchronizedTurbineData)this.structure).getFluidCapacity(), resource.amount);
        }
        return filled;
    }
    
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return fluid.getFluid() == FluidRegistry.getFluid("steam") && ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure));
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("gui.industrialTurbine");
    }
    
    public String[] getMethods() {
        return TileEntityTurbineValve.methods;
    }
    
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (method == 0) {
            return new Object[] { this.structure != null };
        }
        if (this.structure == null) {
            return new Object[] { "Unformed" };
        }
        switch (method) {
            case 1: {
                return new Object[] { (((SynchronizedTurbineData)this.structure).fluidStored != null) ? ((SynchronizedTurbineData)this.structure).fluidStored.amount : 0 };
            }
            case 2: {
                return new Object[] { ((SynchronizedTurbineData)this.structure).clientFlow };
            }
            case 3: {
                double rate = ((SynchronizedTurbineData)this.structure).lowerVolume * (((SynchronizedTurbineData)this.structure).clientDispersers * MekanismConfig.current().generators.turbineDisperserGasFlow.val());
                rate = Math.min(rate, ((SynchronizedTurbineData)this.structure).vents * MekanismConfig.current().generators.turbineVentGasFlow.val());
                return new Object[] { rate };
            }
            case 4: {
                return new Object[] { ((SynchronizedTurbineData)this.structure).lastSteamInput };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY || capability == Capabilities.TESLA_HOLDER_CAPABILITY || (capability == Capabilities.TESLA_PRODUCER_CAPABILITY && this.sideIsOutput(this.facing)) || capability == CapabilityEnergy.ENERGY)) || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) {
            if (capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY) {
                return (T)this;
            }
            if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
                return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper((IFluidHandlerWrapper)this, side));
            }
            if (capability == Capabilities.TESLA_HOLDER_CAPABILITY || (capability == Capabilities.TESLA_PRODUCER_CAPABILITY && this.sideIsOutput(this.facing))) {
                return (T)this.teslaManager.getWrapper((Object)this, this.facing);
            }
            if (capability == CapabilityEnergy.ENERGY) {
                return (T)CapabilityEnergy.ENERGY.cast(this.forgeEnergyManager.getWrapper((Object)this, this.facing));
            }
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents((double)this.fluidTank.getFluidAmount(), (double)this.fluidTank.getCapacity());
    }
    
    static {
        methods = new String[] { "isFormed", "getSteam", "getFlowRate", "getMaxFlow", "getSteamInput" };
    }
}
