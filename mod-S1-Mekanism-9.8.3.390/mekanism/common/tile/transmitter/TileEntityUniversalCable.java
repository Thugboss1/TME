// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import mekanism.api.transmitters.DynamicNetwork;
import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import java.util.Collection;
import mekanism.api.transmitters.TransmissionType;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.block.states.BlockStateTransmitter;
import ic2.api.energy.tile.IEnergyTile;
import java.util.Iterator;
import java.util.List;
import mekanism.common.integration.ic2.IC2Integration;
import ic2.api.energy.tile.IEnergySource;
import ic2.api.energy.EnergyNet;
import mekanism.common.integration.redstoneflux.RFIntegration;
import cofh.redstoneflux.api.IEnergyProvider;
import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import mekanism.common.integration.tesla.TeslaIntegration;
import net.darkhax.tesla.api.ITeslaProducer;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.CableUtils;
import mekanism.common.tier.BaseTier;
import mekanism.common.integration.forgeenergy.ForgeEnergyCableIntegration;
import mekanism.common.integration.tesla.TeslaCableIntegration;
import mekanism.common.capabilities.CapabilityWrapperManager;
import mekanism.common.tier.CableTier;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyReceiver;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.api.energy.IStrictEnergyAcceptor;
import mekanism.api.energy.EnergyStack;
import mekanism.common.transmitters.grid.EnergyNetwork;
import mekanism.common.base.EnergyAcceptorWrapper;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyReceiver", modid = "redstoneflux") })
public class TileEntityUniversalCable extends TileEntityTransmitter<EnergyAcceptorWrapper, EnergyNetwork, EnergyStack> implements IStrictEnergyAcceptor, IStrictEnergyStorage, IEnergyReceiver
{
    public CableTier tier;
    public double currentPower;
    public double lastWrite;
    public EnergyStack buffer;
    private CapabilityWrapperManager teslaManager;
    private CapabilityWrapperManager forgeEnergyManager;
    
    public TileEntityUniversalCable() {
        this.tier = CableTier.BASIC;
        this.currentPower = 0.0;
        this.lastWrite = 0.0;
        this.buffer = new EnergyStack(0.0);
        this.teslaManager = new CapabilityWrapperManager((Class<IMPL>)this.getClass(), (Class<WRAPPER>)TeslaCableIntegration.class);
        this.forgeEnergyManager = new CapabilityWrapperManager((Class<IMPL>)this.getClass(), (Class<WRAPPER>)ForgeEnergyCableIntegration.class);
    }
    
    public BaseTier getBaseTier() {
        return this.tier.getBaseTier();
    }
    
    public void setBaseTier(final BaseTier baseTier) {
        this.tier = CableTier.get(baseTier);
    }
    
    @Override
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            final double targetPower = this.getTransmitter().hasTransmitterNetwork() ? this.getTransmitter().getTransmitterNetwork().clientEnergyScale : 0.0;
            if (Math.abs(this.currentPower - targetPower) > 0.01) {
                this.currentPower = (9.0 * this.currentPower + targetPower) / 10.0;
            }
        }
        else {
            this.updateShare();
            final List<EnumFacing> sides = this.getConnections(ConnectionType.PULL);
            if (!sides.isEmpty()) {
                final TileEntity[] connectedOutputters = CableUtils.getConnectedOutputters(this, this.func_174877_v(), this.func_145831_w());
                final double maxDraw = this.tier.getCableCapacity();
                for (final EnumFacing side : sides) {
                    final TileEntity outputter = connectedOutputters[side.ordinal()];
                    if (outputter != null) {
                        final IStrictEnergyStorage strictStorage;
                        if ((strictStorage = CapabilityUtils.getCapability((ICapabilityProvider)outputter, Capabilities.ENERGY_STORAGE_CAPABILITY, side.func_176734_d())) != null) {
                            final double received = this.draw(Math.min(strictStorage.getEnergy(), maxDraw));
                            strictStorage.setEnergy(strictStorage.getEnergy() - received);
                        }
                        else {
                            final ITeslaProducer teslaProducer;
                            if (MekanismUtils.useTesla() && (teslaProducer = CapabilityUtils.getCapability((ICapabilityProvider)outputter, Capabilities.TESLA_PRODUCER_CAPABILITY, side.func_176734_d())) != null) {
                                final double received = this.draw(TeslaIntegration.fromTesla(teslaProducer.takePower(TeslaIntegration.toTesla(maxDraw), true)));
                                teslaProducer.takePower(TeslaIntegration.toTesla(received), false);
                            }
                            else {
                                final IEnergyStorage forgeStorage;
                                if (MekanismUtils.useForge() && (forgeStorage = CapabilityUtils.getCapability((ICapabilityProvider)outputter, (net.minecraftforge.common.capabilities.Capability<IEnergyStorage>)CapabilityEnergy.ENERGY, side.func_176734_d())) != null) {
                                    final double received = this.draw(ForgeEnergyIntegration.fromForge(forgeStorage.extractEnergy(ForgeEnergyIntegration.toForge(maxDraw), true)));
                                    forgeStorage.extractEnergy(ForgeEnergyIntegration.toForge(received), false);
                                }
                                else if (MekanismUtils.useRF() && outputter instanceof IEnergyProvider) {
                                    final IEnergyProvider rfProvider = (IEnergyProvider)outputter;
                                    final double received2 = this.draw(RFIntegration.fromRF(rfProvider.extractEnergy(side.func_176734_d(), RFIntegration.toRF(maxDraw), true)));
                                    rfProvider.extractEnergy(side.func_176734_d(), RFIntegration.toRF(received2), false);
                                }
                                else {
                                    if (!MekanismUtils.useIC2()) {
                                        continue;
                                    }
                                    final IEnergyTile tile = EnergyNet.instance.getSubTile(outputter.func_145831_w(), outputter.func_174877_v());
                                    if (!(tile instanceof IEnergySource)) {
                                        continue;
                                    }
                                    final double received2 = this.draw(Math.min(IC2Integration.fromEU(((IEnergySource)tile).getOfferedEnergy()), maxDraw));
                                    ((IEnergySource)tile).drawEnergy(IC2Integration.toEU(received2));
                                }
                            }
                        }
                    }
                }
            }
        }
        super.func_73660_a();
    }
    
    private double draw(double toDraw) {
        if (toDraw > 0.0) {
            toDraw -= this.takeEnergy(toDraw, true);
        }
        return toDraw;
    }
    
    @Override
    public void updateShare() {
        if (this.getTransmitter().hasTransmitterNetwork() && this.getTransmitter().getTransmitterNetworkSize() > 0) {
            final double last = this.getSaveShare();
            if (last != this.lastWrite) {
                this.lastWrite = last;
                this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
            }
        }
    }
    
    private double getSaveShare() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return EnergyNetwork.round(this.getTransmitter().getTransmitterNetwork().buffer.amount * (1.0f / this.getTransmitter().getTransmitterNetwork().transmittersSize()));
        }
        return this.buffer.amount;
    }
    
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.UNIVERSAL_CABLE;
    }
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.buffer.amount = nbtTags.func_74769_h("cacheEnergy");
        if (this.buffer.amount < 0.0) {
            this.buffer.amount = 0.0;
        }
        if (nbtTags.func_74764_b("tier")) {
            this.tier = CableTier.values()[nbtTags.func_74762_e("tier")];
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74780_a("cacheEnergy", this.lastWrite);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        return nbtTags;
    }
    
    public TransmissionType getTransmissionType() {
        return TransmissionType.ENERGY;
    }
    
    @Override
    public EnergyNetwork createNetworkByMerging(final Collection<EnergyNetwork> networks) {
        return new EnergyNetwork(networks);
    }
    
    public boolean isValidAcceptor(final TileEntity acceptor, final EnumFacing side) {
        return CableUtils.isValidAcceptorOnSide(MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v()), acceptor, side);
    }
    
    @Override
    public EnergyNetwork createNewNetwork() {
        return new EnergyNetwork();
    }
    
    @Override
    public EnergyStack getBuffer() {
        return this.buffer;
    }
    
    @Override
    public void takeShare() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            final EnergyStack buffer = this.getTransmitter().getTransmitterNetwork().buffer;
            buffer.amount -= this.lastWrite;
            this.buffer.amount = this.lastWrite;
        }
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return maxReceive - RFIntegration.toRF(this.takeEnergy(RFIntegration.fromRF(maxReceive), !simulate));
    }
    
    @Optional.Method(modid = "redstoneflux")
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.canConnect(from);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(final EnumFacing from) {
        return RFIntegration.toRF(this.getEnergy());
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(final EnumFacing from) {
        return RFIntegration.toRF(this.getMaxEnergy());
    }
    
    @Override
    public int getCapacity() {
        return this.tier.getCableCapacity();
    }
    
    @Override
    public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        final double toUse = Math.min(this.getMaxEnergy() - this.getEnergy(), amount);
        if (toUse < 1.0E-4 || (side != null && !this.canReceiveEnergy(side))) {
            return 0.0;
        }
        if (!simulate) {
            this.setEnergy(this.getEnergy() + toUse);
        }
        return toUse;
    }
    
    @Override
    public boolean canReceiveEnergy(final EnumFacing side) {
        return side == null || this.getConnectionType(side) == ConnectionType.NORMAL;
    }
    
    @Override
    public double getMaxEnergy() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return this.getTransmitter().getTransmitterNetwork().getCapacityAsDouble();
        }
        return this.getCapacity();
    }
    
    @Override
    public double getEnergy() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return this.getTransmitter().getTransmitterNetwork().buffer.amount;
        }
        return this.buffer.amount;
    }
    
    @Override
    public void setEnergy(final double energy) {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            this.getTransmitter().getTransmitterNetwork().buffer.amount = energy;
        }
        else {
            this.buffer.amount = energy;
        }
    }
    
    public double takeEnergy(final double energy, final boolean doEmit) {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return this.getTransmitter().getTransmitterNetwork().emit(energy, doEmit);
        }
        final double used = Math.min(this.getCapacity() - this.buffer.amount, energy);
        if (doEmit) {
            final EnergyStack buffer = this.buffer;
            buffer.amount += used;
        }
        return energy - used;
    }
    
    @Override
    public EnergyAcceptorWrapper getCachedAcceptor(final EnumFacing side) {
        return EnergyAcceptorWrapper.get(this.getCachedTile(side), side.func_176734_d());
    }
    
    @Override
    public boolean upgrade(final int tierOrdinal) {
        if (this.tier.ordinal() < BaseTier.ULTIMATE.ordinal() && tierOrdinal == this.tier.ordinal() + 1) {
            this.tier = CableTier.values()[this.tier.ordinal() + 1];
            this.markDirtyTransmitters();
            return this.sendDesc = true;
        }
        return false;
    }
    
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        this.tier = CableTier.values()[dataStream.readInt()];
        super.handlePacketData(dataStream);
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)this.tier.ordinal());
        super.getNetworkedData(data);
        return data;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_ACCEPTOR_CAPABILITY || capability == Capabilities.TESLA_CONSUMER_CAPABILITY || capability == CapabilityEnergy.ENERGY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_ACCEPTOR_CAPABILITY) {
            return (T)this;
        }
        if (capability == Capabilities.TESLA_CONSUMER_CAPABILITY) {
            return this.teslaManager.getWrapper(this, facing);
        }
        if (capability == CapabilityEnergy.ENERGY) {
            return this.forgeEnergyManager.getWrapper(this, facing);
        }
        return super.getCapability(capability, facing);
    }
}
