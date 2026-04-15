// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.transmitters;

import javax.annotation.Nullable;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraft.world.World;

public interface IGridTransmitter<ACCEPTOR, NETWORK extends DynamicNetwork<ACCEPTOR, NETWORK, BUFFER>, BUFFER> extends ITransmitter
{
    boolean hasTransmitterNetwork();
    
    NETWORK getTransmitterNetwork();
    
    void setTransmitterNetwork(final NETWORK p0);
    
    void setRequestsUpdate();
    
    int getTransmitterNetworkSize();
    
    int getTransmitterNetworkAcceptorSize();
    
    String getTransmitterNetworkNeeded();
    
    String getTransmitterNetworkFlow();
    
    String getTransmitterNetworkBuffer();
    
    double getTransmitterNetworkCapacity();
    
    int getCapacity();
    
    World world();
    
    Coord4D coord();
    
    Coord4D getAdjacentConnectableTransmitterCoord(final EnumFacing p0);
    
    ACCEPTOR getAcceptor(final EnumFacing p0);
    
    boolean isValid();
    
    boolean isOrphan();
    
    void setOrphan(final boolean p0);
    
    NETWORK createEmptyNetwork();
    
    NETWORK mergeNetworks(final Collection<NETWORK> p0);
    
    NETWORK getExternalNetwork(final Coord4D p0);
    
    void takeShare();
    
    void updateShare();
    
    @Nullable
    BUFFER getBuffer();
    
    @Nullable
    default BUFFER getBufferWithFallback() {
        final BUFFER buffer = this.getBuffer();
        if (buffer == null && this.hasTransmitterNetwork()) {
            return this.getTransmitterNetwork().getBuffer();
        }
        return buffer;
    }
    
    default boolean isCompatibleWith(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> other) {
        return true;
    }
    
    default void connectionFailed() {
    }
}
