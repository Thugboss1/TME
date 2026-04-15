// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cluster.implementations;

import net.minecraft.world.World;
import appeng.api.implementations.ICraftingPatternItem;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.crafting.CraftBranchFailure;
import appeng.crafting.CraftingJob;
import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.networking.crafting.ICraftingJob;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.storage.IStorageGrid;
import net.minecraft.inventory.IInventory;
import appeng.util.Platform;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import appeng.util.item.AEItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import appeng.container.ContainerNull;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.crafting.ICraftingMedium;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.crafting.CraftingItemList;
import net.minecraft.item.ItemStack;
import appeng.api.config.FuzzyMode;
import appeng.core.AELog;
import java.util.Collection;
import appeng.crafting.CraftingWatcher;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.IGridCache;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.me.cache.CraftingGridCache;
import appeng.api.networking.storage.IBaseMonitor;
import com.google.common.collect.ImmutableList;
import appeng.crafting.CraftingLink;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGridHost;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkCraftingCpuChange;
import java.util.Iterator;
import appeng.api.storage.IMEInventory;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import java.util.ArrayList;
import appeng.me.helpers.MachineSource;
import appeng.api.storage.data.IItemList;
import appeng.crafting.MECraftingInventory;
import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.HashMap;
import appeng.tile.crafting.TileCraftingMonitorTile;
import appeng.tile.crafting.TileCraftingTile;
import java.util.List;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import java.util.Map;
import appeng.api.util.WorldCoord;
import appeng.api.networking.crafting.ICraftingCPU;
import appeng.me.cluster.IAECluster;

public final class CraftingCPUCluster implements IAECluster, ICraftingCPU
{
    private static final String LOG_MARK_AS_COMPLETE = "Completed job for %s.";
    private final WorldCoord min;
    private final WorldCoord max;
    private final int[] usedOps;
    private final Map<ICraftingPatternDetails, TaskProgress> tasks;
    private final List<TileCraftingTile> tiles;
    private final List<TileCraftingTile> storage;
    private final List<TileCraftingMonitorTile> status;
    private final HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object> listeners;
    private ICraftingLink myLastLink;
    private String myName;
    private boolean isDestroyed;
    private MECraftingInventory inventory;
    private IAEItemStack finalOutput;
    private boolean waiting;
    private IItemList<IAEItemStack> waitingFor;
    private long availableStorage;
    private MachineSource machineSrc;
    private int accelerator;
    private boolean isComplete;
    private int remainingOperations;
    private boolean somethingChanged;
    private long lastTime;
    private long elapsedTime;
    private long startItemCount;
    private long remainingItemCount;
    
    public CraftingCPUCluster(final WorldCoord min, final WorldCoord max) {
        this.usedOps = new int[3];
        this.tasks = new HashMap<ICraftingPatternDetails, TaskProgress>();
        this.tiles = new ArrayList<TileCraftingTile>();
        this.storage = new ArrayList<TileCraftingTile>();
        this.status = new ArrayList<TileCraftingMonitorTile>();
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object>();
        this.myName = "";
        this.isDestroyed = false;
        this.inventory = new MECraftingInventory();
        this.waiting = false;
        this.waitingFor = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.availableStorage = 0L;
        this.machineSrc = null;
        this.accelerator = 0;
        this.isComplete = true;
        this.min = min;
        this.max = max;
    }
    
    public boolean isDestroyed() {
        return this.isDestroyed;
    }
    
    public ICraftingLink getLastCraftingLink() {
        return this.myLastLink;
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEItemStack> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEItemStack> l) {
        this.listeners.remove(l);
    }
    
    public IMEInventory<IAEItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public void updateStatus(final boolean updateGrid) {
        for (final TileCraftingTile r : this.tiles) {
            r.updateMeta(true);
        }
    }
    
    @Override
    public void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.isDestroyed = true;
        boolean posted = false;
        for (final TileCraftingTile r : this.tiles) {
            final IGridNode n = r.getActionableNode();
            if (n != null && !posted) {
                final IGrid g = n.getGrid();
                if (g != null) {
                    g.postEvent(new MENetworkCraftingCpuChange(n));
                    posted = true;
                }
            }
            r.updateStatus(null);
        }
    }
    
    @Override
    public Iterator<IGridHost> getTiles() {
        return (Iterator<IGridHost>)this.tiles.iterator();
    }
    
    void addTile(final TileCraftingTile te) {
        if (this.machineSrc == null || te.isCoreBlock()) {
            this.machineSrc = new MachineSource(te);
        }
        te.setCoreBlock(false);
        te.saveChanges();
        this.tiles.add(0, te);
        if (te.isStorage()) {
            this.availableStorage += te.getStorageBytes();
            this.storage.add(te);
        }
        else if (te.isStatus()) {
            this.status.add((TileCraftingMonitorTile)te);
        }
        else if (te.isAccelerator()) {
            ++this.accelerator;
        }
    }
    
    public boolean canAccept(final IAEItemStack input) {
        if (input instanceof IAEItemStack) {
            final IAEItemStack is = this.waitingFor.findPrecise(input);
            if (is != null && is.getStackSize() > 0L) {
                return true;
            }
        }
        return false;
    }
    
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable type, final IActionSource src) {
        if (!(input instanceof IAEItemStack)) {
            return input;
        }
        final IAEItemStack what = input.copy();
        final IAEItemStack is = this.waitingFor.findPrecise(what);
        if (type == Actionable.SIMULATE) {
            if (is != null && is.getStackSize() > 0L) {
                if (is.getStackSize() >= what.getStackSize()) {
                    if (!this.finalOutput.equals(what)) {
                        return null;
                    }
                    if (this.myLastLink != null) {
                        return ((CraftingLink)this.myLastLink).injectItems(what.copy(), type);
                    }
                    return what;
                }
                else {
                    final IAEItemStack leftOver = what.copy();
                    leftOver.decStackSize(is.getStackSize());
                    final IAEItemStack used = what.copy();
                    used.setStackSize(is.getStackSize());
                    if (!this.finalOutput.equals(what)) {
                        return leftOver;
                    }
                    if (this.myLastLink != null) {
                        leftOver.add(((CraftingLink)this.myLastLink).injectItems(used.copy(), type));
                        return leftOver;
                    }
                    return what;
                }
            }
        }
        else if (type == Actionable.MODULATE && is != null && is.getStackSize() > 0L) {
            this.waiting = false;
            this.postChange(what, src);
            if (is.getStackSize() >= what.getStackSize()) {
                is.decStackSize(what.getStackSize());
                this.updateElapsedTime(what);
                this.markDirty();
                this.postCraftingStatusChange(what.copy().setStackSize(-what.getStackSize()));
                if (this.finalOutput.equals(what)) {
                    IAEItemStack leftover = what;
                    this.finalOutput.decStackSize(what.getStackSize());
                    if (this.myLastLink != null) {
                        leftover = ((CraftingLink)this.myLastLink).injectItems(what, type);
                    }
                    if (this.finalOutput.getStackSize() <= 0L) {
                        this.completeJob();
                    }
                    this.updateCPU();
                    return leftover;
                }
                return this.inventory.injectItems(what, type, src);
            }
            else {
                final IAEItemStack insert = what.copy();
                insert.setStackSize(is.getStackSize());
                what.decStackSize(is.getStackSize());
                is.setStackSize(0L);
                this.postCraftingStatusChange(insert.copy().setStackSize(-insert.getStackSize()));
                if (this.finalOutput.equals(insert)) {
                    IAEItemStack leftover2 = input;
                    this.finalOutput.decStackSize(insert.getStackSize());
                    if (this.myLastLink != null) {
                        what.add(((CraftingLink)this.myLastLink).injectItems(insert.copy(), type));
                        leftover2 = what;
                    }
                    if (this.finalOutput.getStackSize() <= 0L) {
                        this.completeJob();
                    }
                    this.updateCPU();
                    this.markDirty();
                    return leftover2;
                }
                this.inventory.injectItems(insert, type, src);
                this.markDirty();
                return what;
            }
        }
        return input;
    }
    
    private void postChange(final IAEItemStack diff, final IActionSource src) {
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object>> i = this.getListeners();
        if (i.hasNext()) {
            final ImmutableList<IAEItemStack> single = (ImmutableList<IAEItemStack>)ImmutableList.of((Object)diff.copy());
            while (i.hasNext()) {
                final Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object> o = i.next();
                final IMEMonitorHandlerReceiver<IAEItemStack> receiver = o.getKey();
                if (receiver.isValid(o.getValue())) {
                    receiver.postChange(null, (Iterable<IAEItemStack>)single, src);
                }
                else {
                    i.remove();
                }
            }
        }
    }
    
    private void markDirty() {
        this.getCore().saveChanges();
    }
    
    private void postCraftingStatusChange(final IAEItemStack diff) {
        if (this.getGrid() == null) {
            return;
        }
        final CraftingGridCache sg = this.getGrid().getCache(ICraftingGrid.class);
        if (sg.getInterestManager().containsKey(diff)) {
            final Collection<CraftingWatcher> list = sg.getInterestManager().get(diff);
            if (!list.isEmpty()) {
                for (final CraftingWatcher iw : list) {
                    iw.getHost().onRequestChange(sg, diff);
                }
            }
        }
    }
    
    private void completeJob() {
        if (this.myLastLink != null) {
            ((CraftingLink)this.myLastLink).markDone();
        }
        if (AELog.isCraftingLogEnabled()) {
            final IAEItemStack logStack = this.finalOutput.copy();
            logStack.setStackSize(this.startItemCount);
            AELog.crafting("Completed job for %s.", logStack);
        }
        this.remainingItemCount = 0L;
        this.startItemCount = 0L;
        this.lastTime = 0L;
        this.elapsedTime = 0L;
        this.isComplete = true;
    }
    
    private void updateCPU() {
        IAEItemStack send = this.finalOutput;
        if (this.finalOutput != null && this.finalOutput.getStackSize() <= 0L) {
            send = null;
        }
        for (final TileCraftingMonitorTile t : this.status) {
            t.setJob(send);
        }
    }
    
    private Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object>> getListeners() {
        return this.listeners.entrySet().iterator();
    }
    
    private TileCraftingTile getCore() {
        if (this.machineSrc == null) {
            return null;
        }
        return this.machineSrc.machine().get();
    }
    
    private IGrid getGrid() {
        for (final TileCraftingTile r : this.tiles) {
            final IGridNode gn = r.getActionableNode();
            if (gn != null) {
                final IGrid g = gn.getGrid();
                if (g != null) {
                    return r.getActionableNode().getGrid();
                }
                continue;
            }
        }
        return null;
    }
    
    private boolean canCraft(final ICraftingPatternDetails details, final IAEItemStack[] condensedInputs) {
        for (IAEItemStack g : condensedInputs) {
            if (details.isCraftable()) {
                boolean found = false;
                for (IAEItemStack fuzz : this.inventory.getItemList().findFuzzy(g, FuzzyMode.IGNORE_ALL)) {
                    fuzz = fuzz.copy();
                    fuzz.setStackSize(g.getStackSize());
                    final IAEItemStack ais = this.inventory.extractItems(fuzz, Actionable.SIMULATE, (IActionSource)this.machineSrc);
                    final ItemStack is = (ais == null) ? ItemStack.field_190927_a : ais.createItemStack();
                    if (!is.func_190926_b() && is.func_190916_E() == g.getStackSize()) {
                        found = true;
                        break;
                    }
                    if (is.func_190926_b()) {
                        continue;
                    }
                    g = g.copy();
                    g.decStackSize(is.func_190916_E());
                }
                if (!found) {
                    return false;
                }
            }
            else {
                final IAEItemStack ais2 = this.inventory.extractItems(g.copy(), Actionable.SIMULATE, (IActionSource)this.machineSrc);
                final ItemStack is2 = (ais2 == null) ? ItemStack.field_190927_a : ais2.createItemStack();
                if (is2.func_190926_b() || is2.func_190916_E() < g.getStackSize()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public void cancel() {
        if (this.myLastLink != null) {
            this.myLastLink.cancel();
        }
        final IItemList<IAEItemStack> list;
        this.getListOfItem(list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList(), CraftingItemList.ALL);
        for (final IAEItemStack is : list) {
            this.postChange(is, this.machineSrc);
        }
        this.isComplete = true;
        this.myLastLink = null;
        this.tasks.clear();
        final List<IAEItemStack> items = new ArrayList<IAEItemStack>(this.waitingFor.size());
        this.waitingFor.forEach(stack -> items.add(((IAEStack<Object>)stack.copy()).setStackSize(-stack.getStackSize())));
        this.waitingFor.resetStatus();
        for (final IAEItemStack is2 : items) {
            this.postCraftingStatusChange(is2);
        }
        this.finalOutput = null;
        this.updateCPU();
        this.storeItems();
    }
    
    public void updateCraftingLogic(final IGrid grid, final IEnergyGrid eg, final CraftingGridCache cc) {
        if (!this.getCore().isActive()) {
            return;
        }
        if (this.myLastLink != null && this.myLastLink.isCanceled()) {
            this.myLastLink = null;
            this.cancel();
        }
        if (this.isComplete) {
            if (this.inventory.getItemList().isEmpty()) {
                return;
            }
            this.storeItems();
        }
        else {
            this.waiting = false;
            if (this.waiting || this.tasks.isEmpty()) {
                return;
            }
            this.remainingOperations = this.accelerator + 1 - (this.usedOps[0] + this.usedOps[1] + this.usedOps[2]);
            final int started = this.remainingOperations;
            if (this.remainingOperations > 0) {
                do {
                    this.somethingChanged = false;
                    this.executeCrafting(eg, cc);
                } while (this.somethingChanged && this.remainingOperations > 0);
            }
            this.usedOps[2] = this.usedOps[1];
            this.usedOps[1] = this.usedOps[0];
            this.usedOps[0] = started - this.remainingOperations;
            if (this.remainingOperations > 0 && !this.somethingChanged) {
                this.waiting = true;
            }
        }
    }
    
    private void executeCrafting(final IEnergyGrid eg, final CraftingGridCache cc) {
        final Iterator<Map.Entry<ICraftingPatternDetails, TaskProgress>> i = this.tasks.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<ICraftingPatternDetails, TaskProgress> e = i.next();
            if (e.getValue().value <= 0L) {
                i.remove();
            }
            else {
                final ICraftingPatternDetails details = e.getKey();
                if (!this.canCraft(details, details.getCondensedInputs())) {
                    continue;
                }
                InventoryCrafting ic = null;
                for (final ICraftingMedium m : cc.getMediums(e.getKey())) {
                    if (e.getValue().value <= 0L) {
                        continue;
                    }
                    if (m.isBusy()) {
                        continue;
                    }
                    if (ic == null) {
                        final IAEItemStack[] input = details.getInputs();
                        double sum = 0.0;
                        for (final IAEItemStack anInput : input) {
                            if (anInput != null) {
                                sum += anInput.getStackSize();
                            }
                        }
                        if (eg.extractAEPower(sum, Actionable.MODULATE, PowerMultiplier.CONFIG) < sum - 0.01) {
                            continue;
                        }
                        ic = new InventoryCrafting((Container)new ContainerNull(), 3, 3);
                        boolean found = false;
                        for (int x = 0; x < input.length; ++x) {
                            if (input[x] != null) {
                                found = false;
                                if (details.isCraftable()) {
                                    Collection<IAEItemStack> itemList;
                                    if (details.canSubstitute()) {
                                        itemList = this.inventory.getItemList().findFuzzy(input[x], FuzzyMode.IGNORE_ALL);
                                    }
                                    else {
                                        itemList = new ArrayList<IAEItemStack>(1);
                                        final IAEItemStack item = this.inventory.getItemList().findPrecise(input[x]);
                                        if (item != null) {
                                            itemList.add(item);
                                        }
                                    }
                                    for (IAEItemStack fuzz : itemList) {
                                        fuzz = fuzz.copy();
                                        fuzz.setStackSize(input[x].getStackSize());
                                        if (details.isValidItemForSlot(x, fuzz.createItemStack(), this.getWorld())) {
                                            final IAEItemStack ais = this.inventory.extractItems(fuzz, Actionable.MODULATE, (IActionSource)this.machineSrc);
                                            final ItemStack is = (ais == null) ? ItemStack.field_190927_a : ais.createItemStack();
                                            if (!is.func_190926_b()) {
                                                this.postChange(AEItemStack.fromItemStack(is), this.machineSrc);
                                                ic.func_70299_a(x, is);
                                                found = true;
                                                break;
                                            }
                                            continue;
                                        }
                                    }
                                }
                                else {
                                    final IAEItemStack ais2 = this.inventory.extractItems(input[x].copy(), Actionable.MODULATE, (IActionSource)this.machineSrc);
                                    final ItemStack is2 = (ais2 == null) ? ItemStack.field_190927_a : ais2.createItemStack();
                                    if (!is2.func_190926_b()) {
                                        this.postChange(input[x], this.machineSrc);
                                        ic.func_70299_a(x, is2);
                                        if (is2.func_190916_E() == input[x].getStackSize()) {
                                            found = true;
                                            continue;
                                        }
                                    }
                                }
                                if (!found) {
                                    break;
                                }
                            }
                        }
                        if (!found) {
                            for (int x = 0; x < ic.func_70302_i_(); ++x) {
                                final ItemStack is3 = ic.func_70301_a(x);
                                if (!is3.func_190926_b()) {
                                    this.inventory.injectItems((IAEItemStack)AEItemStack.fromItemStack(is3), Actionable.MODULATE, (IActionSource)this.machineSrc);
                                }
                            }
                            ic = null;
                            break;
                        }
                    }
                    if (!m.pushPattern(details, ic)) {
                        continue;
                    }
                    this.somethingChanged = true;
                    --this.remainingOperations;
                    for (final IAEItemStack out : details.getCondensedOutputs()) {
                        this.postChange(out, this.machineSrc);
                        this.waitingFor.add(out.copy());
                        this.postCraftingStatusChange(out.copy());
                    }
                    if (details.isCraftable()) {
                        FMLCommonHandler.instance().firePlayerCraftingEvent(Platform.getPlayer((WorldServer)this.getWorld()), details.getOutput(ic, this.getWorld()), (IInventory)ic);
                        for (int x2 = 0; x2 < ic.func_70302_i_(); ++x2) {
                            final ItemStack output = Platform.getContainerItem(ic.func_70301_a(x2));
                            if (!output.func_190926_b()) {
                                final IAEItemStack cItem = AEItemStack.fromItemStack(output);
                                this.postChange(cItem, this.machineSrc);
                                this.waitingFor.add(cItem);
                                this.postCraftingStatusChange(cItem);
                            }
                        }
                    }
                    ic = null;
                    this.markDirty();
                    e.getValue().value--;
                    if (e.getValue().value <= 0L) {
                        continue;
                    }
                    if (this.remainingOperations == 0) {
                        return;
                    }
                }
                if (ic == null) {
                    continue;
                }
                for (int x3 = 0; x3 < ic.func_70302_i_(); ++x3) {
                    final ItemStack is4 = ic.func_70301_a(x3);
                    if (!is4.func_190926_b()) {
                        this.inventory.injectItems((IAEItemStack)AEItemStack.fromItemStack(is4), Actionable.MODULATE, (IActionSource)this.machineSrc);
                    }
                }
            }
        }
    }
    
    private void storeItems() {
        final IGrid g = this.getGrid();
        if (g == null) {
            return;
        }
        final IStorageGrid sg = g.getCache(IStorageGrid.class);
        final IMEInventory<IAEItemStack> ii = (IMEInventory<IAEItemStack>)sg.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        for (IAEItemStack is : this.inventory.getItemList()) {
            is = this.inventory.extractItems(is.copy(), Actionable.MODULATE, (IActionSource)this.machineSrc);
            if (is != null) {
                this.postChange(is, this.machineSrc);
                is = ii.injectItems(is, Actionable.MODULATE, this.machineSrc);
            }
            if (is != null) {
                this.inventory.injectItems(is, Actionable.MODULATE, (IActionSource)this.machineSrc);
            }
        }
        if (this.inventory.getItemList().isEmpty()) {
            this.inventory = new MECraftingInventory();
        }
        this.markDirty();
    }
    
    public ICraftingLink submitJob(final IGrid g, final ICraftingJob job, final IActionSource src, final ICraftingRequester requestingMachine) {
        if (!this.tasks.isEmpty() || !this.waitingFor.isEmpty()) {
            return null;
        }
        if (!(job instanceof CraftingJob)) {
            return null;
        }
        if (this.isBusy() || !this.isActive() || this.availableStorage < job.getByteTotal()) {
            return null;
        }
        final IStorageGrid sg = g.getCache(IStorageGrid.class);
        final IMEInventory<IAEItemStack> storage = (IMEInventory<IAEItemStack>)sg.getInventory((IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        final MECraftingInventory ci = new MECraftingInventory(storage, true, false, false);
        try {
            this.waitingFor.resetStatus();
            ((CraftingJob)job).getTree().setJob(ci, this, src);
            if (ci.commit(src)) {
                this.finalOutput = job.getOutput();
                this.waiting = false;
                this.isComplete = false;
                this.markDirty();
                this.updateCPU();
                final String craftID = this.generateCraftingID();
                this.myLastLink = new CraftingLink(this.generateLinkData(craftID, requestingMachine == null, false), this);
                this.prepareElapsedTime();
                if (requestingMachine == null) {
                    return this.myLastLink;
                }
                final ICraftingLink whatLink = new CraftingLink(this.generateLinkData(craftID, false, true), requestingMachine);
                this.submitLink(this.myLastLink);
                this.submitLink(whatLink);
                final IItemList<IAEItemStack> list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
                this.getListOfItem(list, CraftingItemList.ALL);
                for (final IAEItemStack ge : list) {
                    this.postChange(ge, this.machineSrc);
                }
                return whatLink;
            }
            else {
                this.tasks.clear();
                this.inventory.getItemList().resetStatus();
            }
        }
        catch (final CraftBranchFailure e) {
            this.tasks.clear();
            this.inventory.getItemList().resetStatus();
        }
        return null;
    }
    
    @Override
    public boolean isBusy() {
        final Iterator<Map.Entry<ICraftingPatternDetails, TaskProgress>> i = this.tasks.entrySet().iterator();
        while (i.hasNext()) {
            if (((TaskProgress)i.next().getValue()).value <= 0L) {
                i.remove();
            }
        }
        return !this.tasks.isEmpty() || !this.waitingFor.isEmpty();
    }
    
    @Override
    public IActionSource getActionSource() {
        return this.machineSrc;
    }
    
    @Override
    public long getAvailableStorage() {
        return this.availableStorage;
    }
    
    @Override
    public int getCoProcessors() {
        return this.accelerator;
    }
    
    @Override
    public String getName() {
        return this.myName;
    }
    
    public boolean isActive() {
        final TileCraftingTile core = this.getCore();
        if (core == null) {
            return false;
        }
        final IGridNode node = core.getActionableNode();
        return node != null && node.isActive();
    }
    
    private String generateCraftingID() {
        final long now = System.currentTimeMillis();
        final int hash = System.identityHashCode(this);
        final int hmm = (this.finalOutput == null) ? 0 : this.finalOutput.hashCode();
        return Long.toString(now, 36) + '-' + Integer.toString(hash, 36) + '-' + Integer.toString(hmm, 36);
    }
    
    private NBTTagCompound generateLinkData(final String craftingID, final boolean standalone, final boolean req) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("CraftID", craftingID);
        tag.func_74757_a("canceled", false);
        tag.func_74757_a("done", false);
        tag.func_74757_a("standalone", standalone);
        tag.func_74757_a("req", req);
        return tag;
    }
    
    private void submitLink(final ICraftingLink myLastLink2) {
        if (this.getGrid() != null) {
            final CraftingGridCache cc = this.getGrid().getCache(ICraftingGrid.class);
            cc.addLink((CraftingLink)myLastLink2);
        }
    }
    
    public void getListOfItem(final IItemList<IAEItemStack> list, final CraftingItemList whichList) {
        switch (whichList) {
            case ACTIVE: {
                for (final IAEItemStack ais : this.waitingFor) {
                    list.add(ais);
                }
                break;
            }
            case PENDING: {
                for (final Map.Entry<ICraftingPatternDetails, TaskProgress> t : this.tasks.entrySet()) {
                    for (IAEItemStack ais2 : t.getKey().getCondensedOutputs()) {
                        ais2 = ais2.copy();
                        ais2.setStackSize(ais2.getStackSize() * t.getValue().value);
                        list.add(ais2);
                    }
                }
                break;
            }
            case STORAGE: {
                this.inventory.getAvailableItems(list);
                break;
            }
            default: {
                this.inventory.getAvailableItems(list);
                for (final IAEItemStack ais : this.waitingFor) {
                    list.add(ais);
                }
                for (final Map.Entry<ICraftingPatternDetails, TaskProgress> t : this.tasks.entrySet()) {
                    for (IAEItemStack ais2 : t.getKey().getCondensedOutputs()) {
                        ais2 = ais2.copy();
                        ais2.setStackSize(ais2.getStackSize() * t.getValue().value);
                        list.add(ais2);
                    }
                }
                break;
            }
        }
    }
    
    public void addStorage(final IAEItemStack extractItems) {
        this.inventory.injectItems(extractItems, Actionable.MODULATE, (IActionSource)null);
    }
    
    public void addEmitable(final IAEItemStack i) {
        this.waitingFor.add(i);
        this.postCraftingStatusChange(i);
    }
    
    public void addCrafting(final ICraftingPatternDetails details, final long crafts) {
        TaskProgress i = this.tasks.get(details);
        if (i == null) {
            this.tasks.put(details, i = new TaskProgress());
        }
        final TaskProgress taskProgress = i;
        taskProgress.value += crafts;
    }
    
    public IAEItemStack getItemStack(final IAEItemStack what, final CraftingItemList storage2) {
        IAEItemStack is = null;
        switch (storage2) {
            case STORAGE: {
                is = this.inventory.getItemList().findPrecise(what);
                break;
            }
            case ACTIVE: {
                is = this.waitingFor.findPrecise(what);
                break;
            }
            case PENDING: {
                is = what.copy();
                is.setStackSize(0L);
                for (final Map.Entry<ICraftingPatternDetails, TaskProgress> t : this.tasks.entrySet()) {
                    for (final IAEItemStack ais : t.getKey().getCondensedOutputs()) {
                        if (ais.equals(is)) {
                            is.setStackSize(is.getStackSize() + ais.getStackSize() * t.getValue().value);
                        }
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("Invalid Operation");
            }
        }
        if (is != null) {
            return is.copy();
        }
        is = what.copy();
        is.setStackSize(0L);
        return is;
    }
    
    public void writeToNBT(final NBTTagCompound data) {
        data.func_74782_a("finalOutput", (NBTBase)this.writeItem(this.finalOutput));
        data.func_74782_a("inventory", (NBTBase)this.writeList(this.inventory.getItemList()));
        data.func_74757_a("waiting", this.waiting);
        data.func_74757_a("isComplete", this.isComplete);
        if (this.myLastLink != null) {
            final NBTTagCompound link = new NBTTagCompound();
            this.myLastLink.writeToNBT(link);
            data.func_74782_a("link", (NBTBase)link);
        }
        final NBTTagList list = new NBTTagList();
        for (final Map.Entry<ICraftingPatternDetails, TaskProgress> e : this.tasks.entrySet()) {
            final NBTTagCompound item = this.writeItem(AEItemStack.fromItemStack(e.getKey().getPattern()));
            item.func_74772_a("craftingProgress", e.getValue().value);
            list.func_74742_a((NBTBase)item);
        }
        data.func_74782_a("tasks", (NBTBase)list);
        data.func_74782_a("waitingFor", (NBTBase)this.writeList(this.waitingFor));
        data.func_74772_a("elapsedTime", this.getElapsedTime());
        data.func_74772_a("startItemCount", this.getStartItemCount());
        data.func_74772_a("remainingItemCount", this.getRemainingItemCount());
    }
    
    private NBTTagCompound writeItem(final IAEItemStack finalOutput2) {
        final NBTTagCompound out = new NBTTagCompound();
        if (finalOutput2 != null) {
            finalOutput2.writeToNBT(out);
        }
        return out;
    }
    
    private NBTTagList writeList(final IItemList<IAEItemStack> myList) {
        final NBTTagList out = new NBTTagList();
        for (final IAEItemStack ais : myList) {
            out.func_74742_a((NBTBase)this.writeItem(ais));
        }
        return out;
    }
    
    void done() {
        final TileCraftingTile core = this.getCore();
        core.setCoreBlock(true);
        if (core.getPreviousState() != null) {
            this.readFromNBT(core.getPreviousState());
            core.setPreviousState(null);
        }
        this.updateCPU();
        this.updateName();
    }
    
    public void readFromNBT(final NBTTagCompound data) {
        this.finalOutput = AEItemStack.fromNBT((NBTTagCompound)data.func_74781_a("finalOutput"));
        for (final IAEItemStack ais : this.readList((NBTTagList)data.func_74781_a("inventory"))) {
            this.inventory.injectItems(ais, Actionable.MODULATE, (IActionSource)this.machineSrc);
        }
        this.waiting = data.func_74767_n("waiting");
        this.isComplete = data.func_74767_n("isComplete");
        if (data.func_74764_b("link")) {
            final NBTTagCompound link = data.func_74775_l("link");
            this.submitLink(this.myLastLink = new CraftingLink(link, this));
        }
        final NBTTagList list = data.func_150295_c("tasks", 10);
        for (int x = 0; x < list.func_74745_c(); ++x) {
            final NBTTagCompound item = list.func_150305_b(x);
            final IAEItemStack pattern = AEItemStack.fromNBT(item);
            if (pattern != null && pattern.getItem() instanceof ICraftingPatternItem) {
                final ICraftingPatternItem cpi = (ICraftingPatternItem)pattern.getItem();
                final ICraftingPatternDetails details = cpi.getPatternForItem(pattern.createItemStack(), this.getWorld());
                if (details != null) {
                    final TaskProgress tp = new TaskProgress();
                    tp.value = item.func_74763_f("craftingProgress");
                    this.tasks.put(details, tp);
                }
            }
        }
        this.waitingFor = this.readList((NBTTagList)data.func_74781_a("waitingFor"));
        for (final IAEItemStack is : this.waitingFor) {
            this.postCraftingStatusChange(is.copy());
        }
        this.lastTime = System.nanoTime();
        this.elapsedTime = data.func_74763_f("elapsedTime");
        this.startItemCount = data.func_74763_f("startItemCount");
        this.remainingItemCount = data.func_74763_f("remainingItemCount");
    }
    
    public void updateName() {
        this.myName = "";
        for (final TileCraftingTile te : this.tiles) {
            if (te.hasCustomInventoryName()) {
                if (this.myName.length() > 0) {
                    this.myName = this.myName + ' ' + te.getCustomInventoryName();
                }
                else {
                    this.myName = te.getCustomInventoryName();
                }
            }
        }
    }
    
    private IItemList<IAEItemStack> readList(final NBTTagList tag) {
        final IItemList<IAEItemStack> out = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        if (tag == null) {
            return out;
        }
        for (int x = 0; x < tag.func_74745_c(); ++x) {
            final IAEItemStack ais = AEItemStack.fromNBT(tag.func_150305_b(x));
            if (ais != null) {
                out.add(ais);
            }
        }
        return out;
    }
    
    private World getWorld() {
        return this.getCore().func_145831_w();
    }
    
    public IAEItemStack making(final IAEItemStack what) {
        return this.waitingFor.findPrecise(what);
    }
    
    public void breakCluster() {
        final TileCraftingTile t = this.getCore();
        if (t != null) {
            t.breakCluster();
        }
    }
    
    private void prepareElapsedTime() {
        this.lastTime = System.nanoTime();
        this.elapsedTime = 0L;
        final IItemList<IAEItemStack> list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.getListOfItem(list, CraftingItemList.ACTIVE);
        this.getListOfItem(list, CraftingItemList.PENDING);
        int itemCount = 0;
        for (final IAEItemStack ge : list) {
            itemCount += (int)ge.getStackSize();
        }
        this.startItemCount = itemCount;
        this.remainingItemCount = itemCount;
    }
    
    private void updateElapsedTime(final IAEItemStack is) {
        final long nextStartTime = System.nanoTime();
        this.elapsedTime = this.getElapsedTime() + nextStartTime - this.lastTime;
        this.lastTime = nextStartTime;
        this.remainingItemCount = this.getRemainingItemCount() - is.getStackSize();
    }
    
    public long getElapsedTime() {
        return this.elapsedTime;
    }
    
    public long getRemainingItemCount() {
        return this.remainingItemCount;
    }
    
    public long getStartItemCount() {
        return this.startItemCount;
    }
    
    private static class TaskProgress
    {
        private long value;
    }
}
