// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import mekanism.api.transmitters.TransmissionType;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraft.world.World;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.transmitters.IGridTransmitter;
import mekanism.api.transmitters.DynamicNetwork;

public class DefaultGridTransmitter<A, N extends DynamicNetwork<A, N, BUFFER>, BUFFER> implements IGridTransmitter<A, N, BUFFER>
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IGridTransmitter.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultGridTransmitter::new);
    }
    
    @Override
    public boolean hasTransmitterNetwork() {
        return false;
    }
    
    @Override
    public N getTransmitterNetwork() {
        return null;
    }
    
    @Override
    public void setTransmitterNetwork(final N network) {
    }
    
    @Override
    public int getTransmitterNetworkSize() {
        return 0;
    }
    
    @Override
    public int getTransmitterNetworkAcceptorSize() {
        return 0;
    }
    
    @Override
    public String getTransmitterNetworkNeeded() {
        return null;
    }
    
    @Override
    public String getTransmitterNetworkFlow() {
        return null;
    }
    
    @Override
    public String getTransmitterNetworkBuffer() {
        return null;
    }
    
    @Override
    public double getTransmitterNetworkCapacity() {
        return 0.0;
    }
    
    @Override
    public int getCapacity() {
        return 0;
    }
    
    @Override
    public World world() {
        return null;
    }
    
    @Override
    public Coord4D coord() {
        return null;
    }
    
    @Override
    public Coord4D getAdjacentConnectableTransmitterCoord(final EnumFacing side) {
        return null;
    }
    
    @Override
    public A getAcceptor(final EnumFacing side) {
        return null;
    }
    
    @Override
    public boolean isValid() {
        return false;
    }
    
    @Override
    public boolean isOrphan() {
        return false;
    }
    
    @Override
    public void setOrphan(final boolean orphaned) {
    }
    
    @Override
    public N createEmptyNetwork() {
        return null;
    }
    
    @Override
    public N mergeNetworks(final Collection<N> toMerge) {
        return null;
    }
    
    @Override
    public N getExternalNetwork(final Coord4D from) {
        return null;
    }
    
    @Override
    public void takeShare() {
    }
    
    @Override
    public void updateShare() {
    }
    
    @Override
    public BUFFER getBuffer() {
        return null;
    }
    
    @Override
    public void setRequestsUpdate() {
    }
    
    @Override
    public TransmissionType getTransmissionType() {
        return null;
    }
    
    @Override
    public boolean isCompatibleWith(final IGridTransmitter<A, N, BUFFER> other) {
        return false;
    }
}
