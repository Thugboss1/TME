// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import java.util.HashSet;
import appeng.api.networking.IMachineSet;
import appeng.util.ReadOnlyCollection;
import appeng.api.util.IReadOnlyCollection;
import appeng.core.worlddata.WorldData;
import java.util.Set;
import appeng.api.networking.IGridNode;
import java.util.Collection;
import appeng.api.networking.IGridStorage;
import java.util.Iterator;
import appeng.hooks.TickHandler;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkPostCacheConstruction;
import appeng.api.AEApi;
import java.util.HashMap;
import appeng.api.networking.IGridCache;
import appeng.api.networking.IGridHost;
import java.util.Map;
import appeng.api.networking.IGrid;

public class Grid implements IGrid
{
    private final NetworkEventBus eventBus;
    private final Map<Class<? extends IGridHost>, MachineSet> machines;
    private final Map<Class<? extends IGridCache>, GridCacheWrapper> caches;
    private GridNode pivot;
    private int priority;
    private GridStorage myStorage;
    
    public Grid(final GridNode center) {
        this.eventBus = new NetworkEventBus();
        this.machines = new HashMap<Class<? extends IGridHost>, MachineSet>();
        this.caches = new HashMap<Class<? extends IGridCache>, GridCacheWrapper>();
        this.pivot = center;
        final Map<Class<? extends IGridCache>, IGridCache> myCaches = AEApi.instance().registries().gridCache().createCacheInstance(this);
        for (final Map.Entry<Class<? extends IGridCache>, IGridCache> c : myCaches.entrySet()) {
            final Class<? extends IGridCache> key = c.getKey();
            final IGridCache value = c.getValue();
            final Class<? extends IGridCache> valueClass = value.getClass();
            this.eventBus.readClass(key, valueClass);
            this.caches.put(key, new GridCacheWrapper(value));
        }
        this.postEvent(new MENetworkPostCacheConstruction());
        TickHandler.INSTANCE.addNetwork(this);
        center.setGrid(this);
    }
    
    int getPriority() {
        return this.priority;
    }
    
    IGridStorage getMyStorage() {
        return this.myStorage;
    }
    
    Map<Class<? extends IGridCache>, GridCacheWrapper> getCaches() {
        return this.caches;
    }
    
    public Iterable<Class<? extends IGridHost>> getMachineClasses() {
        return this.machines.keySet();
    }
    
    int size() {
        int out = 0;
        for (final Collection<?> x : this.machines.values()) {
            out += x.size();
        }
        return out;
    }
    
    void remove(final GridNode gridNode) {
        for (final IGridCache c : this.caches.values()) {
            final IGridHost machine = gridNode.getMachine();
            c.removeNode(gridNode, machine);
        }
        final Class<? extends IGridHost> machineClass = gridNode.getMachineClass();
        final Set<IGridNode> nodes = this.machines.get(machineClass);
        if (nodes != null) {
            nodes.remove(gridNode);
        }
        gridNode.setGridStorage(null);
        if (this.pivot == gridNode) {
            final Iterator<IGridNode> n = this.getNodes().iterator();
            if (n.hasNext()) {
                this.pivot = n.next();
            }
            else {
                this.pivot = null;
                TickHandler.INSTANCE.removeNetwork(this);
                this.myStorage.remove();
            }
        }
    }
    
    void add(final GridNode gridNode) {
        final Class<? extends IGridHost> mClass = gridNode.getMachineClass();
        MachineSet nodes = this.machines.get(mClass);
        if (nodes == null) {
            nodes = new MachineSet(mClass);
            this.machines.put(mClass, nodes);
            this.eventBus.readClass(mClass, mClass);
        }
        if (gridNode.getGridStorage() != null) {
            final GridStorage gs = gridNode.getGridStorage();
            final IGrid grid = gs.getGrid();
            if (grid == null) {
                (this.myStorage = gs).setGrid(this);
                for (final IGridCache gc : this.caches.values()) {
                    gc.onJoin(this.myStorage);
                }
            }
            else if (grid != this) {
                if (this.myStorage == null) {
                    (this.myStorage = WorldData.instance().storageData().getNewGridStorage()).setGrid(this);
                }
                final IGridStorage tmp = new GridStorage();
                if (!gs.hasDivided(this.myStorage)) {
                    gs.addDivided(this.myStorage);
                    for (final IGridCache gc2 : ((Grid)grid).caches.values()) {
                        gc2.onSplit(tmp);
                    }
                    for (final IGridCache gc2 : this.caches.values()) {
                        gc2.onJoin(tmp);
                    }
                }
            }
        }
        else if (this.myStorage == null) {
            (this.myStorage = WorldData.instance().storageData().getNewGridStorage()).setGrid(this);
        }
        gridNode.setGridStorage(this.myStorage);
        ((HashSet<GridNode>)nodes).add(gridNode);
        for (final IGridCache cache : this.caches.values()) {
            final IGridHost machine = gridNode.getMachine();
            cache.addNode(gridNode, machine);
        }
        gridNode.getGridProxy().gridChanged();
    }
    
    @Override
    public <C extends IGridCache> C getCache(final Class<? extends IGridCache> iface) {
        return (C)this.caches.get(iface).getCache();
    }
    
    @Override
    public MENetworkEvent postEvent(final MENetworkEvent ev) {
        return this.eventBus.postEvent(this, ev);
    }
    
    @Override
    public MENetworkEvent postEventTo(final IGridNode node, final MENetworkEvent ev) {
        return this.eventBus.postEventTo(this, (GridNode)node, ev);
    }
    
    @Override
    public IReadOnlyCollection<Class<? extends IGridHost>> getMachinesClasses() {
        final Set<Class<? extends IGridHost>> machineKeys = this.machines.keySet();
        return new ReadOnlyCollection<Class<? extends IGridHost>>(machineKeys);
    }
    
    @Override
    public IMachineSet getMachines(final Class<? extends IGridHost> c) {
        final MachineSet s = this.machines.get(c);
        if (s == null) {
            return new MachineSet(c);
        }
        return s;
    }
    
    @Override
    public IReadOnlyCollection<IGridNode> getNodes() {
        return new GridNodeCollection(this.machines);
    }
    
    @Override
    public boolean isEmpty() {
        return this.pivot == null;
    }
    
    @Override
    public IGridNode getPivot() {
        return this.pivot;
    }
    
    void setPivot(final GridNode pivot) {
        this.pivot = pivot;
    }
    
    public void update() {
        for (final IGridCache gc : this.caches.values()) {
            if (this.pivot != null) {
                gc.onUpdateTick();
            }
        }
    }
    
    void saveState() {
        for (final IGridCache c : this.caches.values()) {
            c.populateGridStorage(this.myStorage);
        }
    }
    
    public void setImportantFlag(final int i, final boolean publicHasPower) {
        final int flag = 1 << i;
        this.priority = ((this.priority & ~flag) | (publicHasPower ? flag : 0));
    }
}
