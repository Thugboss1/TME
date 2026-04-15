// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.transmitter;

import mekanism.common.capabilities.Capabilities;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import mekanism.api.Coord4D;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import mekanism.api.transmitters.IGridTransmitter;
import mekanism.api.transmitters.TransmitterNetworkRegistry;
import java.util.Collection;
import mekanism.common.transmitters.TransmitterImpl;
import mekanism.api.IAlloyInteraction;
import mekanism.api.transmitters.DynamicNetwork;

public abstract class TileEntityTransmitter<A, N extends DynamicNetwork<A, N, BUFFER>, BUFFER> extends TileEntitySidedPipe implements IAlloyInteraction
{
    public TransmitterImpl<A, N, BUFFER> transmitterDelegate;
    public boolean unloaded;
    public boolean dataRequest;
    public boolean delayedRefresh;
    private N lastClientNetwork;
    
    public TileEntityTransmitter() {
        this.unloaded = true;
        this.dataRequest = false;
        this.delayedRefresh = false;
        this.lastClientNetwork = null;
        this.transmitterDelegate = new TransmitterImpl<A, N, BUFFER>(this);
    }
    
    public TransmitterImpl<A, N, BUFFER> getTransmitter() {
        return this.transmitterDelegate;
    }
    
    public abstract N createNewNetwork();
    
    public abstract N createNetworkByMerging(final Collection<N> p0);
    
    @Override
    public void onWorldJoin() {
        if (!this.func_145831_w().field_72995_K) {
            TransmitterNetworkRegistry.registerOrphanTransmitter(this.getTransmitter());
        }
        else if (this.lastClientNetwork != null) {
            this.getTransmitter().setTransmitterNetwork(this.lastClientNetwork);
        }
        this.unloaded = false;
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.delayedRefresh) {
            this.delayedRefresh = false;
            this.refreshConnections();
        }
        if (this.func_145831_w().field_72995_K && !this.dataRequest) {
            this.dataRequest = true;
            MinecraftForge.EVENT_BUS.post((Event)new DynamicNetwork.NetworkClientRequest(this.func_145831_w().func_175625_s(this.func_174877_v())));
        }
    }
    
    @Override
    public void onChunkUnload() {
        if (!this.func_145831_w().field_72995_K) {
            this.getTransmitter().takeShare();
        }
        super.onChunkUnload();
    }
    
    @Override
    public void onWorldSeparate() {
        this.unloaded = true;
        if (!this.func_145831_w().field_72995_K) {
            TransmitterNetworkRegistry.invalidateTransmitter(this.getTransmitter());
        }
        else {
            this.lastClientNetwork = this.getTransmitter().getTransmitterNetwork();
            this.getTransmitter().setTransmitterNetwork(null);
        }
    }
    
    public void markDirtyTransmitters() {
        super.markDirtyTransmitters();
        if (this.getTransmitter().hasTransmitterNetwork()) {
            TransmitterNetworkRegistry.invalidateTransmitter(this.getTransmitter());
        }
    }
    
    public void markDirtyAcceptor(final EnumFacing side) {
        super.markDirtyAcceptor(side);
        if (this.getTransmitter().hasTransmitterNetwork()) {
            this.getTransmitter().getTransmitterNetwork().acceptorChanged(this.getTransmitter(), side);
        }
    }
    
    protected boolean canHaveIncompatibleNetworks() {
        return false;
    }
    
    @Override
    protected void recheckConnections(final byte newlyEnabledTransmitters) {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            if (this.canHaveIncompatibleNetworks()) {
                boolean networkUpdated = false;
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    if (TileEntitySidedPipe.connectionMapContainsSide(newlyEnabledTransmitters, side)) {
                        networkUpdated |= this.recheckConnectionPrechecked(side);
                    }
                }
                if (networkUpdated) {
                    this.refreshNetwork();
                }
            }
        }
        else {
            super.recheckConnections(newlyEnabledTransmitters);
        }
    }
    
    @Override
    protected void recheckConnection(final EnumFacing side) {
        if (this.canHaveIncompatibleNetworks() && this.getTransmitter().hasTransmitterNetwork() && this.recheckConnectionPrechecked(side)) {
            this.refreshNetwork();
        }
    }
    
    private void refreshNetwork() {
        final N network = this.getTransmitter().getTransmitterNetwork();
        network.queueClientUpdate(network.getTransmitters());
        final IGridTransmitter[] array;
        final IGridTransmitter[] transmitters = array = network.getTransmitters().toArray(new IGridTransmitter[0]);
        for (final IGridTransmitter transmitter : array) {
            if (transmitter instanceof TransmitterImpl) {
                ((TransmitterImpl)transmitter).containingTile.refreshConnections();
            }
        }
    }
    
    private boolean recheckConnectionPrechecked(final EnumFacing side) {
        final TileEntity tileEntity = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(side));
        if (tileEntity instanceof TileEntityTransmitter) {
            N network = this.getTransmitter().getTransmitterNetwork();
            final TileEntityTransmitter other = (TileEntityTransmitter)tileEntity;
            if (other.canHaveIncompatibleNetworks() && other.getTransmitter().hasTransmitterNetwork()) {
                N otherNetwork = (N)other.getTransmitter().getTransmitterNetwork();
                if (network != otherNetwork && ((DynamicNetwork<ACCEPTOR, N, BUFFER>)network).isCompatibleWith(otherNetwork)) {
                    if (this.getBufferWithFallback() == null) {
                        final N tempNetwork = network;
                        network = otherNetwork;
                        otherNetwork = tempNetwork;
                    }
                    ((DynamicNetwork<ACCEPTOR, N, BUFFER>)network).adoptTransmittersAndAcceptorsFrom(otherNetwork);
                    otherNetwork.deregister();
                    network.commit();
                    network.updateCapacity();
                    network.clampBuffer();
                    return true;
                }
            }
        }
        return false;
    }
    
    public abstract A getCachedAcceptor(final EnumFacing p0);
    
    protected TileEntity getCachedTile(final EnumFacing side) {
        final ConnectionType type = this.connectionTypes[side.ordinal()];
        if (type == ConnectionType.PULL || type == ConnectionType.NONE) {
            return null;
        }
        return TileEntitySidedPipe.connectionMapContainsSide(this.currentAcceptorConnections, side) ? this.cachedAcceptors[side.ordinal()] : null;
    }
    
    @Override
    public void onAlloyInteraction(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final int tierOrdinal) {
        if (this.getTransmitter().hasTransmitterNetwork()) {
            int upgraded = 0;
            final List<IGridTransmitter<A, N, BUFFER>> list = new ArrayList<IGridTransmitter<A, N, BUFFER>>(this.getTransmitter().getTransmitterNetwork().getTransmitters());
            list.sort((o1, o2) -> {
                if (o1 != null && o2 != null) {
                    final Coord4D thisCoord = new Coord4D(this.func_174877_v(), this.func_145831_w());
                    final Coord4D o1Coord = o1.coord();
                    final Coord4D o2Coord = o2.coord();
                    return Integer.compare(o1Coord.distanceTo(thisCoord), o2Coord.distanceTo(thisCoord));
                }
                else {
                    return 0;
                }
            });
            for (final IGridTransmitter<A, N, BUFFER> iter : list) {
                if (iter instanceof TransmitterImpl) {
                    final TileEntityTransmitter t = ((TransmitterImpl)iter).containingTile;
                    if (t.upgrade(tierOrdinal) && ++upgraded == 8) {
                        break;
                    }
                    continue;
                }
            }
            if (upgraded > 0 && !player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
                if (stack.func_190916_E() == 0) {
                    player.func_184611_a(hand, ItemStack.field_190927_a);
                }
            }
        }
    }
    
    public boolean upgrade(final int tierOrdinal) {
        return false;
    }
    
    public abstract int getCapacity();
    
    @Nullable
    public abstract BUFFER getBuffer();
    
    @Nullable
    public BUFFER getBufferWithFallback() {
        final BUFFER buffer = this.getBuffer();
        if (buffer == null && this.getTransmitter().hasTransmitterNetwork()) {
            return this.getTransmitter().getTransmitterNetwork().getBuffer();
        }
        return buffer;
    }
    
    public abstract void takeShare();
    
    public abstract void updateShare();
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.GRID_TRANSMITTER_CAPABILITY || capability == Capabilities.ALLOY_INTERACTION_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.GRID_TRANSMITTER_CAPABILITY) {
            return (T)Capabilities.GRID_TRANSMITTER_CAPABILITY.cast((Object)this.getTransmitter());
        }
        if (capability == Capabilities.ALLOY_INTERACTION_CAPABILITY) {
            return (T)Capabilities.ALLOY_INTERACTION_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
}
