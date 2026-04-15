// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters;

import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.transmitters.ITransmitter;
import mekanism.api.transmitters.TransmissionType;
import mekanism.api.transmitters.IGridTransmitter;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraft.world.World;
import mekanism.common.tile.transmitter.TileEntityTransmitter;
import mekanism.api.transmitters.DynamicNetwork;

public class TransmitterImpl<ACCEPTOR, NETWORK extends DynamicNetwork<ACCEPTOR, NETWORK, BUFFER>, BUFFER> extends Transmitter<ACCEPTOR, NETWORK, BUFFER>
{
    public TileEntityTransmitter<ACCEPTOR, NETWORK, BUFFER> containingTile;
    
    public TransmitterImpl(final TileEntityTransmitter<ACCEPTOR, NETWORK, BUFFER> multiPart) {
        this.setTileEntity(multiPart);
    }
    
    @Override
    public int getCapacity() {
        return this.getTileEntity().getCapacity();
    }
    
    @Override
    public World world() {
        return this.getTileEntity().func_145831_w();
    }
    
    @Override
    public Coord4D coord() {
        return new Coord4D(this.getTileEntity().func_174877_v(), this.getTileEntity().func_145831_w());
    }
    
    @Override
    public Coord4D getAdjacentConnectableTransmitterCoord(final EnumFacing side) {
        final Coord4D sideCoord = this.coord().offset(side);
        final TileEntity potentialTransmitterTile = sideCoord.getTileEntity((IBlockAccess)this.world());
        if (!this.containingTile.canConnectMutual(side)) {
            return null;
        }
        if (CapabilityUtils.hasCapability((ICapabilityProvider)potentialTransmitterTile, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d())) {
            final IGridTransmitter transmitter = CapabilityUtils.getCapability((ICapabilityProvider)potentialTransmitterTile, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d());
            if (TransmissionType.checkTransmissionType(transmitter, this.getTransmissionType()) && this.containingTile.isValidTransmitter(potentialTransmitterTile)) {
                return sideCoord;
            }
        }
        return null;
    }
    
    @Override
    public boolean isCompatibleWith(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> other) {
        return !(other instanceof TransmitterImpl) || this.containingTile.isValidTransmitter(((TransmitterImpl)other).containingTile);
    }
    
    @Override
    public void connectionFailed() {
        this.containingTile.delayedRefresh = true;
    }
    
    @Override
    public ACCEPTOR getAcceptor(final EnumFacing side) {
        return this.getTileEntity().getCachedAcceptor(side);
    }
    
    @Override
    public boolean isValid() {
        final TileEntityTransmitter cont = this.getTileEntity();
        return cont != null && !cont.func_145837_r() && this.coord().exists(this.world()) && this.coord().getTileEntity((IBlockAccess)this.world()) == cont && cont.getTransmitter() == this;
    }
    
    @Override
    public NETWORK createEmptyNetwork() {
        return this.getTileEntity().createNewNetwork();
    }
    
    @Override
    public NETWORK getExternalNetwork(final Coord4D from) {
        final TileEntity tile = from.getTileEntity((IBlockAccess)this.world());
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, null)) {
            final IGridTransmitter transmitter = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, null);
            if (TransmissionType.checkTransmissionType(transmitter, this.getTransmissionType())) {
                return transmitter.getTransmitterNetwork();
            }
        }
        return null;
    }
    
    @Override
    public void takeShare() {
        this.containingTile.takeShare();
    }
    
    @Override
    public void updateShare() {
        this.containingTile.updateShare();
    }
    
    @Nullable
    @Override
    public BUFFER getBuffer() {
        return this.getTileEntity().getBuffer();
    }
    
    @Nullable
    @Override
    public BUFFER getBufferWithFallback() {
        return this.getTileEntity().getBufferWithFallback();
    }
    
    @Override
    public NETWORK mergeNetworks(final Collection<NETWORK> toMerge) {
        return this.getTileEntity().createNetworkByMerging(toMerge);
    }
    
    @Override
    public TransmissionType getTransmissionType() {
        return this.getTileEntity().getTransmissionType();
    }
    
    @Override
    public void setRequestsUpdate() {
        this.containingTile.sendDesc = true;
    }
    
    public TileEntityTransmitter<ACCEPTOR, NETWORK, BUFFER> getTileEntity() {
        return this.containingTile;
    }
    
    public void setTileEntity(final TileEntityTransmitter<ACCEPTOR, NETWORK, BUFFER> containingPart) {
        this.containingTile = containingPart;
    }
}
