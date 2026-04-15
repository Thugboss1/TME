// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.transmitters;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.world.World;
import mekanism.api.Range4D;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import java.util.Map;
import mekanism.api.Coord4D;
import java.util.Set;
import mekanism.api.IClientTicker;

public abstract class DynamicNetwork<ACCEPTOR, NETWORK extends DynamicNetwork<ACCEPTOR, NETWORK, BUFFER>, BUFFER> implements IClientTicker, INetworkDataHandler
{
    protected Set<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> transmitters;
    protected Set<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> transmittersToAdd;
    protected Set<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> transmittersAdded;
    protected Set<Coord4D> possibleAcceptors;
    protected Map<Coord4D, EnumSet<EnumFacing>> acceptorDirections;
    protected Map<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>, EnumSet<EnumFacing>> changedAcceptors;
    protected Range4D packetRange;
    protected int capacity;
    protected double doubleCapacity;
    @Deprecated
    protected double meanCapacity;
    protected boolean needsUpdate;
    protected int updateDelay;
    protected boolean firstUpdate;
    protected World world;
    private Set<DelayQueue> updateQueue;
    
    public DynamicNetwork() {
        this.transmitters = new HashSet<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>>();
        this.transmittersToAdd = new HashSet<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>>();
        this.transmittersAdded = new HashSet<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>>();
        this.possibleAcceptors = new HashSet<Coord4D>();
        this.acceptorDirections = new HashMap<Coord4D, EnumSet<EnumFacing>>();
        this.changedAcceptors = new HashMap<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>, EnumSet<EnumFacing>>();
        this.packetRange = null;
        this.capacity = 0;
        this.doubleCapacity = 0.0;
        this.meanCapacity = 0.0;
        this.needsUpdate = false;
        this.updateDelay = 0;
        this.firstUpdate = true;
        this.world = null;
        this.updateQueue = new LinkedHashSet<DelayQueue>();
    }
    
    public void addNewTransmitters(final Collection<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> newTransmitters) {
        this.transmittersToAdd.addAll(newTransmitters);
    }
    
    public void commit() {
        if (!this.transmittersToAdd.isEmpty()) {
            for (final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter : this.transmittersToAdd) {
                if (transmitter.isValid()) {
                    if (this.world == null) {
                        this.world = transmitter.world();
                    }
                    for (final EnumFacing side : EnumFacing.field_82609_l) {
                        this.updateTransmitterOnSide(transmitter, side);
                    }
                    transmitter.setTransmitterNetwork((NETWORK)this);
                    this.absorbBuffer(transmitter);
                    this.transmitters.add(transmitter);
                }
            }
            this.updateCapacity();
            this.clampBuffer();
            this.queueClientUpdate(this.transmittersToAdd);
            this.transmittersToAdd.clear();
        }
        if (!this.changedAcceptors.isEmpty()) {
            for (final Map.Entry<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>, EnumSet<EnumFacing>> entry : this.changedAcceptors.entrySet()) {
                final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter2 = entry.getKey();
                if (transmitter2.isValid()) {
                    for (final EnumFacing side2 : entry.getValue()) {
                        this.updateTransmitterOnSide(transmitter2, side2);
                    }
                }
            }
            this.changedAcceptors.clear();
        }
    }
    
    public void updateTransmitterOnSide(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter, final EnumFacing side) {
        final ACCEPTOR acceptor = transmitter.getAcceptor(side);
        final Coord4D acceptorCoord = transmitter.coord().offset(side);
        final EnumSet<EnumFacing> directions = this.acceptorDirections.get(acceptorCoord);
        if (acceptor != null) {
            this.possibleAcceptors.add(acceptorCoord);
            if (directions != null) {
                directions.add(side.func_176734_d());
            }
            else {
                this.acceptorDirections.put(acceptorCoord, EnumSet.of(side.func_176734_d()));
            }
        }
        else if (directions != null) {
            directions.remove(side.func_176734_d());
            if (directions.isEmpty()) {
                this.possibleAcceptors.remove(acceptorCoord);
                this.acceptorDirections.remove(acceptorCoord);
            }
        }
        else {
            this.possibleAcceptors.remove(acceptorCoord);
            this.acceptorDirections.remove(acceptorCoord);
        }
    }
    
    @Nullable
    public BUFFER getBuffer() {
        return null;
    }
    
    public abstract void absorbBuffer(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> p0);
    
    public abstract void clampBuffer();
    
    public void invalidate() {
        IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter = null;
        this.transmitters.removeIf(transmitter -> !transmitter.isValid());
        this.clampBuffer();
        final Iterator<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> iterator = this.transmitters.iterator();
        while (iterator.hasNext()) {
            transmitter = iterator.next();
            transmitter.updateShare();
        }
        final Iterator<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> iterator2 = this.transmitters.iterator();
        while (iterator2.hasNext()) {
            transmitter = iterator2.next();
            this.invalidateTransmitter(transmitter);
        }
        this.transmitters.clear();
        this.deregister();
    }
    
    public void invalidateTransmitter(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter) {
        if (!this.world.field_72995_K && transmitter.isValid()) {
            transmitter.takeShare();
            transmitter.setTransmitterNetwork(null);
            TransmitterNetworkRegistry.registerOrphanTransmitter(transmitter);
        }
    }
    
    public void acceptorChanged(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter, final EnumFacing side) {
        final EnumSet<EnumFacing> directions = this.changedAcceptors.get(transmitter);
        if (directions != null) {
            directions.add(side);
        }
        else {
            this.changedAcceptors.put(transmitter, EnumSet.of(side));
        }
        TransmitterNetworkRegistry.registerChangedNetwork(this);
    }
    
    public void adoptTransmittersAndAcceptorsFrom(final NETWORK net) {
        for (final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter : net.transmitters) {
            transmitter.setTransmitterNetwork((NETWORK)this);
            this.transmitters.add(transmitter);
            this.transmittersAdded.add(transmitter);
        }
        this.transmittersToAdd.addAll(net.transmittersToAdd);
        this.possibleAcceptors.addAll(net.possibleAcceptors);
        for (final Map.Entry<Coord4D, EnumSet<EnumFacing>> entry : net.acceptorDirections.entrySet()) {
            final Coord4D coord = entry.getKey();
            if (this.acceptorDirections.containsKey(coord)) {
                this.acceptorDirections.get(coord).addAll(entry.getValue());
            }
            else {
                this.acceptorDirections.put(coord, entry.getValue());
            }
        }
    }
    
    public Range4D getPacketRange() {
        return (this.packetRange == null) ? this.genPacketRange() : this.packetRange;
    }
    
    protected Range4D genPacketRange() {
        if (this.getSize() == 0) {
            this.deregister();
            return null;
        }
        final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> initTransmitter = this.transmitters.iterator().next();
        final Coord4D initCoord = initTransmitter.coord();
        int minX = initCoord.x;
        int minY = initCoord.y;
        int minZ = initCoord.z;
        int maxX = initCoord.x;
        int maxY = initCoord.y;
        int maxZ = initCoord.z;
        for (final IGridTransmitter transmitter : this.transmitters) {
            final Coord4D coord = transmitter.coord();
            if (coord.x < minX) {
                minX = coord.x;
            }
            else if (coord.x > maxX) {
                maxX = coord.x;
            }
            if (coord.y < minY) {
                minY = coord.y;
            }
            else if (coord.y > maxY) {
                maxY = coord.y;
            }
            if (coord.z < minZ) {
                minZ = coord.z;
            }
            else {
                if (coord.x <= maxZ) {
                    continue;
                }
                maxZ = coord.z;
            }
        }
        return new Range4D(minX, minY, minZ, maxX, maxY, maxZ, initTransmitter.world().field_73011_w.getDimension());
    }
    
    public void register() {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            TransmitterNetworkRegistry.getInstance().registerNetwork(this);
        }
        else {
            MinecraftForge.EVENT_BUS.post((Event)new ClientTickUpdate(this, (byte)1));
        }
    }
    
    public void deregister() {
        this.transmitters.clear();
        this.transmittersToAdd.clear();
        this.transmittersAdded.clear();
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            TransmitterNetworkRegistry.getInstance().removeNetwork(this);
        }
        else {
            MinecraftForge.EVENT_BUS.post((Event)new ClientTickUpdate(this, (byte)0));
        }
    }
    
    public int getSize() {
        return this.transmitters.size();
    }
    
    public int getAcceptorSize() {
        return this.possibleAcceptors.size();
    }
    
    public synchronized void updateCapacity() {
        this.doubleCapacity = this.transmitters.stream().mapToDouble(IGridTransmitter::getCapacity).sum();
        this.capacity = ((this.doubleCapacity > 2.147483647E9) ? Integer.MAX_VALUE : ((int)this.doubleCapacity));
        this.updateMeanCapacity();
    }
    
    @Deprecated
    protected synchronized void updateMeanCapacity() {
        this.meanCapacity = ((this.transmitters.size() > 0) ? (this.doubleCapacity / this.transmitters.size()) : 0.0);
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public double getCapacityAsDouble() {
        return this.doubleCapacity;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public void tick() {
        this.onUpdate();
    }
    
    public void onUpdate() {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final Iterator<DelayQueue> i = this.updateQueue.iterator();
            try {
                while (i.hasNext()) {
                    final DelayQueue q = i.next();
                    if (q.delay > 0) {
                        final DelayQueue delayQueue = q;
                        --delayQueue.delay;
                    }
                    else {
                        this.transmittersAdded.addAll(this.transmitters);
                        this.updateDelay = 1;
                        i.remove();
                    }
                }
            }
            catch (final Exception ex) {}
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0) {
                    MinecraftForge.EVENT_BUS.post((Event)new TransmittersAddedEvent(this, this.firstUpdate, (Collection<IGridTransmitter>)this.transmittersAdded));
                    this.firstUpdate = false;
                    this.transmittersAdded.clear();
                    this.needsUpdate = true;
                }
            }
        }
    }
    
    @Override
    public boolean needsTicks() {
        return this.getSize() > 0;
    }
    
    @Override
    public void clientTick() {
    }
    
    public void queueClientUpdate(final Collection<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> newTransmitters) {
        this.transmittersAdded.addAll(newTransmitters);
        this.updateDelay = 5;
    }
    
    public void addUpdate(final EntityPlayer player) {
        this.updateQueue.add(new DelayQueue(player));
    }
    
    public boolean isCompatibleWith(final NETWORK other) {
        return true;
    }
    
    public boolean compatibleWithBuffer(final BUFFER buffer) {
        return true;
    }
    
    public Set<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> getTransmitters() {
        return this.transmitters;
    }
    
    public boolean addTransmitter(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter) {
        return this.transmitters.add(transmitter);
    }
    
    public boolean removeTransmitter(final IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> transmitter) {
        final boolean removed = this.transmitters.remove(transmitter);
        if (this.transmitters.isEmpty()) {
            this.deregister();
        }
        return removed;
    }
    
    public IGridTransmitter<ACCEPTOR, NETWORK, BUFFER> firstTransmitter() {
        return this.transmitters.iterator().next();
    }
    
    public int transmittersSize() {
        return this.transmitters.size();
    }
    
    public Set<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> getTransmittersToAdd() {
        return this.transmittersToAdd;
    }
    
    public Set<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>> getTransmittersAdded() {
        return this.transmittersAdded;
    }
    
    public Set<Coord4D> getPossibleAcceptors() {
        return this.possibleAcceptors;
    }
    
    public Map<Coord4D, EnumSet<EnumFacing>> getAcceptorDirections() {
        return this.acceptorDirections;
    }
    
    public Map<IGridTransmitter<ACCEPTOR, NETWORK, BUFFER>, EnumSet<EnumFacing>> getChangedAcceptors() {
        return this.changedAcceptors;
    }
    
    public static class TransmittersAddedEvent extends Event
    {
        public DynamicNetwork<?, ?, ?> network;
        public boolean newNetwork;
        public Collection<IGridTransmitter> newTransmitters;
        
        public TransmittersAddedEvent(final DynamicNetwork net, final boolean newNet, final Collection<IGridTransmitter> added) {
            this.network = net;
            this.newNetwork = newNet;
            this.newTransmitters = added;
        }
    }
    
    public static class ClientTickUpdate extends Event
    {
        public DynamicNetwork network;
        public byte operation;
        
        public ClientTickUpdate(final DynamicNetwork net, final byte b) {
            this.network = net;
            this.operation = b;
        }
    }
    
    public static class NetworkClientRequest extends Event
    {
        public TileEntity tileEntity;
        
        public NetworkClientRequest(final TileEntity tile) {
            this.tileEntity = tile;
        }
    }
    
    public static class DelayQueue
    {
        public EntityPlayer player;
        public int delay;
        
        public DelayQueue(final EntityPlayer p) {
            this.player = p;
            this.delay = 5;
        }
        
        @Override
        public int hashCode() {
            return this.player.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof DelayQueue && ((DelayQueue)o).player.equals((Object)this.player);
        }
    }
}
