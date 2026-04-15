// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import appeng.api.networking.IGridCache;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.storage.data.IItemList;
import appeng.api.networking.events.MENetworkEventSubscribe;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import appeng.api.storage.data.IAEItemStack;
import java.util.Iterator;
import appeng.api.networking.security.IActionSource;
import appeng.me.helpers.BaseActionSource;
import appeng.me.helpers.MachineSource;
import appeng.api.networking.security.IActionHost;
import appeng.api.storage.IMEMonitor;
import java.util.function.Function;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.networking.IGridStorage;
import appeng.api.networking.storage.IStackWatcherHost;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCellArrayUpdate;
import appeng.api.storage.ICellContainer;
import appeng.api.networking.IGridHost;
import appeng.api.AEApi;
import java.util.IdentityHashMap;
import com.google.common.collect.Multimap;
import com.google.common.collect.HashMultimap;
import appeng.me.storage.NetworkInventoryHandler;
import appeng.api.storage.IStorageChannel;
import java.util.Map;
import appeng.api.networking.storage.IStackWatcher;
import appeng.api.networking.IGridNode;
import java.util.HashMap;
import appeng.me.helpers.GenericInterestManager;
import appeng.me.storage.ItemWatcher;
import appeng.api.storage.data.IAEStack;
import com.google.common.collect.SetMultimap;
import appeng.api.storage.ICellProvider;
import java.util.HashSet;
import appeng.api.networking.IGrid;
import appeng.api.networking.storage.IStorageGrid;

public class GridStorageCache implements IStorageGrid
{
    private final IGrid myGrid;
    private final HashSet<ICellProvider> activeCellProviders;
    private final HashSet<ICellProvider> inactiveCellProviders;
    private final SetMultimap<IAEStack, ItemWatcher> interests;
    private final GenericInterestManager<ItemWatcher> interestManager;
    private final HashMap<IGridNode, IStackWatcher> watchers;
    private Map<IStorageChannel<? extends IAEStack>, NetworkInventoryHandler<?>> storageNetworks;
    private Map<IStorageChannel<? extends IAEStack>, NetworkMonitor<?>> storageMonitors;
    
    public GridStorageCache(final IGrid g) {
        this.activeCellProviders = new HashSet<ICellProvider>();
        this.inactiveCellProviders = new HashSet<ICellProvider>();
        this.interests = (SetMultimap<IAEStack, ItemWatcher>)HashMultimap.create();
        this.interestManager = new GenericInterestManager<ItemWatcher>((com.google.common.collect.Multimap<IAEStack, ItemWatcher>)this.interests);
        this.watchers = new HashMap<IGridNode, IStackWatcher>();
        this.myGrid = g;
        this.storageNetworks = new IdentityHashMap<IStorageChannel<? extends IAEStack>, NetworkInventoryHandler<?>>();
        this.storageMonitors = new IdentityHashMap<IStorageChannel<? extends IAEStack>, NetworkMonitor<?>>();
        AEApi.instance().storage().storageChannels().forEach(channel -> {
            final NetworkMonitor networkMonitor = this.storageMonitors.put(channel, new NetworkMonitor<Object>(this, channel));
        });
    }
    
    @Override
    public void onUpdateTick() {
        this.storageMonitors.forEach((channel, monitor) -> monitor.onTick());
    }
    
    @Override
    public void removeNode(final IGridNode node, final IGridHost machine) {
        if (machine instanceof ICellContainer) {
            final ICellContainer cc = (ICellContainer)machine;
            final CellChangeTracker tracker = new CellChangeTracker();
            this.removeCellProvider(cc, tracker);
            this.inactiveCellProviders.remove(cc);
            this.getGrid().postEvent(new MENetworkCellArrayUpdate());
            tracker.applyChanges();
        }
        if (machine instanceof IStackWatcherHost) {
            final IStackWatcher myWatcher = this.watchers.get(machine);
            if (myWatcher != null) {
                myWatcher.reset();
                this.watchers.remove(machine);
            }
        }
    }
    
    @Override
    public void addNode(final IGridNode node, final IGridHost machine) {
        if (machine instanceof ICellContainer) {
            final ICellContainer cc = (ICellContainer)machine;
            this.inactiveCellProviders.add(cc);
            this.getGrid().postEvent(new MENetworkCellArrayUpdate());
            if (node.isActive()) {
                final CellChangeTracker tracker = new CellChangeTracker();
                this.addCellProvider(cc, tracker);
                tracker.applyChanges();
            }
        }
        if (machine instanceof IStackWatcherHost) {
            final IStackWatcherHost swh = (IStackWatcherHost)machine;
            final ItemWatcher iw = new ItemWatcher(this, swh);
            this.watchers.put(node, iw);
            swh.updateWatcher(iw);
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
    
    public <T extends IAEStack<T>> IMEInventoryHandler<T> getInventoryHandler(final IStorageChannel<T> channel) {
        return (IMEInventoryHandler)this.storageNetworks.computeIfAbsent(channel, this::buildNetworkStorage);
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        return (IMEMonitor)this.storageMonitors.get(channel);
    }
    
    private CellChangeTracker addCellProvider(final ICellProvider cc, final CellChangeTracker tracker) {
        if (this.inactiveCellProviders.contains(cc)) {
            this.inactiveCellProviders.remove(cc);
            this.activeCellProviders.add(cc);
            final IActionSource actionSrc = (cc instanceof IActionHost) ? new MachineSource((IActionHost)cc) : new BaseActionSource();
            this.storageMonitors.forEach((channel, monitor) -> {
                cc.getCellArray(channel).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final IMEInventoryHandler<?> h = iterator.next();
                    tracker.postChanges(channel, 1, h, actionSrc);
                }
                return;
            });
        }
        return tracker;
    }
    
    private CellChangeTracker removeCellProvider(final ICellProvider cc, final CellChangeTracker tracker) {
        if (this.activeCellProviders.contains(cc)) {
            this.activeCellProviders.remove(cc);
            this.inactiveCellProviders.add(cc);
            final IActionSource actionSrc = (cc instanceof IActionHost) ? new MachineSource((IActionHost)cc) : new BaseActionSource();
            this.storageMonitors.forEach((channel, monitor) -> {
                cc.getCellArray(channel).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final IMEInventoryHandler<IAEItemStack> h = iterator.next();
                    tracker.postChanges(channel, -1, h, actionSrc);
                }
                return;
            });
        }
        return tracker;
    }
    
    @MENetworkEventSubscribe
    public void cellUpdate(final MENetworkCellArrayUpdate ev) {
        this.storageNetworks.clear();
        final List<ICellProvider> ll = new ArrayList<ICellProvider>();
        ll.addAll(this.inactiveCellProviders);
        ll.addAll(this.activeCellProviders);
        final CellChangeTracker tracker = new CellChangeTracker();
        for (final ICellProvider cc : ll) {
            boolean active = true;
            if (cc instanceof IActionHost) {
                final IGridNode node = ((IActionHost)cc).getActionableNode();
                active = (node != null && node.isActive());
            }
            if (active) {
                this.addCellProvider(cc, tracker);
            }
            else {
                this.removeCellProvider(cc, tracker);
            }
        }
        this.storageMonitors.forEach((channel, monitor) -> monitor.forceUpdate());
        tracker.applyChanges();
    }
    
    private <T extends IAEStack<T>, C extends IStorageChannel<T>> void postChangesToNetwork(final C chan, final int upOrDown, final IItemList<T> availableItems, final IActionSource src) {
        this.storageMonitors.get(chan).postChange(upOrDown > 0, availableItems, src);
    }
    
    private <T extends IAEStack<T>, C extends IStorageChannel<T>> NetworkInventoryHandler<T> buildNetworkStorage(final C chan) {
        final SecurityCache security = this.getGrid().getCache(ISecurityGrid.class);
        final NetworkInventoryHandler<T> storageNetwork = new NetworkInventoryHandler<T>(chan, security);
        for (final ICellProvider cc : this.activeCellProviders) {
            for (final IMEInventoryHandler<T> h : cc.getCellArray(chan)) {
                storageNetwork.addNewStorage(h);
            }
        }
        return storageNetwork;
    }
    
    @Override
    public void postAlterationOfStoredItems(final IStorageChannel<?> chan, final Iterable<? extends IAEStack<?>> input, final IActionSource src) {
        this.storageMonitors.get(chan).postChange(true, input, src);
    }
    
    @Override
    public void registerCellProvider(final ICellProvider provider) {
        this.inactiveCellProviders.add(provider);
        this.addCellProvider(provider, new CellChangeTracker()).applyChanges();
    }
    
    @Override
    public void unregisterCellProvider(final ICellProvider provider) {
        this.removeCellProvider(provider, new CellChangeTracker()).applyChanges();
        this.inactiveCellProviders.remove(provider);
    }
    
    public GenericInterestManager<ItemWatcher> getInterestManager() {
        return this.interestManager;
    }
    
    IGrid getGrid() {
        return this.myGrid;
    }
    
    private class CellChangeTrackerRecord<T extends IAEStack<T>>
    {
        final IStorageChannel<T> channel;
        final int up_or_down;
        final IItemList<T> list;
        final IActionSource src;
        
        public CellChangeTrackerRecord(final IStorageChannel<T> channel, final int i, final IMEInventoryHandler<T> h, final IActionSource actionSrc) {
            this.channel = channel;
            this.up_or_down = i;
            this.src = actionSrc;
            this.list = h.getAvailableItems(channel.createList());
        }
        
        public void applyChanges() {
            GridStorageCache.this.postChangesToNetwork(this.channel, this.up_or_down, (IItemList<IAEStack>)this.list, this.src);
        }
    }
    
    private class CellChangeTracker<T extends IAEStack<T>>
    {
        final List<CellChangeTrackerRecord<T>> data;
        
        private CellChangeTracker() {
            this.data = new ArrayList<CellChangeTrackerRecord<T>>();
        }
        
        public void postChanges(final IStorageChannel<T> channel, final int i, final IMEInventoryHandler<T> h, final IActionSource actionSrc) {
            this.data.add(new CellChangeTrackerRecord<T>(channel, i, h, actionSrc));
        }
        
        public void applyChanges() {
            for (final CellChangeTrackerRecord<T> rec : this.data) {
                rec.applyChanges();
            }
        }
    }
}
