// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import ic2.api.energy.tile.IEnergyConductor;
import ic2.api.energy.tile.IEnergyAcceptor;
import ic2.api.energy.tile.IEnergyEmitter;
import mekanism.common.integration.ic2.IC2Integration;
import mekanism.common.config.MekanismConfig;
import mekanism.common.integration.redstoneflux.RFIntegration;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import mekanism.common.util.MekanismUtils;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.Optional;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import mekanism.common.integration.tesla.TeslaIntegration;
import mekanism.common.capabilities.CapabilityWrapperManager;
import mekanism.common.base.IEnergyWrapper;

public abstract class TileEntityElectricBlock extends TileEntityContainerBlock implements IEnergyWrapper
{
    public double electricityStored;
    public double BASE_MAX_ENERGY;
    public double maxEnergy;
    private boolean ic2Registered;
    private CapabilityWrapperManager<IEnergyWrapper, TeslaIntegration> teslaManager;
    private CapabilityWrapperManager<IEnergyWrapper, ForgeEnergyIntegration> forgeEnergyManager;
    
    public TileEntityElectricBlock(final String name, final double baseMaxEnergy) {
        super(name);
        this.ic2Registered = false;
        this.teslaManager = new CapabilityWrapperManager<IEnergyWrapper, TeslaIntegration>(IEnergyWrapper.class, TeslaIntegration.class);
        this.forgeEnergyManager = new CapabilityWrapperManager<IEnergyWrapper, ForgeEnergyIntegration>(IEnergyWrapper.class, ForgeEnergyIntegration.class);
        this.BASE_MAX_ENERGY = baseMaxEnergy;
        this.maxEnergy = this.BASE_MAX_ENERGY;
    }
    
    @Optional.Method(modid = "ic2")
    public void register() {
        if (!this.field_145850_b.field_72995_K && !this.ic2Registered) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
            this.ic2Registered = true;
        }
    }
    
    @Optional.Method(modid = "ic2")
    public void deregister() {
        if (!this.field_145850_b.field_72995_K && this.ic2Registered) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
            this.ic2Registered = false;
        }
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        if (MekanismUtils.useIC2()) {
            this.register();
        }
    }
    
    @Override
    public void onUpdate() {
    }
    
    @Override
    public boolean sideIsOutput(final EnumFacing side) {
        return false;
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return true;
    }
    
    @Override
    public double getMaxOutput() {
        return 0.0;
    }
    
    public double getEnergy() {
        return this.electricityStored;
    }
    
    public void setEnergy(final double energy) {
        this.electricityStored = Math.max(Math.min(energy, this.getMaxEnergy()), 0.0);
        MekanismUtils.saveChunk(this);
    }
    
    public double getMaxEnergy() {
        return this.maxEnergy;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.setEnergy(dataStream.readDouble());
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.getEnergy());
        return data;
    }
    
    public void onChunkUnload() {
        if (MekanismUtils.useIC2()) {
            this.deregister();
        }
        super.onChunkUnload();
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        if (MekanismUtils.useIC2()) {
            this.deregister();
        }
    }
    
    @Override
    public void func_145829_t() {
        final boolean wasInvalid = this.field_145846_f;
        super.func_145829_t();
        if (wasInvalid && MekanismUtils.useIC2()) {
            this.register();
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.electricityStored = nbtTags.func_74769_h("electricityStored");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74780_a("electricityStored", this.getEnergy());
        return nbtTags;
    }
    
    public int getScaledEnergyLevel(final int i) {
        return (int)(this.getEnergy() * i / this.getMaxEnergy());
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return RFIntegration.toRF(this.acceptEnergy(from, RFIntegration.fromRF(maxReceive), simulate));
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return RFIntegration.toRF(this.pullEnergy(from, RFIntegration.fromRF(maxExtract), simulate));
    }
    
    @Optional.Method(modid = "redstoneflux")
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.sideIsConsumer(from) || this.sideIsOutput(from);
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
        return MekanismConfig.current().general.blacklistIC2.val() ? 0 : 4;
    }
    
    @Optional.Method(modid = "ic2")
    public int getSourceTier() {
        return MekanismConfig.current().general.blacklistIC2.val() ? 0 : 4;
    }
    
    @Optional.Method(modid = "ic2")
    public int addEnergy(final int amount) {
        if (!MekanismConfig.current().general.blacklistIC2.val()) {
            this.setEnergy(this.getEnergy() + IC2Integration.fromEU(amount));
            return IC2Integration.toEUAsInt(this.getEnergy());
        }
        return 0;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean isTeleporterCompatible(final EnumFacing side) {
        return !MekanismConfig.current().general.blacklistIC2.val() && this.sideIsOutput(side);
    }
    
    public boolean canOutputEnergy(final EnumFacing side) {
        return this.sideIsOutput(side);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        return !MekanismConfig.current().general.blacklistIC2.val() && this.sideIsConsumer(direction);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing direction) {
        return !MekanismConfig.current().general.blacklistIC2.val() && this.sideIsOutput(direction) && receiver instanceof IEnergyConductor;
    }
    
    @Optional.Method(modid = "ic2")
    public int getStored() {
        return IC2Integration.toEUAsInt(this.getEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public void setStored(final int energy) {
        if (!MekanismConfig.current().general.blacklistIC2.val()) {
            this.setEnergy(IC2Integration.fromEU(energy));
        }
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
        return MekanismConfig.current().general.blacklistIC2.val() ? 0.0 : IC2Integration.toEU(this.getMaxEnergy() - this.getEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public double getOfferedEnergy() {
        return MekanismConfig.current().general.blacklistIC2.val() ? 0.0 : IC2Integration.toEU(Math.min(this.getEnergy(), this.getMaxOutput()));
    }
    
    public boolean canReceiveEnergy(final EnumFacing side) {
        return this.sideIsConsumer(side);
    }
    
    @Optional.Method(modid = "ic2")
    public double getOutputEnergyUnitsPerTick() {
        return MekanismConfig.current().general.blacklistIC2.val() ? 0.0 : IC2Integration.toEU(this.getMaxOutput());
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing pushDirection, final double amount, final double voltage) {
        final TileEntity tile = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(pushDirection.func_176734_d()));
        if (MekanismConfig.current().general.blacklistIC2.val() || CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, pushDirection)) {
            return amount;
        }
        return amount - IC2Integration.toEU(this.acceptEnergy(pushDirection.func_176734_d(), IC2Integration.fromEU(amount), false));
    }
    
    @Optional.Method(modid = "ic2")
    public void drawEnergy(final double amount) {
        this.setEnergy(Math.max(this.getEnergy() - IC2Integration.fromEU(amount), 0.0));
    }
    
    public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        final double toUse = Math.min(this.getMaxEnergy() - this.getEnergy(), amount);
        if (toUse < 1.0E-4 || (side != null && !this.sideIsConsumer(side))) {
            return 0.0;
        }
        if (!simulate) {
            this.setEnergy(this.getEnergy() + toUse);
        }
        return toUse;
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
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (this.isStrictEnergy(capability) || capability == CapabilityEnergy.ENERGY || this.isTesla(capability, side) || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (this.isStrictEnergy(capability)) {
            return (T)this;
        }
        if (this.isTesla(capability, side)) {
            return (T)this.getTeslaEnergyWrapper(side);
        }
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.getForgeEnergyWrapper(side));
        }
        return super.getCapability(capability, side);
    }
    
    protected boolean isStrictEnergy(@Nonnull final Capability capability) {
        return capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_ACCEPTOR_CAPABILITY || capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY;
    }
    
    protected boolean isTesla(@Nonnull final Capability capability, final EnumFacing side) {
        return capability == Capabilities.TESLA_HOLDER_CAPABILITY || (capability == Capabilities.TESLA_CONSUMER_CAPABILITY && this.sideIsConsumer(side)) || (capability == Capabilities.TESLA_PRODUCER_CAPABILITY && this.sideIsOutput(side));
    }
    
    protected ForgeEnergyIntegration getForgeEnergyWrapper(final EnumFacing side) {
        return this.forgeEnergyManager.getWrapper(this, side);
    }
    
    protected TeslaIntegration getTeslaEnergyWrapper(final EnumFacing side) {
        return this.teslaManager.getWrapper(this, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (this.isStrictEnergy(capability) || capability == CapabilityEnergy.ENERGY || this.isTesla(capability, side)) {
            return side != null && !this.sideIsConsumer(side) && !this.sideIsOutput(side);
        }
        return super.isCapabilityDisabled(capability, side);
    }
}
