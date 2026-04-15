// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import mekanism.api.transmitters.DynamicNetwork;
import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import javax.annotation.Nullable;
import java.util.Collection;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import mekanism.common.util.GasUtils;
import mekanism.common.tier.BaseTier;
import javax.annotation.Nonnull;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import net.minecraft.util.EnumFacing;
import mekanism.api.gas.GasTank;
import mekanism.common.tier.TubeTier;
import mekanism.api.gas.GasStack;
import mekanism.common.transmitters.grid.GasNetwork;
import mekanism.api.gas.IGasHandler;

public class TileEntityPressurizedTube extends TileEntityTransmitter<IGasHandler, GasNetwork, GasStack> implements IGasHandler
{
    public TubeTier tier;
    public float currentScale;
    public GasTank buffer;
    public GasStack lastWrite;
    private IGasHandler nullHandler;
    
    public TileEntityPressurizedTube() {
        this.tier = TubeTier.BASIC;
        this.buffer = new GasTank(this.getCapacity());
        this.nullHandler = new IGasHandler() {
            @Override
            public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
                return 0;
            }
            
            @Override
            public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
                return null;
            }
            
            @Override
            public boolean canReceiveGas(final EnumFacing side, final Gas type) {
                return false;
            }
            
            @Override
            public boolean canDrawGas(final EnumFacing side, final Gas type) {
                return false;
            }
            
            @Nonnull
            @Override
            public GasTankInfo[] getTankInfo() {
                return TileEntityPressurizedTube.this.getTankInfo();
            }
        };
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.tier.getBaseTier();
    }
    
    @Override
    public void setBaseTier(final BaseTier baseTier) {
        this.tier = TubeTier.get(baseTier);
        this.buffer.setMaxGas(this.getCapacity());
    }
    
    @Override
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K) {
            this.updateShare();
            final IGasHandler[] connectedAcceptors = GasUtils.getConnectedAcceptors(this.func_174877_v(), this.func_145831_w());
            for (final EnumFacing side : this.getConnections(ConnectionType.PULL)) {
                final IGasHandler container = connectedAcceptors[side.ordinal()];
                if (container != null) {
                    final GasStack received = container.drawGas(side.func_176734_d(), this.getAvailablePull(), false);
                    if (received == null || received.amount == 0 || this.takeGas(received, false) != received.amount) {
                        continue;
                    }
                    container.drawGas(side.func_176734_d(), this.takeGas(received, true), true);
                }
            }
        }
        else {
            final float targetScale = this.getTransmitter().hasTransmitterNetwork() ? this.getTransmitter().getTransmitterNetwork().gasScale : (this.buffer.getStored() / (float)this.buffer.getMaxGas());
            if (Math.abs(this.currentScale - targetScale) > 0.01) {
                this.currentScale = (9.0f * this.currentScale + targetScale) / 10.0f;
            }
        }
        super.func_73660_a();
    }
    
    public int getAvailablePull() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return Math.min(this.tier.getTubePullAmount(), this.getTransmitter().getTransmitterNetwork().getGasNeeded());
        }
        return Math.min(this.tier.getTubePullAmount(), this.buffer.getNeeded());
    }
    
    @Override
    public void updateShare() {
        if (this.getTransmitter().hasTransmitterNetwork() && this.getTransmitter().getTransmitterNetworkSize() > 0) {
            final GasStack last = this.getSaveShare();
            if ((last != null && (this.lastWrite == null || this.lastWrite.amount != last.amount || this.lastWrite.getGas() != last.getGas())) || (last == null && this.lastWrite != null)) {
                this.lastWrite = last;
                this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
            }
        }
    }
    
    private GasStack getSaveShare() {
        if (this.getTransmitter().hasTransmitterNetwork() && this.getTransmitter().getTransmitterNetwork().buffer != null) {
            final int remain = this.getTransmitter().getTransmitterNetwork().buffer.amount % this.getTransmitter().getTransmitterNetwork().transmittersSize();
            int toSave = this.getTransmitter().getTransmitterNetwork().buffer.amount / this.getTransmitter().getTransmitterNetwork().transmittersSize();
            if (this.getTransmitter().getTransmitterNetwork().firstTransmitter().equals(this.getTransmitter())) {
                toSave += remain;
            }
            return new GasStack(this.getTransmitter().getTransmitterNetwork().buffer.getGas(), toSave);
        }
        return null;
    }
    
    @Override
    public void onChunkUnload() {
        if (!this.func_145831_w().field_72995_K && this.getTransmitter().hasTransmitterNetwork() && this.lastWrite != null && this.getTransmitter().getTransmitterNetwork().buffer != null) {
            final GasStack buffer = this.getTransmitter().getTransmitterNetwork().buffer;
            buffer.amount -= this.lastWrite.amount;
            if (this.getTransmitter().getTransmitterNetwork().buffer.amount <= 0) {
                this.getTransmitter().getTransmitterNetwork().buffer = null;
            }
        }
        super.onChunkUnload();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("tier")) {
            this.tier = TubeTier.values()[nbtTags.func_74762_e("tier")];
        }
        this.buffer.setMaxGas(this.getCapacity());
        if (nbtTags.func_74764_b("cacheGas")) {
            this.buffer.setGas(GasStack.readFromNBT(nbtTags.func_74775_l("cacheGas")));
        }
        else {
            this.buffer.setGas(null);
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.lastWrite != null && this.lastWrite.amount > 0) {
            nbtTags.func_74782_a("cacheGas", (NBTBase)this.lastWrite.write(new NBTTagCompound()));
        }
        else {
            nbtTags.func_82580_o("cacheGas");
        }
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        return nbtTags;
    }
    
    public TransmissionType getTransmissionType() {
        return TransmissionType.GAS;
    }
    
    @Override
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.PRESSURIZED_TUBE;
    }
    
    @Override
    public boolean isValidAcceptor(final TileEntity tile, final EnumFacing side) {
        return GasUtils.isValidAcceptorOnSide(tile, side);
    }
    
    @Override
    public boolean isValidTransmitter(final TileEntity tileEntity) {
        if (!super.isValidTransmitter(tileEntity)) {
            return false;
        }
        if (!(tileEntity instanceof TileEntityPressurizedTube)) {
            return true;
        }
        final GasStack buffer = ((TileEntityTransmitter<A, N, GasStack>)this).getBufferWithFallback();
        final GasStack otherBuffer = ((TileEntityTransmitter<A, N, GasStack>)tileEntity).getBufferWithFallback();
        return buffer == null || otherBuffer == null || buffer.isGasEqual(otherBuffer);
    }
    
    @Override
    public GasNetwork createNewNetwork() {
        return new GasNetwork();
    }
    
    @Override
    public GasNetwork createNetworkByMerging(final Collection<GasNetwork> networks) {
        return new GasNetwork(networks);
    }
    
    @Override
    protected boolean canHaveIncompatibleNetworks() {
        return true;
    }
    
    @Override
    public int getCapacity() {
        return this.tier.getTubeCapacity();
    }
    
    @Nullable
    @Override
    public GasStack getBuffer() {
        if (this.buffer == null) {
            return null;
        }
        final GasStack gas = this.buffer.getGas();
        return (gas == null || gas.amount == 0) ? null : gas;
    }
    
    @Override
    public void takeShare() {
        if (this.getTransmitter().hasTransmitterNetwork() && this.getTransmitter().getTransmitterNetwork().buffer != null && this.lastWrite != null) {
            final GasStack buffer = this.getTransmitter().getTransmitterNetwork().buffer;
            buffer.amount -= this.lastWrite.amount;
            this.buffer.setGas(this.lastWrite);
        }
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.getConnectionType(side) == ConnectionType.NORMAL || this.getConnectionType(side) == ConnectionType.PULL) {
            return this.takeGas(stack, doTransfer);
        }
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.getConnectionType(side) == ConnectionType.NORMAL || this.getConnectionType(side) == ConnectionType.PULL;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    public int takeGas(final GasStack gasStack, final boolean doEmit) {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return this.getTransmitter().getTransmitterNetwork().emit(gasStack, doEmit);
        }
        return this.buffer.receive(gasStack, doEmit);
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            final GasNetwork network = this.getTransmitter().getTransmitterNetwork();
            final GasTank networkTank = new GasTank(network.getCapacity());
            networkTank.setGas(network.getBuffer());
            return new GasTankInfo[] { networkTank };
        }
        return new GasTankInfo[] { this.buffer };
    }
    
    @Override
    public IGasHandler getCachedAcceptor(final EnumFacing side) {
        final TileEntity tile = this.getCachedTile(side);
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GAS_HANDLER_CAPABILITY, side.func_176734_d())) {
            return CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.GAS_HANDLER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public boolean upgrade(final int tierOrdinal) {
        if (this.tier.ordinal() < BaseTier.ULTIMATE.ordinal() && tierOrdinal == this.tier.ordinal() + 1) {
            this.tier = TubeTier.values()[this.tier.ordinal() + 1];
            this.markDirtyTransmitters();
            return this.sendDesc = true;
        }
        return false;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        this.tier = TubeTier.values()[dataStream.readInt()];
        super.handlePacketData(dataStream);
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)this.tier.ordinal());
        super.getNetworkedData(data);
        return data;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.GAS_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability != Capabilities.GAS_HANDLER_CAPABILITY) {
            return super.getCapability(capability, side);
        }
        if (side == null) {
            return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this.nullHandler);
        }
        return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this);
    }
}
