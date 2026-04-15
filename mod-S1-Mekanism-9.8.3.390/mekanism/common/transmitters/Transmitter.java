// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters;

import mekanism.api.transmitters.IGridTransmitter;
import mekanism.api.transmitters.DynamicNetwork;

public abstract class Transmitter<ACCEPTOR, NETWORK extends DynamicNetwork<ACCEPTOR, NETWORK, BUFFER>, BUFFER> implements IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>
{
    public NETWORK theNetwork;
    public boolean orphaned;
    
    public Transmitter() {
        this.theNetwork = null;
        this.orphaned = true;
    }
    
    @Override
    public NETWORK getTransmitterNetwork() {
        return this.theNetwork;
    }
    
    @Override
    public void setTransmitterNetwork(final NETWORK network) {
        if (this.theNetwork == network) {
            return;
        }
        if (this.world().field_72995_K && this.theNetwork != null) {
            this.theNetwork.removeTransmitter(this);
        }
        this.theNetwork = network;
        this.orphaned = (this.theNetwork == null);
        if (this.world().field_72995_K && this.theNetwork != null) {
            this.theNetwork.addTransmitter(this);
        }
        this.setRequestsUpdate();
    }
    
    @Override
    public boolean hasTransmitterNetwork() {
        return !this.isOrphan() && this.getTransmitterNetwork() != null;
    }
    
    @Override
    public int getTransmitterNetworkSize() {
        return this.hasTransmitterNetwork() ? this.getTransmitterNetwork().getSize() : 0;
    }
    
    @Override
    public int getTransmitterNetworkAcceptorSize() {
        return this.hasTransmitterNetwork() ? this.getTransmitterNetwork().getAcceptorSize() : 0;
    }
    
    @Override
    public String getTransmitterNetworkNeeded() {
        return this.hasTransmitterNetwork() ? this.getTransmitterNetwork().getNeededInfo() : "No Network";
    }
    
    @Override
    public String getTransmitterNetworkFlow() {
        return this.hasTransmitterNetwork() ? this.getTransmitterNetwork().getFlowInfo() : "No Network";
    }
    
    @Override
    public String getTransmitterNetworkBuffer() {
        return this.hasTransmitterNetwork() ? this.getTransmitterNetwork().getStoredInfo() : "No Network";
    }
    
    @Override
    public double getTransmitterNetworkCapacity() {
        return this.hasTransmitterNetwork() ? this.getTransmitterNetwork().getCapacityAsDouble() : this.getCapacity();
    }
    
    @Override
    public boolean isOrphan() {
        return this.orphaned;
    }
    
    @Override
    public void setOrphan(final boolean nowOrphaned) {
        this.orphaned = nowOrphaned;
    }
}
