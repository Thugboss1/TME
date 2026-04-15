// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import java.util.Collection;
import appeng.core.AELog;
import appeng.api.networking.IGridStorage;
import appeng.api.networking.GridFlags;
import appeng.api.networking.IGridHost;
import appeng.api.networking.IGridNode;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import java.util.Iterator;
import appeng.parts.p2p.PartP2PTunnelME;
import appeng.api.networking.ticking.ITickManager;
import appeng.api.networking.events.MENetworkBootingStatusChange;
import com.google.common.collect.LinkedHashMultimap;
import java.util.Random;
import com.google.common.collect.Multimap;
import java.util.HashMap;
import appeng.api.networking.IGrid;
import appeng.parts.p2p.PartP2PTunnel;
import appeng.me.cache.helpers.TunnelCollection;
import appeng.api.networking.IGridCache;

public class P2PCache implements IGridCache
{
    private static final TunnelCollection<PartP2PTunnel> NULL_COLLECTION;
    private final IGrid myGrid;
    private final HashMap<Short, PartP2PTunnel> inputs;
    private final Multimap<Short, PartP2PTunnel> outputs;
    private final Random frequencyGenerator;
    
    public P2PCache(final IGrid g) {
        this.inputs = new HashMap<Short, PartP2PTunnel>();
        this.outputs = (Multimap<Short, PartP2PTunnel>)LinkedHashMultimap.create();
        this.myGrid = g;
        this.frequencyGenerator = new Random(g.hashCode());
    }
    
    @MENetworkEventSubscribe
    public void bootComplete(final MENetworkBootingStatusChange bootStatus) {
        final ITickManager tm = this.myGrid.getCache(ITickManager.class);
        for (final PartP2PTunnel me : this.inputs.values()) {
            if (me instanceof PartP2PTunnelME) {
                tm.wakeDevice(me.getGridNode());
            }
        }
    }
    
    @MENetworkEventSubscribe
    public void bootComplete(final MENetworkPowerStatusChange power) {
        final ITickManager tm = this.myGrid.getCache(ITickManager.class);
        for (final PartP2PTunnel me : this.inputs.values()) {
            if (me instanceof PartP2PTunnelME) {
                tm.wakeDevice(me.getGridNode());
            }
        }
    }
    
    @Override
    public void onUpdateTick() {
    }
    
    @Override
    public void removeNode(final IGridNode node, final IGridHost machine) {
        if (machine instanceof PartP2PTunnel) {
            if (machine instanceof PartP2PTunnelME && !node.hasFlag(GridFlags.REQUIRE_CHANNEL)) {
                return;
            }
            final PartP2PTunnel t = (PartP2PTunnel)machine;
            if (t.isOutput()) {
                this.outputs.remove((Object)t.getFrequency(), (Object)t);
            }
            else {
                this.inputs.remove(t.getFrequency());
            }
            this.updateTunnel(t.getFrequency(), !t.isOutput(), false);
        }
    }
    
    @Override
    public void addNode(final IGridNode node, final IGridHost machine) {
        if (machine instanceof PartP2PTunnel) {
            if (machine instanceof PartP2PTunnelME && !node.hasFlag(GridFlags.REQUIRE_CHANNEL)) {
                return;
            }
            final PartP2PTunnel t = (PartP2PTunnel)machine;
            if (t.isOutput()) {
                this.outputs.put((Object)t.getFrequency(), (Object)t);
            }
            else {
                this.inputs.put(t.getFrequency(), t);
            }
            this.updateTunnel(t.getFrequency(), !t.isOutput(), false);
        }
    }
    
    @Override
    public void onSplit(final IGridStorage storageB) {
    }
    
    @Override
    public void onJoin(final IGridStorage storageB) {
    }
    
    @Override
    public void populateGridStorage(final IGridStorage storage) {
    }
    
    private void updateTunnel(final short freq, final boolean updateOutputs, final boolean configChange) {
        for (final PartP2PTunnel p : this.outputs.get((Object)freq)) {
            if (configChange) {
                p.onTunnelConfigChange();
            }
            p.onTunnelNetworkChange();
        }
        final PartP2PTunnel in = this.inputs.get(freq);
        if (in != null) {
            if (configChange) {
                in.onTunnelConfigChange();
            }
            in.onTunnelNetworkChange();
        }
    }
    
    public void updateFreq(final PartP2PTunnel t, final short newFrequency) {
        if (this.outputs.containsValue((Object)t)) {
            this.outputs.remove((Object)t.getFrequency(), (Object)t);
        }
        if (this.inputs.containsValue(t)) {
            this.inputs.remove(t.getFrequency());
        }
        t.setFrequency(newFrequency);
        if (t.isOutput()) {
            this.outputs.put((Object)t.getFrequency(), (Object)t);
        }
        else {
            this.inputs.put(t.getFrequency(), t);
        }
        this.updateTunnel(t.getFrequency(), t.isOutput(), true);
        this.updateTunnel(t.getFrequency(), !t.isOutput(), true);
    }
    
    public short newFrequency() {
        int cycles = 0;
        short newFrequency;
        do {
            newFrequency = (short)this.frequencyGenerator.nextInt(65536);
            ++cycles;
        } while (newFrequency == 0 || this.inputs.containsKey(newFrequency));
        if (cycles > 25) {
            AELog.debug("Generating a new P2P frequency '%1$d' took %2$d cycles", newFrequency, cycles);
        }
        return newFrequency;
    }
    
    public TunnelCollection<PartP2PTunnel> getOutputs(final short freq, final Class<? extends PartP2PTunnel> c) {
        final PartP2PTunnel in = this.inputs.get(freq);
        if (in == null) {
            return P2PCache.NULL_COLLECTION;
        }
        final TunnelCollection<PartP2PTunnel> out = this.inputs.get(freq).getCollection(this.outputs.get((Object)freq), c);
        if (out == null) {
            return P2PCache.NULL_COLLECTION;
        }
        return out;
    }
    
    public PartP2PTunnel getInput(final short freq) {
        return this.inputs.get(freq);
    }
    
    static {
        NULL_COLLECTION = new TunnelCollection<PartP2PTunnel>(null, null);
    }
}
