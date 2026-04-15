// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import appeng.api.networking.IGridStorage;
import appeng.api.networking.energy.IEnergyWatcherHost;
import appeng.api.networking.IGridHost;
import java.util.Collection;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.me.Grid;
import java.util.Queue;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Iterator;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.me.energy.EnergyWatcher;
import appeng.api.config.AccessRestriction;
import appeng.api.networking.events.MENetworkPowerStorage;
import appeng.api.networking.IGridBlock;
import appeng.me.GridNode;
import appeng.api.networking.events.MENetworkPowerIdleChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.IGridCache;
import appeng.api.networking.pathing.IPathingGrid;
import appeng.api.networking.events.MENetworkPostCacheConstruction;
import com.google.common.collect.HashMultiset;
import java.util.LinkedHashSet;
import com.google.common.collect.Sets;
import appeng.api.networking.energy.IEnergyWatcher;
import appeng.api.networking.IGridNode;
import java.util.HashMap;
import appeng.api.networking.IGrid;
import com.google.common.collect.Multiset;
import appeng.api.networking.energy.IAEPowerStorage;
import java.util.Set;
import appeng.me.energy.EnergyThreshold;
import java.util.NavigableSet;
import appeng.api.networking.energy.IEnergyGridProvider;
import java.util.Comparator;
import appeng.api.networking.energy.IEnergyGrid;

public class EnergyGridCache implements IEnergyGrid
{
    private static final double MAX_BUFFER_STORAGE = 200.0;
    private static final Comparator<IEnergyGridProvider> COMPARATOR_HIGHEST_AMOUNT_STORED_FIRST;
    private static final Comparator<IEnergyGridProvider> COMPARATOR_LOWEST_PERCENTAGE_FIRST;
    private final NavigableSet<EnergyThreshold> interests;
    private final double averageLength = 40.0;
    private final Set<IAEPowerStorage> providers;
    private final Set<IAEPowerStorage> requesters;
    private final Multiset<IEnergyGridProvider> energyGridProviders;
    private final IGrid myGrid;
    private final HashMap<IGridNode, IEnergyWatcher> watchers;
    private int availableTicksSinceUpdate;
    private double globalAvailablePower;
    private double globalMaxPower;
    private double drainPerTick;
    private double avgDrainPerTick;
    private double avgInjectionPerTick;
    private double tickDrainPerTick;
    private double tickInjectionPerTick;
    private boolean publicHasPower;
    private boolean hasPower;
    private long ticksSinceHasPowerChange;
    private PathGridCache pgc;
    private double lastStoredPower;
    private final GridPowerStorage localStorage;
    
    public EnergyGridCache(final IGrid g) {
        this.interests = Sets.newTreeSet();
        this.providers = new LinkedHashSet<IAEPowerStorage>();
        this.requesters = new LinkedHashSet<IAEPowerStorage>();
        this.energyGridProviders = (Multiset<IEnergyGridProvider>)HashMultiset.create();
        this.watchers = new HashMap<IGridNode, IEnergyWatcher>();
        this.availableTicksSinceUpdate = 0;
        this.globalAvailablePower = 0.0;
        this.globalMaxPower = 200.0;
        this.drainPerTick = 0.0;
        this.avgDrainPerTick = 0.0;
        this.avgInjectionPerTick = 0.0;
        this.tickDrainPerTick = 0.0;
        this.tickInjectionPerTick = 0.0;
        this.publicHasPower = false;
        this.hasPower = true;
        this.ticksSinceHasPowerChange = 900L;
        this.lastStoredPower = -1.0;
        this.localStorage = new GridPowerStorage();
        this.myGrid = g;
        this.requesters.add(this.localStorage);
        this.providers.add(this.localStorage);
    }
    
    @MENetworkEventSubscribe
    public void postInit(final MENetworkPostCacheConstruction pcc) {
        this.pgc = this.myGrid.getCache(IPathingGrid.class);
    }
    
    @MENetworkEventSubscribe
    public void nodeIdlePowerChangeHandler(final MENetworkPowerIdleChange ev) {
        final GridNode node = (GridNode)ev.node;
        final IGridBlock gb = node.getGridBlock();
        final double newDraw = gb.getIdlePowerUsage();
        final double diffDraw = newDraw - node.getPreviousDraw();
        node.setPreviousDraw(newDraw);
        this.drainPerTick += diffDraw;
    }
    
    @MENetworkEventSubscribe
    public void storagePowerChangeHandler(final MENetworkPowerStorage ev) {
        if (ev.storage.isAEPublicPowerStorage()) {
            switch (ev.type) {
                case PROVIDE_POWER: {
                    if (ev.storage.getPowerFlow() != AccessRestriction.WRITE) {
                        this.providers.add(ev.storage);
                        break;
                    }
                    break;
                }
                case REQUEST_POWER: {
                    if (ev.storage.getPowerFlow() != AccessRestriction.READ) {
                        this.requesters.add(ev.storage);
                        break;
                    }
                    break;
                }
            }
        }
        else {
            new RuntimeException("Attempt to ask the IEnergyGrid to charge a non public energy store.").printStackTrace();
        }
    }
    
    @Override
    public void onUpdateTick() {
        if (!this.interests.isEmpty()) {
            final double oldPower = this.lastStoredPower;
            this.lastStoredPower = this.getStoredPower();
            final EnergyThreshold low = new EnergyThreshold(Math.min(oldPower, this.lastStoredPower), Integer.MIN_VALUE);
            final EnergyThreshold high = new EnergyThreshold(Math.max(oldPower, this.lastStoredPower), Integer.MAX_VALUE);
            for (final EnergyThreshold th : this.interests.subSet(low, true, high, true)) {
                ((EnergyWatcher)th.getEnergyWatcher()).post(this);
            }
        }
        final double avgDrainPerTick = this.avgDrainPerTick;
        this.getClass();
        final double n = 40.0 - 1.0;
        this.getClass();
        this.avgDrainPerTick = avgDrainPerTick * (n / 40.0);
        final double avgInjectionPerTick = this.avgInjectionPerTick;
        this.getClass();
        final double n2 = 40.0 - 1.0;
        this.getClass();
        this.avgInjectionPerTick = avgInjectionPerTick * (n2 / 40.0);
        final double avgDrainPerTick2 = this.avgDrainPerTick;
        final double tickDrainPerTick = this.tickDrainPerTick;
        this.getClass();
        this.avgDrainPerTick = avgDrainPerTick2 + tickDrainPerTick / 40.0;
        final double avgInjectionPerTick2 = this.avgInjectionPerTick;
        final double tickInjectionPerTick = this.tickInjectionPerTick;
        this.getClass();
        this.avgInjectionPerTick = avgInjectionPerTick2 + tickInjectionPerTick / 40.0;
        this.tickDrainPerTick = 0.0;
        this.tickInjectionPerTick = 0.0;
        boolean currentlyHasPower = false;
        if (this.drainPerTick > 1.0E-4) {
            final double drained = this.extractAEPower(this.getIdlePowerUsage(), Actionable.MODULATE, PowerMultiplier.CONFIG);
            currentlyHasPower = (drained >= this.drainPerTick - 0.001);
        }
        else {
            currentlyHasPower = (this.extractAEPower(0.1, Actionable.SIMULATE, PowerMultiplier.CONFIG) > 0.0);
        }
        if (currentlyHasPower == this.hasPower) {
            ++this.ticksSinceHasPowerChange;
        }
        else {
            this.ticksSinceHasPowerChange = 0L;
        }
        this.hasPower = currentlyHasPower;
        if (this.hasPower && this.ticksSinceHasPowerChange > 30L) {
            this.publicPowerState(true, this.myGrid);
        }
        else if (!this.hasPower) {
            this.publicPowerState(false, this.myGrid);
        }
        ++this.availableTicksSinceUpdate;
    }
    
    @Override
    public double extractAEPower(final double amt, final Actionable mode, final PowerMultiplier pm) {
        final double toExtract = pm.multiply(amt);
        final Queue<IEnergyGridProvider> toVisit = new PriorityQueue<IEnergyGridProvider>(EnergyGridCache.COMPARATOR_HIGHEST_AMOUNT_STORED_FIRST);
        final Set<IEnergyGridProvider> visited = new HashSet<IEnergyGridProvider>();
        double extracted = 0.0;
        toVisit.add(this);
        while (!toVisit.isEmpty() && extracted < toExtract) {
            final IEnergyGridProvider next = toVisit.poll();
            visited.add(next);
            extracted += next.extractProviderPower(toExtract - extracted, mode);
            for (final IEnergyGridProvider iEnergyGridProvider : next.providers()) {
                if (!visited.contains(iEnergyGridProvider)) {
                    toVisit.add(iEnergyGridProvider);
                }
            }
        }
        return pm.divide(extracted);
    }
    
    @Override
    public double getIdlePowerUsage() {
        return this.drainPerTick + this.pgc.getChannelPowerUsage();
    }
    
    private void publicPowerState(final boolean newState, final IGrid grid) {
        if (this.publicHasPower == newState) {
            return;
        }
        this.publicHasPower = newState;
        ((Grid)this.myGrid).setImportantFlag(0, this.publicHasPower);
        grid.postEvent(new MENetworkPowerStatusChange());
    }
    
    private void refreshPower() {
        this.availableTicksSinceUpdate = 0;
        this.globalAvailablePower = 0.0;
        for (final IAEPowerStorage p : this.providers) {
            this.globalAvailablePower += p.getAECurrentPower();
        }
    }
    
    @Override
    public Collection<IEnergyGridProvider> providers() {
        return (Collection<IEnergyGridProvider>)this.energyGridProviders;
    }
    
    @Override
    public double extractProviderPower(final double amt, final Actionable mode) {
        double extractedPower = 0.0;
        final Iterator<IAEPowerStorage> it = this.providers.iterator();
        while (extractedPower < amt && it.hasNext()) {
            final IAEPowerStorage node = it.next();
            final double req = amt - extractedPower;
            final double newPower = node.extractAEPower(req, mode, PowerMultiplier.ONE);
            extractedPower += newPower;
            if (newPower < req && mode == Actionable.MODULATE) {
                it.remove();
            }
        }
        final double result = Math.min(extractedPower, amt);
        if (mode == Actionable.MODULATE) {
            if (extractedPower > amt) {
                this.localStorage.addCurrentAEPower(extractedPower - amt);
            }
            this.globalAvailablePower -= result;
            this.tickDrainPerTick += result;
        }
        return result;
    }
    
    @Override
    public double injectProviderPower(double amt, final Actionable mode) {
        final double originalAmount = amt;
        final Iterator<IAEPowerStorage> it = this.requesters.iterator();
        while (amt > 0.0 && it.hasNext()) {
            final IAEPowerStorage node = it.next();
            amt = node.injectAEPower(amt, mode);
            if (amt > 0.0 && mode == Actionable.MODULATE) {
                it.remove();
            }
        }
        final double overflow = Math.max(0.0, amt);
        if (mode == Actionable.MODULATE) {
            this.tickInjectionPerTick += originalAmount - overflow;
        }
        return overflow;
    }
    
    @Override
    public double getProviderEnergyDemand(final double maxRequired) {
        double required = 0.0;
        IAEPowerStorage node;
        for (Iterator<IAEPowerStorage> it = this.requesters.iterator(); required < maxRequired && it.hasNext(); required += Math.max(0.0, node.getAEMaxPower() - node.getAECurrentPower())) {
            node = it.next();
            if (node.getPowerFlow() != AccessRestriction.READ) {}
        }
        return required;
    }
    
    @Override
    public double getAvgPowerUsage() {
        return this.avgDrainPerTick;
    }
    
    @Override
    public double getAvgPowerInjection() {
        return this.avgInjectionPerTick;
    }
    
    @Override
    public boolean isNetworkPowered() {
        return this.publicHasPower;
    }
    
    @Override
    public double injectPower(final double amt, final Actionable mode) {
        final Queue<IEnergyGridProvider> toVisit = new PriorityQueue<IEnergyGridProvider>(EnergyGridCache.COMPARATOR_LOWEST_PERCENTAGE_FIRST);
        final Set<IEnergyGridProvider> visited = new HashSet<IEnergyGridProvider>();
        toVisit.add(this);
        double leftover = amt;
        while (!toVisit.isEmpty() && leftover > 0.0) {
            final IEnergyGridProvider next = toVisit.poll();
            visited.add(next);
            leftover = next.injectProviderPower(leftover, mode);
            for (final IEnergyGridProvider iEnergyGridProvider : next.providers()) {
                if (!visited.contains(iEnergyGridProvider)) {
                    toVisit.add(iEnergyGridProvider);
                }
            }
        }
        return leftover;
    }
    
    @Override
    public double getStoredPower() {
        if (this.availableTicksSinceUpdate > 90) {
            this.refreshPower();
        }
        return Math.max(0.0, this.globalAvailablePower);
    }
    
    @Override
    public double getMaxStoredPower() {
        return this.globalMaxPower;
    }
    
    @Override
    public double getEnergyDemand(final double maxRequired) {
        final Queue<IEnergyGridProvider> toVisit = new PriorityQueue<IEnergyGridProvider>(EnergyGridCache.COMPARATOR_LOWEST_PERCENTAGE_FIRST);
        final Set<IEnergyGridProvider> visited = new HashSet<IEnergyGridProvider>();
        toVisit.add(this);
        double required = 0.0;
        while (!toVisit.isEmpty() && required < maxRequired) {
            final IEnergyGridProvider next = toVisit.poll();
            visited.add(next);
            required += next.getProviderEnergyDemand(maxRequired - required);
            for (final IEnergyGridProvider iEnergyGridProvider : next.providers()) {
                if (!visited.contains(iEnergyGridProvider)) {
                    toVisit.add(iEnergyGridProvider);
                }
            }
        }
        return required;
    }
    
    @Override
    public double getProviderStoredEnergy() {
        return this.getStoredPower();
    }
    
    @Override
    public double getProviderMaxEnergy() {
        return this.getMaxStoredPower();
    }
    
    @Override
    public void removeNode(final IGridNode node, final IGridHost machine) {
        if (machine instanceof IEnergyGridProvider) {
            this.energyGridProviders.remove((Object)machine);
        }
        final GridNode gridNode = (GridNode)node;
        this.drainPerTick -= gridNode.getPreviousDraw();
        if (machine instanceof IAEPowerStorage) {
            final IAEPowerStorage ps = (IAEPowerStorage)machine;
            if (ps.isAEPublicPowerStorage()) {
                if (ps.getPowerFlow() != AccessRestriction.WRITE) {
                    this.globalMaxPower -= ps.getAEMaxPower();
                    this.globalAvailablePower -= ps.getAECurrentPower();
                }
                this.providers.remove(ps);
                this.requesters.remove(ps);
            }
        }
        if (machine instanceof IEnergyWatcherHost) {
            final IEnergyWatcher watcher = this.watchers.get(node);
            if (watcher != null) {
                watcher.reset();
                this.watchers.remove(node);
            }
        }
    }
    
    @Override
    public void addNode(final IGridNode node, final IGridHost machine) {
        if (machine instanceof IEnergyGridProvider) {
            this.energyGridProviders.add((Object)machine);
        }
        final GridNode gridNode = (GridNode)node;
        final IGridBlock gb = gridNode.getGridBlock();
        gridNode.setPreviousDraw(gb.getIdlePowerUsage());
        this.drainPerTick += gridNode.getPreviousDraw();
        if (machine instanceof IAEPowerStorage) {
            final IAEPowerStorage ps = (IAEPowerStorage)machine;
            if (ps.isAEPublicPowerStorage()) {
                final double max = ps.getAEMaxPower();
                final double current = ps.getAECurrentPower();
                if (ps.getPowerFlow() != AccessRestriction.WRITE) {
                    this.globalMaxPower += ps.getAEMaxPower();
                }
                if (current > 0.0 && ps.getPowerFlow() != AccessRestriction.WRITE) {
                    this.globalAvailablePower += current;
                    this.providers.add(ps);
                }
                if (current < max && ps.getPowerFlow() != AccessRestriction.READ) {
                    this.requesters.add(ps);
                }
            }
        }
        if (machine instanceof IEnergyWatcherHost) {
            final IEnergyWatcherHost swh = (IEnergyWatcherHost)machine;
            final EnergyWatcher iw = new EnergyWatcher(this, swh);
            this.watchers.put(node, iw);
            swh.updateWatcher(iw);
        }
        this.myGrid.postEventTo(node, new MENetworkPowerStatusChange());
    }
    
    @Override
    public void onSplit(final IGridStorage storageB) {
        final double newBuffer = this.localStorage.getAECurrentPower() / 2.0;
        this.localStorage.removeCurrentAEPower(newBuffer);
        storageB.dataObject().func_74780_a("buffer", newBuffer);
    }
    
    @Override
    public void onJoin(final IGridStorage storageB) {
        this.localStorage.addCurrentAEPower(storageB.dataObject().func_74769_h("buffer"));
    }
    
    @Override
    public void populateGridStorage(final IGridStorage storage) {
        storage.dataObject().func_74780_a("buffer", this.localStorage.getAECurrentPower());
    }
    
    public boolean registerEnergyInterest(final EnergyThreshold threshold) {
        return this.interests.add(threshold);
    }
    
    public boolean unregisterEnergyInterest(final EnergyThreshold threshold) {
        return this.interests.remove(threshold);
    }
    
    static {
        COMPARATOR_HIGHEST_AMOUNT_STORED_FIRST = ((o1, o2) -> Double.compare(o2.getProviderStoredEnergy(), o1.getProviderStoredEnergy()));
        COMPARATOR_LOWEST_PERCENTAGE_FIRST = ((o1, o2) -> {
            final double percent1 = (o1.getProviderStoredEnergy() + 1.0) / (o1.getProviderMaxEnergy() + 1.0);
            final double percent2 = (o2.getProviderStoredEnergy() + 1.0) / (o2.getProviderMaxEnergy() + 1.0);
            return Double.compare(percent1, percent2);
        });
    }
    
    private class GridPowerStorage implements IAEPowerStorage
    {
        private double stored;
        
        private GridPowerStorage() {
            this.stored = 0.0;
        }
        
        @Override
        public double extractAEPower(final double amt, final Actionable mode, final PowerMultiplier usePowerMultiplier) {
            final double extracted = Math.min(amt, this.stored);
            if (mode == Actionable.MODULATE) {
                this.removeCurrentAEPower(extracted);
            }
            return extracted;
        }
        
        @Override
        public boolean isAEPublicPowerStorage() {
            return true;
        }
        
        @Override
        public double injectAEPower(final double amt, final Actionable mode) {
            final double toStore = Math.min(amt, 200.0 - this.stored);
            if (mode == Actionable.MODULATE) {
                this.addCurrentAEPower(toStore);
            }
            return amt - toStore;
        }
        
        @Override
        public AccessRestriction getPowerFlow() {
            return AccessRestriction.READ_WRITE;
        }
        
        @Override
        public double getAEMaxPower() {
            return 200.0;
        }
        
        @Override
        public double getAECurrentPower() {
            return this.stored;
        }
        
        private void addCurrentAEPower(final double amount) {
            this.stored += amount;
            if (this.stored > 0.01) {
                EnergyGridCache.this.myGrid.postEvent(new MENetworkPowerStorage(this, MENetworkPowerStorage.PowerEventType.PROVIDE_POWER));
            }
        }
        
        private void removeCurrentAEPower(final double amount) {
            this.stored -= amount;
            if (this.stored < 199.999) {
                EnergyGridCache.this.myGrid.postEvent(new MENetworkPowerStorage(this, MENetworkPowerStorage.PowerEventType.REQUEST_POWER));
            }
            if (this.stored < 0.01) {
                EnergyGridCache.this.ticksSinceHasPowerChange = 0L;
                EnergyGridCache.this.publicPowerState(false, EnergyGridCache.this.myGrid);
            }
        }
    }
}
