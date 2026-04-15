// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.Executors;
import java.util.Collections;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.crafting.CraftingJob;
import appeng.api.networking.crafting.ICraftingJob;
import java.util.concurrent.Future;
import appeng.api.networking.crafting.ICraftingCallback;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableCollection;
import net.minecraft.world.World;
import appeng.api.storage.data.IItemList;
import appeng.api.config.Actionable;
import appeng.api.config.AccessRestriction;
import java.util.ArrayList;
import appeng.api.networking.events.MENetworkCraftingPatternChange;
import appeng.api.networking.events.MENetworkCraftingCpuChange;
import appeng.tile.crafting.TileCraftingStorageTile;
import java.util.Collection;
import java.util.TreeSet;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IStorageChannel;
import appeng.me.helpers.BaseActionSource;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.IGridStorage;
import com.google.common.collect.UnmodifiableIterator;
import appeng.crafting.CraftingLink;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.tile.crafting.TileCraftingTile;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.crafting.ICraftingWatcherHost;
import appeng.api.networking.IGridHost;
import java.util.Iterator;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.IGridCache;
import appeng.api.networking.events.MENetworkPostCacheConstruction;
import com.google.common.collect.HashMultimap;
import java.util.HashMap;
import java.util.HashSet;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.storage.IStorageGrid;
import appeng.me.helpers.GenericInterestManager;
import appeng.crafting.CraftingWatcher;
import appeng.api.storage.data.IAEStack;
import com.google.common.collect.Multimap;
import appeng.crafting.CraftingLinkNexus;
import com.google.common.collect.ImmutableList;
import appeng.api.networking.crafting.ICraftingMedium;
import java.util.List;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.ICraftingWatcher;
import appeng.api.networking.IGridNode;
import java.util.Map;
import appeng.api.networking.crafting.ICraftingProvider;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import java.util.Set;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import java.util.Comparator;
import java.util.concurrent.ExecutorService;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.ICellProvider;
import appeng.api.networking.crafting.ICraftingProviderHelper;
import appeng.api.networking.crafting.ICraftingGrid;

public class CraftingGridCache implements ICraftingGrid, ICraftingProviderHelper, ICellProvider, IMEInventoryHandler<IAEItemStack>
{
    private static final ExecutorService CRAFTING_POOL;
    private static final Comparator<ICraftingPatternDetails> COMPARATOR;
    private final Set<CraftingCPUCluster> craftingCPUClusters;
    private final Set<ICraftingProvider> craftingProviders;
    private final Map<IGridNode, ICraftingWatcher> craftingWatchers;
    private final IGrid grid;
    private final Map<ICraftingPatternDetails, List<ICraftingMedium>> craftingMethods;
    private final Map<IAEItemStack, ImmutableList<ICraftingPatternDetails>> craftableItems;
    private final Set<IAEItemStack> emitableItems;
    private final Map<String, CraftingLinkNexus> craftingLinks;
    private final Multimap<IAEStack, CraftingWatcher> interests;
    private final GenericInterestManager<CraftingWatcher> interestManager;
    private IStorageGrid storageGrid;
    private IEnergyGrid energyGrid;
    private boolean updateList;
    
    public CraftingGridCache(final IGrid grid) {
        this.craftingCPUClusters = new HashSet<CraftingCPUCluster>();
        this.craftingProviders = new HashSet<ICraftingProvider>();
        this.craftingWatchers = new HashMap<IGridNode, ICraftingWatcher>();
        this.craftingMethods = new HashMap<ICraftingPatternDetails, List<ICraftingMedium>>();
        this.craftableItems = new HashMap<IAEItemStack, ImmutableList<ICraftingPatternDetails>>();
        this.emitableItems = new HashSet<IAEItemStack>();
        this.craftingLinks = new HashMap<String, CraftingLinkNexus>();
        this.interests = (Multimap<IAEStack, CraftingWatcher>)HashMultimap.create();
        this.interestManager = new GenericInterestManager<CraftingWatcher>(this.interests);
        this.updateList = false;
        this.grid = grid;
    }
    
    @MENetworkEventSubscribe
    public void afterCacheConstruction(final MENetworkPostCacheConstruction cacheConstruction) {
        this.storageGrid = this.grid.getCache(IStorageGrid.class);
        this.energyGrid = this.grid.getCache(IEnergyGrid.class);
        this.storageGrid.registerCellProvider(this);
    }
    
    @Override
    public void onUpdateTick() {
        if (this.updateList) {
            this.updateList = false;
            this.updateCPUClusters();
        }
        final Iterator<CraftingLinkNexus> craftingLinkIterator = this.craftingLinks.values().iterator();
        while (craftingLinkIterator.hasNext()) {
            if (craftingLinkIterator.next().isDead(this.grid, this)) {
                craftingLinkIterator.remove();
            }
        }
        for (final CraftingCPUCluster cpu : this.craftingCPUClusters) {
            cpu.updateCraftingLogic(this.grid, this.energyGrid, this);
        }
    }
    
    @Override
    public void removeNode(final IGridNode gridNode, final IGridHost machine) {
        if (machine instanceof ICraftingWatcherHost) {
            final ICraftingWatcher craftingWatcher = this.craftingWatchers.get(machine);
            if (craftingWatcher != null) {
                craftingWatcher.reset();
                this.craftingWatchers.remove(machine);
            }
        }
        if (machine instanceof ICraftingRequester) {
            for (final CraftingLinkNexus link : this.craftingLinks.values()) {
                if (link.isMachine(machine)) {
                    link.removeNode();
                }
            }
        }
        if (machine instanceof TileCraftingTile) {
            this.updateList = true;
        }
        if (machine instanceof ICraftingProvider) {
            this.craftingProviders.remove(machine);
            this.updatePatterns();
        }
    }
    
    @Override
    public void addNode(final IGridNode gridNode, final IGridHost machine) {
        if (machine instanceof ICraftingWatcherHost) {
            final ICraftingWatcherHost watcherHost = (ICraftingWatcherHost)machine;
            final CraftingWatcher watcher = new CraftingWatcher(this, watcherHost);
            this.craftingWatchers.put(gridNode, watcher);
            watcherHost.updateWatcher(watcher);
        }
        if (machine instanceof ICraftingRequester) {
            for (final ICraftingLink link : ((ICraftingRequester)machine).getRequestedJobs()) {
                if (link instanceof CraftingLink) {
                    this.addLink((CraftingLink)link);
                }
            }
        }
        if (machine instanceof TileCraftingTile) {
            this.updateList = true;
        }
        if (machine instanceof ICraftingProvider) {
            this.craftingProviders.add((ICraftingProvider)machine);
            this.updatePatterns();
        }
    }
    
    @Override
    public void onSplit(final IGridStorage destinationStorage) {
    }
    
    @Override
    public void onJoin(final IGridStorage sourceStorage) {
    }
    
    @Override
    public void populateGridStorage(final IGridStorage destinationStorage) {
    }
    
    private void updatePatterns() {
        final Map<IAEItemStack, ImmutableList<ICraftingPatternDetails>> oldItems = this.craftableItems;
        this.craftingMethods.clear();
        this.craftableItems.clear();
        this.emitableItems.clear();
        this.storageGrid.postAlterationOfStoredItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class), oldItems.keySet(), new BaseActionSource());
        for (final ICraftingProvider provider : this.craftingProviders) {
            provider.provideCrafting(this);
        }
        final Map<IAEItemStack, Set<ICraftingPatternDetails>> tmpCraft = new HashMap<IAEItemStack, Set<ICraftingPatternDetails>>();
        for (final ICraftingPatternDetails details : this.craftingMethods.keySet()) {
            for (IAEItemStack out : details.getOutputs()) {
                out = out.copy();
                out.reset();
                out.setCraftable(true);
                Set<ICraftingPatternDetails> methods = tmpCraft.get(out);
                if (methods == null) {
                    tmpCraft.put(out, methods = new TreeSet<ICraftingPatternDetails>(CraftingGridCache.COMPARATOR));
                }
                methods.add(details);
            }
        }
        for (final Map.Entry<IAEItemStack, Set<ICraftingPatternDetails>> e : tmpCraft.entrySet()) {
            this.craftableItems.put(e.getKey(), (ImmutableList<ICraftingPatternDetails>)ImmutableList.copyOf((Collection)e.getValue()));
        }
        this.storageGrid.postAlterationOfStoredItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class), this.craftableItems.keySet(), new BaseActionSource());
    }
    
    private void updateCPUClusters() {
        this.craftingCPUClusters.clear();
        for (final IGridNode cst : this.grid.getMachines(TileCraftingStorageTile.class)) {
            final TileCraftingStorageTile tile = (TileCraftingStorageTile)cst.getMachine();
            final CraftingCPUCluster cluster = (CraftingCPUCluster)tile.getCluster();
            if (cluster != null) {
                this.craftingCPUClusters.add(cluster);
                if (cluster.getLastCraftingLink() == null) {
                    continue;
                }
                this.addLink((CraftingLink)cluster.getLastCraftingLink());
            }
        }
    }
    
    public void addLink(final CraftingLink link) {
        if (link.isStandalone()) {
            return;
        }
        CraftingLinkNexus nexus = this.craftingLinks.get(link.getCraftingID());
        if (nexus == null) {
            this.craftingLinks.put(link.getCraftingID(), nexus = new CraftingLinkNexus(link.getCraftingID()));
        }
        link.setNexus(nexus);
    }
    
    @MENetworkEventSubscribe
    public void updateCPUClusters(final MENetworkCraftingCpuChange c) {
        this.updateList = true;
    }
    
    @MENetworkEventSubscribe
    public void updateCPUClusters(final MENetworkCraftingPatternChange c) {
        this.updatePatterns();
    }
    
    @Override
    public void addCraftingOption(final ICraftingMedium medium, final ICraftingPatternDetails api) {
        List<ICraftingMedium> details = this.craftingMethods.get(api);
        if (details == null) {
            details = new ArrayList<ICraftingMedium>();
            details.add(medium);
            this.craftingMethods.put(api, details);
        }
        else {
            details.add(medium);
        }
    }
    
    @Override
    public void setEmitable(final IAEItemStack someItem) {
        this.emitableItems.add(someItem.copy());
    }
    
    @Override
    public List<IMEInventoryHandler> getCellArray(final IStorageChannel<?> channel) {
        final List<IMEInventoryHandler> list = new ArrayList<IMEInventoryHandler>(1);
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            list.add(this);
        }
        return list;
    }
    
    @Override
    public int getPriority() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public AccessRestriction getAccess() {
        return AccessRestriction.WRITE;
    }
    
    @Override
    public boolean isPrioritized(final IAEItemStack input) {
        return true;
    }
    
    @Override
    public boolean canAccept(final IAEItemStack input) {
        for (final CraftingCPUCluster cpu : this.craftingCPUClusters) {
            if (cpu.canAccept(input)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getSlot() {
        return 0;
    }
    
    @Override
    public boolean validForPass(final int i) {
        return i == 1;
    }
    
    @Override
    public IAEItemStack injectItems(IAEItemStack input, final Actionable type, final IActionSource src) {
        for (final CraftingCPUCluster cpu : this.craftingCPUClusters) {
            input = cpu.injectItems(input, type, src);
        }
        return input;
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable mode, final IActionSource src) {
        return null;
    }
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList<IAEItemStack> out) {
        for (final IAEItemStack stack : this.craftableItems.keySet()) {
            out.addCrafting(stack);
        }
        for (final IAEItemStack st : this.emitableItems) {
            out.addCrafting(st);
        }
        return out;
    }
    
    @Override
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public ImmutableCollection<ICraftingPatternDetails> getCraftingFor(final IAEItemStack whatToCraft, final ICraftingPatternDetails details, final int slotIndex, final World world) {
        final ImmutableList<ICraftingPatternDetails> res = this.craftableItems.get(whatToCraft);
        if (res == null) {
            if (details != null && details.isCraftable()) {
                for (final IAEItemStack ais : this.craftableItems.keySet()) {
                    if (ais.getItem() == whatToCraft.getItem() && (!ais.getItem().func_77614_k() || ais.getItemDamage() == whatToCraft.getItemDamage()) && details.isValidItemForSlot(slotIndex, ais.asItemStackRepresentation(), world)) {
                        return (ImmutableCollection<ICraftingPatternDetails>)this.craftableItems.get(ais);
                    }
                }
            }
            return (ImmutableCollection<ICraftingPatternDetails>)ImmutableSet.of();
        }
        return (ImmutableCollection<ICraftingPatternDetails>)res;
    }
    
    @Override
    public Future<ICraftingJob> beginCraftingJob(final World world, final IGrid grid, final IActionSource actionSrc, final IAEItemStack slotItem, final ICraftingCallback cb) {
        if (world == null || grid == null || actionSrc == null || slotItem == null) {
            throw new IllegalArgumentException("Invalid Crafting Job Request");
        }
        final CraftingJob job = new CraftingJob(world, grid, actionSrc, slotItem, cb);
        return (Future<ICraftingJob>)CraftingGridCache.CRAFTING_POOL.submit(job, job);
    }
    
    @Override
    public ICraftingLink submitJob(final ICraftingJob job, final ICraftingRequester requestingMachine, final ICraftingCPU target, final boolean prioritizePower, final IActionSource src) {
        if (job.isSimulation()) {
            return null;
        }
        CraftingCPUCluster cpuCluster = null;
        if (target instanceof CraftingCPUCluster) {
            cpuCluster = (CraftingCPUCluster)target;
        }
        if (target == null) {
            final List<CraftingCPUCluster> validCpusClusters = new ArrayList<CraftingCPUCluster>();
            for (final CraftingCPUCluster cpu : this.craftingCPUClusters) {
                if (cpu.isActive() && !cpu.isBusy() && cpu.getAvailableStorage() >= job.getByteTotal()) {
                    validCpusClusters.add(cpu);
                }
            }
            Collections.sort(validCpusClusters, (firstCluster, nextCluster) -> {
                if (prioritizePower) {
                    final int comparison1 = Long.compare(nextCluster.getCoProcessors(), firstCluster.getCoProcessors());
                    if (comparison1 != 0) {
                        return comparison1;
                    }
                    else {
                        return Long.compare(nextCluster.getAvailableStorage(), firstCluster.getAvailableStorage());
                    }
                }
                else {
                    final int comparison2 = Long.compare(firstCluster.getCoProcessors(), nextCluster.getCoProcessors());
                    if (comparison2 != 0) {
                        return comparison2;
                    }
                    else {
                        return Long.compare(firstCluster.getAvailableStorage(), nextCluster.getAvailableStorage());
                    }
                }
            });
            if (!validCpusClusters.isEmpty()) {
                cpuCluster = validCpusClusters.get(0);
            }
        }
        if (cpuCluster != null) {
            return cpuCluster.submitJob(this.grid, job, src, requestingMachine);
        }
        return null;
    }
    
    @Override
    public ImmutableSet<ICraftingCPU> getCpus() {
        return (ImmutableSet<ICraftingCPU>)ImmutableSet.copyOf((Iterator)new ActiveCpuIterator(this.craftingCPUClusters));
    }
    
    @Override
    public boolean canEmitFor(final IAEItemStack someItem) {
        return this.emitableItems.contains(someItem);
    }
    
    @Override
    public boolean isRequesting(final IAEItemStack what) {
        return this.requesting(what) > 0L;
    }
    
    @Override
    public long requesting(final IAEItemStack what) {
        long requested = 0L;
        for (final CraftingCPUCluster cluster : this.craftingCPUClusters) {
            final IAEItemStack stack = cluster.making(what);
            requested += ((stack != null) ? stack.getStackSize() : 0L);
        }
        return requested;
    }
    
    public List<ICraftingMedium> getMediums(final ICraftingPatternDetails key) {
        List<ICraftingMedium> mediums = this.craftingMethods.get(key);
        if (mediums == null) {
            mediums = (List<ICraftingMedium>)ImmutableList.of();
        }
        return mediums;
    }
    
    public boolean hasCpu(final ICraftingCPU cpu) {
        return this.craftingCPUClusters.contains(cpu);
    }
    
    public GenericInterestManager<CraftingWatcher> getInterestManager() {
        return this.interestManager;
    }
    
    static {
        COMPARATOR = ((firstDetail, nextDetail) -> nextDetail.getPriority() - firstDetail.getPriority());
        final ThreadFactory factory = ar -> new Thread(ar, "AE Crafting Calculator");
        CRAFTING_POOL = Executors.newCachedThreadPool(factory);
    }
    
    private static class ActiveCpuIterator implements Iterator<ICraftingCPU>
    {
        private final Iterator<CraftingCPUCluster> iterator;
        private CraftingCPUCluster cpuCluster;
        
        public ActiveCpuIterator(final Collection<CraftingCPUCluster> o) {
            this.iterator = o.iterator();
            this.cpuCluster = null;
        }
        
        @Override
        public boolean hasNext() {
            this.findNext();
            return this.cpuCluster != null;
        }
        
        private void findNext() {
            while (this.iterator.hasNext() && this.cpuCluster == null) {
                this.cpuCluster = this.iterator.next();
                if (!this.cpuCluster.isActive() || this.cpuCluster.isDestroyed()) {
                    this.cpuCluster = null;
                }
            }
        }
        
        @Override
        public ICraftingCPU next() {
            final ICraftingCPU o = this.cpuCluster;
            this.cpuCluster = null;
            return o;
        }
        
        @Override
        public void remove() {
        }
    }
}
