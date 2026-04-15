// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import mekanism.api.transmitters.DynamicNetwork;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.HeatUtils;
import mekanism.common.ColourRGBA;
import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import mekanism.common.Mekanism;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.transmitters.TransmissionType;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.block.states.BlockStateTransmitter;
import java.util.Collection;
import mekanism.common.tier.BaseTier;
import mekanism.common.tier.ConductorTier;
import mekanism.common.transmitters.grid.HeatNetwork;
import mekanism.api.IHeatTransfer;

public class TileEntityThermodynamicConductor extends TileEntityTransmitter<IHeatTransfer, HeatNetwork, Void> implements IHeatTransfer
{
    public ConductorTier tier;
    public double temperature;
    public double clientTemperature;
    public double heatToAbsorb;
    
    public TileEntityThermodynamicConductor() {
        this.tier = ConductorTier.BASIC;
        this.temperature = 0.0;
        this.clientTemperature = 0.0;
        this.heatToAbsorb = 0.0;
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.tier.getBaseTier();
    }
    
    @Override
    public void setBaseTier(final BaseTier baseTier) {
        this.tier = ConductorTier.get(baseTier);
    }
    
    @Override
    public HeatNetwork createNewNetwork() {
        return new HeatNetwork();
    }
    
    @Override
    public HeatNetwork createNetworkByMerging(final Collection<HeatNetwork> networks) {
        return new HeatNetwork(networks);
    }
    
    @Override
    public int getCapacity() {
        return 0;
    }
    
    @Override
    public Void getBuffer() {
        return null;
    }
    
    @Override
    public void takeShare() {
    }
    
    @Override
    public void updateShare() {
    }
    
    @Override
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.THERMODYNAMIC_CONDUCTOR;
    }
    
    @Override
    public boolean isValidAcceptor(final TileEntity tile, final EnumFacing side) {
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
            final IHeatTransfer transfer = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
            return transfer.canConnectHeat(side.func_176734_d());
        }
        return false;
    }
    
    public TransmissionType getTransmissionType() {
        return TransmissionType.HEAT;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.temperature = nbtTags.func_74769_h("temperature");
        if (nbtTags.func_74764_b("tier")) {
            this.tier = ConductorTier.values()[nbtTags.func_74762_e("tier")];
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74780_a("temperature", this.temperature);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        return nbtTags;
    }
    
    public void sendTemp() {
        Mekanism.packetHandler.sendUpdatePacket(this);
    }
    
    @Override
    public IHeatTransfer getCachedAcceptor(final EnumFacing side) {
        final TileEntity tile = this.getCachedTile(side);
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
            return CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        this.tier = ConductorTier.values()[dataStream.readInt()];
        super.handlePacketData(dataStream);
        this.temperature = dataStream.readDouble();
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)this.tier.ordinal());
        super.getNetworkedData(data);
        data.add((Object)this.temperature);
        return data;
    }
    
    public ColourRGBA getBaseColour() {
        return this.tier.getBaseColour();
    }
    
    @Override
    public double getTemp() {
        return this.temperature;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return this.tier.getInverseConduction();
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return this.tier.getInverseConductionInsulation();
    }
    
    @Override
    public void transferHeatTo(final double heat) {
        this.heatToAbsorb += heat;
    }
    
    @Override
    public double[] simulateHeat() {
        return HeatUtils.simulate(this);
    }
    
    @Override
    public double applyTemperatureChange() {
        this.temperature += this.tier.getInverseHeatCapacity() * this.heatToAbsorb;
        this.heatToAbsorb = 0.0;
        if (Math.abs(this.temperature - this.clientTemperature) > this.temperature / 20.0) {
            this.clientTemperature = this.temperature;
            this.sendTemp();
        }
        return this.temperature;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return true;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        if (TileEntitySidedPipe.connectionMapContainsSide(this.getAllCurrentConnections(), side)) {
            final TileEntity adj = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
            return CapabilityUtils.getCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.HEAT_TRANSFER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)Capabilities.HEAT_TRANSFER_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean upgrade(final int tierOrdinal) {
        if (this.tier.ordinal() < BaseTier.ULTIMATE.ordinal() && tierOrdinal == this.tier.ordinal() + 1) {
            this.tier = ConductorTier.values()[this.tier.ordinal() + 1];
            this.markDirtyTransmitters();
            return this.sendDesc = true;
        }
        return false;
    }
}
