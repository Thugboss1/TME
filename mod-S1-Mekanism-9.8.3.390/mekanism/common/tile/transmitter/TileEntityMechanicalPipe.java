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
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.FluidTankInfo;
import javax.annotation.Nullable;
import java.util.Collection;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.api.transmitters.TransmissionType;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import mekanism.common.util.PipeUtils;
import mekanism.common.tier.BaseTier;
import mekanism.common.base.FluidHandlerWrapper;
import mekanism.common.capabilities.CapabilityWrapperManager;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.tier.PipeTier;
import mekanism.common.base.IFluidHandlerWrapper;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.transmitters.grid.FluidNetwork;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class TileEntityMechanicalPipe extends TileEntityTransmitter<IFluidHandler, FluidNetwork, FluidStack> implements IFluidHandlerWrapper
{
    public PipeTier tier;
    public float currentScale;
    public FluidTank buffer;
    public FluidStack lastWrite;
    public CapabilityWrapperManager<IFluidHandlerWrapper, FluidHandlerWrapper> manager;
    
    public TileEntityMechanicalPipe() {
        this.tier = PipeTier.BASIC;
        this.buffer = new FluidTank(1000);
        this.manager = new CapabilityWrapperManager<IFluidHandlerWrapper, FluidHandlerWrapper>(IFluidHandlerWrapper.class, FluidHandlerWrapper.class);
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.tier.getBaseTier();
    }
    
    @Override
    public void setBaseTier(final BaseTier baseTier) {
        this.tier = PipeTier.get(baseTier);
        this.buffer.setCapacity(this.getCapacity());
    }
    
    @Override
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K) {
            this.updateShare();
            final IFluidHandler[] connectedAcceptors = PipeUtils.getConnectedAcceptors(this.func_174877_v(), this.func_145831_w());
            for (final EnumFacing side : this.getConnections(ConnectionType.PULL)) {
                final IFluidHandler container = connectedAcceptors[side.ordinal()];
                if (container != null) {
                    final FluidStack received = container.drain(this.getAvailablePull(), false);
                    if (received == null || received.amount == 0 || this.takeFluid(received, false) != received.amount) {
                        continue;
                    }
                    container.drain(this.takeFluid(received, true), true);
                }
            }
        }
        super.func_73660_a();
    }
    
    @Override
    public void updateShare() {
        if (this.getTransmitter().hasTransmitterNetwork() && this.getTransmitter().getTransmitterNetworkSize() > 0) {
            final FluidStack last = this.getSaveShare();
            if ((last != null && (this.lastWrite == null || this.lastWrite.amount != last.amount || this.lastWrite.getFluid() != last.getFluid())) || (last == null && this.lastWrite != null)) {
                this.lastWrite = last;
                this.field_145850_b.func_175646_b(this.field_174879_c, (TileEntity)this);
            }
        }
    }
    
    private FluidStack getSaveShare() {
        final FluidNetwork transmitterNetwork = this.getTransmitter().getTransmitterNetwork();
        if (this.getTransmitter().hasTransmitterNetwork() && transmitterNetwork.buffer != null) {
            final int remain = transmitterNetwork.buffer.amount % transmitterNetwork.transmittersSize();
            int toSave = transmitterNetwork.buffer.amount / transmitterNetwork.transmittersSize();
            if (transmitterNetwork.firstTransmitter().equals(this.getTransmitter())) {
                toSave += remain;
            }
            return PipeUtils.copy(transmitterNetwork.buffer, toSave);
        }
        return null;
    }
    
    @Override
    public void onChunkUnload() {
        if (!this.func_145831_w().field_72995_K && this.getTransmitter().hasTransmitterNetwork() && this.lastWrite != null && this.getTransmitter().getTransmitterNetwork().buffer != null) {
            final FluidStack buffer = this.getTransmitter().getTransmitterNetwork().buffer;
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
            this.tier = PipeTier.values()[nbtTags.func_74762_e("tier")];
        }
        this.buffer.setCapacity(this.getCapacity());
        if (nbtTags.func_74764_b("cacheFluid")) {
            this.buffer.setFluid(FluidStack.loadFluidStackFromNBT(nbtTags.func_74775_l("cacheFluid")));
        }
        else {
            this.buffer.setFluid((FluidStack)null);
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.lastWrite != null && this.lastWrite.amount > 0) {
            nbtTags.func_74782_a("cacheFluid", (NBTBase)this.lastWrite.writeToNBT(new NBTTagCompound()));
        }
        else {
            nbtTags.func_82580_o("cacheFluid");
        }
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        return nbtTags;
    }
    
    public TransmissionType getTransmissionType() {
        return TransmissionType.FLUID;
    }
    
    @Override
    public BlockStateTransmitter.TransmitterType getTransmitterType() {
        return BlockStateTransmitter.TransmitterType.MECHANICAL_PIPE;
    }
    
    @Override
    public boolean isValidAcceptor(final TileEntity acceptor, final EnumFacing side) {
        return PipeUtils.isValidAcceptorOnSide(acceptor, side);
    }
    
    @Override
    public boolean isValidTransmitter(final TileEntity tileEntity) {
        if (!super.isValidTransmitter(tileEntity)) {
            return false;
        }
        if (!(tileEntity instanceof TileEntityMechanicalPipe)) {
            return true;
        }
        final FluidStack buffer = ((TileEntityTransmitter<A, N, FluidStack>)this).getBufferWithFallback();
        final FluidStack otherBuffer = ((TileEntityTransmitter<A, N, FluidStack>)tileEntity).getBufferWithFallback();
        return buffer == null || otherBuffer == null || buffer.isFluidEqual(otherBuffer);
    }
    
    @Override
    public FluidNetwork createNewNetwork() {
        return new FluidNetwork();
    }
    
    @Override
    public FluidNetwork createNetworkByMerging(final Collection<FluidNetwork> networks) {
        return new FluidNetwork(networks);
    }
    
    @Override
    protected boolean canHaveIncompatibleNetworks() {
        return true;
    }
    
    @Override
    public int getCapacity() {
        return this.tier.getPipeCapacity();
    }
    
    @Nullable
    @Override
    public FluidStack getBuffer() {
        return (this.buffer == null) ? null : this.buffer.getFluid();
    }
    
    @Override
    public void takeShare() {
        if (this.getTransmitter().hasTransmitterNetwork() && this.getTransmitter().getTransmitterNetwork().buffer != null && this.lastWrite != null) {
            final FluidStack buffer = this.getTransmitter().getTransmitterNetwork().buffer;
            buffer.amount -= this.lastWrite.amount;
            this.buffer.setFluid(this.lastWrite);
        }
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.takeFluid(resource, doFill);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return this.getConnectionType(from) == ConnectionType.NORMAL;
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if (from != null && this.getConnectionType(from) != ConnectionType.NONE) {
            return this.getAllTanks();
        }
        return PipeUtils.EMPTY;
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            final FluidNetwork network = this.getTransmitter().getTransmitterNetwork();
            return new FluidTankInfo[] { new FluidTankInfo(network.getBuffer(), network.getCapacity()) };
        }
        return new FluidTankInfo[] { this.buffer.getInfo() };
    }
    
    public int getPullAmount() {
        return this.tier.getPipePullAmount();
    }
    
    @Override
    public IFluidHandler getCachedAcceptor(final EnumFacing side) {
        final TileEntity tile = this.getCachedTile(side);
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, (Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d())) {
            return CapabilityUtils.getCapability((ICapabilityProvider)tile, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    public int getAvailablePull() {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return Math.min(this.getPullAmount(), this.getTransmitter().getTransmitterNetwork().getFluidNeeded());
        }
        return Math.min(this.getPullAmount(), this.buffer.getCapacity() - this.buffer.getFluidAmount());
    }
    
    public int takeFluid(final FluidStack fluid, final boolean doEmit) {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            return this.getTransmitter().getTransmitterNetwork().emit(fluid, doEmit);
        }
        return this.buffer.fill(fluid, doEmit);
    }
    
    @Override
    public boolean upgrade(final int tierOrdinal) {
        if (this.tier.ordinal() < BaseTier.ULTIMATE.ordinal() && tierOrdinal == this.tier.ordinal() + 1) {
            this.tier = PipeTier.values()[this.tier.ordinal() + 1];
            this.markDirtyTransmitters();
            return this.sendDesc = true;
        }
        return false;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) throws Exception {
        this.tier = PipeTier.values()[dataStream.readInt()];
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
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.manager.getWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
}
