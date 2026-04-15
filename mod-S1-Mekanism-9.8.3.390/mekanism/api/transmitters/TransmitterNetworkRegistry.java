// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.transmitters;

import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import java.util.Deque;
import org.apache.logging.log4j.LogManager;
import java.util.Collection;
import mekanism.api.MekanismAPI;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.HashMap;
import java.util.HashSet;
import mekanism.api.Coord4D;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.Logger;

public class TransmitterNetworkRegistry
{
    private static TransmitterNetworkRegistry INSTANCE;
    private static boolean loaderRegistered;
    private static Logger logger;
    private Set<DynamicNetwork> networks;
    private Set<DynamicNetwork> networksToChange;
    private Set<IGridTransmitter> invalidTransmitters;
    private Map<Coord4D, IGridTransmitter> orphanTransmitters;
    private Map<Coord4D, IGridTransmitter> newOrphanTransmitters;
    
    public TransmitterNetworkRegistry() {
        this.networks = new HashSet<DynamicNetwork>();
        this.networksToChange = new HashSet<DynamicNetwork>();
        this.invalidTransmitters = new HashSet<IGridTransmitter>();
        this.orphanTransmitters = new HashMap<Coord4D, IGridTransmitter>();
        this.newOrphanTransmitters = new HashMap<Coord4D, IGridTransmitter>();
    }
    
    public static void initiate() {
        if (!TransmitterNetworkRegistry.loaderRegistered) {
            TransmitterNetworkRegistry.loaderRegistered = true;
            MinecraftForge.EVENT_BUS.register((Object)TransmitterNetworkRegistry.INSTANCE);
        }
    }
    
    public static void reset() {
        getInstance().networks.clear();
        getInstance().networksToChange.clear();
        getInstance().invalidTransmitters.clear();
        getInstance().orphanTransmitters.clear();
        getInstance().newOrphanTransmitters.clear();
    }
    
    public static void invalidateTransmitter(final IGridTransmitter transmitter) {
        getInstance().invalidTransmitters.add(transmitter);
    }
    
    public static void registerOrphanTransmitter(final IGridTransmitter transmitter) {
        final Coord4D coord = transmitter.coord();
        final IGridTransmitter previous = getInstance().newOrphanTransmitters.put(coord, transmitter);
        if (previous != null && previous != transmitter) {
            TransmitterNetworkRegistry.logger.error("Different orphan transmitter was already registered at location! {}", (Object)coord.toString());
        }
    }
    
    public static void registerChangedNetwork(final DynamicNetwork network) {
        getInstance().networksToChange.add(network);
    }
    
    public static TransmitterNetworkRegistry getInstance() {
        return TransmitterNetworkRegistry.INSTANCE;
    }
    
    public void registerNetwork(final DynamicNetwork network) {
        this.networks.add(network);
    }
    
    public void removeNetwork(final DynamicNetwork network) {
        this.networks.remove(network);
        this.networksToChange.remove(network);
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.side == Side.SERVER) {
            this.tickEnd();
        }
    }
    
    public void tickEnd() {
        this.removeInvalidTransmitters();
        this.assignOrphans();
        this.commitChanges();
        for (final DynamicNetwork net : this.networks) {
            net.tick();
        }
    }
    
    public void removeInvalidTransmitters() {
        if (MekanismAPI.debug && !this.invalidTransmitters.isEmpty()) {
            TransmitterNetworkRegistry.logger.info("Dealing with " + this.invalidTransmitters.size() + " invalid Transmitters");
        }
        for (final IGridTransmitter invalid : this.invalidTransmitters) {
            if (!invalid.isOrphan() || !invalid.isValid()) {
                final DynamicNetwork n = invalid.getTransmitterNetwork();
                if (n == null) {
                    continue;
                }
                n.invalidate();
            }
        }
        this.invalidTransmitters.clear();
    }
    
    public void assignOrphans() {
        this.orphanTransmitters = new HashMap<Coord4D, IGridTransmitter>(this.newOrphanTransmitters);
        this.newOrphanTransmitters.clear();
        if (MekanismAPI.debug && !this.orphanTransmitters.isEmpty()) {
            TransmitterNetworkRegistry.logger.info("Dealing with " + this.orphanTransmitters.size() + " orphan Transmitters");
        }
        for (final IGridTransmitter orphanTransmitter : new HashMap(this.orphanTransmitters).values()) {
            final DynamicNetwork network = this.getNetworkFromOrphan((IGridTransmitter<Object, DynamicNetwork, Object>)orphanTransmitter);
            if (network != null) {
                this.networksToChange.add(network);
                network.register();
            }
        }
        this.orphanTransmitters.clear();
    }
    
    public <A, N extends DynamicNetwork<A, N, BUFFER>, BUFFER> DynamicNetwork<A, N, BUFFER> getNetworkFromOrphan(final IGridTransmitter<A, N, BUFFER> startOrphan) {
        if (startOrphan.isValid() && startOrphan.isOrphan()) {
            final OrphanPathFinder<A, N, BUFFER> finder = new OrphanPathFinder<A, N, BUFFER>(startOrphan);
            finder.start();
            N network = null;
            switch (finder.networksFound.size()) {
                case 0: {
                    if (MekanismAPI.debug) {
                        TransmitterNetworkRegistry.logger.info("No networks found. Creating new network for " + finder.connectedTransmitters.size() + " transmitters");
                    }
                    network = startOrphan.createEmptyNetwork();
                    break;
                }
                case 1: {
                    if (MekanismAPI.debug) {
                        TransmitterNetworkRegistry.logger.info("Adding " + finder.connectedTransmitters.size() + " transmitters to single found network");
                    }
                    network = finder.networksFound.iterator().next();
                    break;
                }
                default: {
                    if (MekanismAPI.debug) {
                        TransmitterNetworkRegistry.logger.info("Merging " + finder.networksFound.size() + " networks with " + finder.connectedTransmitters.size() + " new transmitters");
                    }
                    network = startOrphan.mergeNetworks(finder.networksFound);
                    break;
                }
            }
            network.addNewTransmitters(finder.connectedTransmitters);
            if (finder.someNetworksFailed) {
                startOrphan.connectionFailed();
            }
            return network;
        }
        return null;
    }
    
    public void commitChanges() {
        for (final DynamicNetwork network : this.networksToChange) {
            network.commit();
        }
        this.networksToChange.clear();
    }
    
    @Override
    public String toString() {
        return "Network Registry:\n" + this.networks;
    }
    
    public String[] toStrings() {
        final String[] strings = new String[this.networks.size()];
        int i = 0;
        for (final DynamicNetwork network : this.networks) {
            strings[i++] = network.toString();
        }
        return strings;
    }
    
    static {
        TransmitterNetworkRegistry.INSTANCE = new TransmitterNetworkRegistry();
        TransmitterNetworkRegistry.loaderRegistered = false;
        TransmitterNetworkRegistry.logger = LogManager.getLogger("MekanismTransmitters");
    }
    
    public class OrphanPathFinder<A, N extends DynamicNetwork<A, N, BUFFER>, BUFFER>
    {
        public IGridTransmitter<A, N, BUFFER> startPoint;
        public HashSet<Coord4D> iterated;
        public HashSet<IGridTransmitter<A, N, BUFFER>> connectedTransmitters;
        public HashSet<N> networksFound;
        private Deque<Coord4D> queue;
        public boolean someNetworksFailed;
        
        public OrphanPathFinder(final IGridTransmitter<A, N, BUFFER> start) {
            this.iterated = new HashSet<Coord4D>();
            this.connectedTransmitters = new HashSet<IGridTransmitter<A, N, BUFFER>>();
            this.networksFound = new HashSet<N>();
            this.queue = new LinkedList<Coord4D>();
            this.startPoint = start;
        }
        
        public void start() {
            if (this.queue.peek() != null) {
                TransmitterNetworkRegistry.logger.error("OrphanPathFinder queue was not empty?!");
                this.queue.clear();
            }
            this.queue.push(this.startPoint.coord());
            while (this.queue.peek() != null) {
                this.iterate(this.queue.removeFirst());
            }
        }
        
        public void iterate(final Coord4D from) {
            if (this.iterated.contains(from)) {
                return;
            }
            this.iterated.add(from);
            if (TransmitterNetworkRegistry.this.orphanTransmitters.containsKey(from)) {
                final IGridTransmitter<A, N, BUFFER> transmitter = TransmitterNetworkRegistry.this.orphanTransmitters.get(from);
                if (transmitter.isValid() && transmitter.isOrphan() && (this.connectedTransmitters.isEmpty() || this.connectedTransmitters.stream().anyMatch(existing -> existing.isCompatibleWith(transmitter)))) {
                    this.connectedTransmitters.add(transmitter);
                    transmitter.setOrphan(false);
                    for (final EnumFacing direction : EnumFacing.field_82609_l) {
                        if (!direction.func_176740_k().func_176722_c() || transmitter.world().func_175667_e(from.getPos().func_177972_a(direction))) {
                            final Coord4D directionCoord = transmitter.getAdjacentConnectableTransmitterCoord(direction);
                            if (directionCoord != null && !this.iterated.contains(directionCoord)) {
                                this.queue.addLast(directionCoord);
                            }
                        }
                    }
                }
            }
            else {
                this.addNetworkToIterated(from);
            }
        }
        
        public void addNetworkToIterated(final Coord4D from) {
            final N net = this.startPoint.getExternalNetwork(from);
            if (net != null && ((DynamicNetwork<ACCEPTOR, NETWORK, BUFFER>)net).compatibleWithBuffer(this.startPoint.getBuffer())) {
                if (this.networksFound.isEmpty() || ((DynamicNetwork<ACCEPTOR, N, BUFFER>)this.networksFound.iterator().next()).isCompatibleWith(net)) {
                    this.networksFound.add(net);
                }
                else {
                    this.someNetworksFailed = true;
                }
            }
        }
    }
}
