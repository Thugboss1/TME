// 
// Decompiled by Procyon v0.6.0
// 

package appeng.crafting;

import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGridHost;
import appeng.api.networking.IGridNode;
import appeng.api.networking.security.IActionHost;
import net.minecraft.entity.player.EntityPlayer;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import appeng.core.AELog;
import appeng.api.storage.IMEInventory;
import appeng.hooks.TickHandler;
import appeng.api.networking.crafting.ICraftingPatternDetails;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.config.Actionable;
import appeng.api.storage.IStorageChannel;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.IGridCache;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.ICraftingCallback;
import appeng.api.networking.security.IActionSource;
import com.google.common.base.Stopwatch;
import java.util.HashMap;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;
import net.minecraft.world.World;
import appeng.api.networking.crafting.ICraftingJob;

public class CraftingJob implements Runnable, ICraftingJob
{
    private static final String LOG_CRAFTING_JOB = "CraftingJob (%s) issued by %s requesting [%s] using %s bytes took %s ms";
    private static final String LOG_MACHINE_SOURCE_DETAILS = "Machine[object=%s, %s]";
    private final MECraftingInventory original;
    private final World world;
    private final IItemList<IAEItemStack> crafting;
    private final IItemList<IAEItemStack> missing;
    private final HashMap<String, TwoIntegers> opsAndMultiplier;
    private final Object monitor;
    private final Stopwatch watch;
    private CraftingTreeNode tree;
    private final IAEItemStack output;
    private boolean simulate;
    private MECraftingInventory availableCheck;
    private long bytes;
    private final IActionSource actionSrc;
    private final ICraftingCallback callback;
    private boolean running;
    private boolean done;
    private int time;
    private int incTime;
    
    private World wrapWorld(final World w) {
        return w;
    }
    
    public CraftingJob(final World w, final IGrid grid, final IActionSource actionSrc, final IAEItemStack what, final ICraftingCallback callback) {
        this.crafting = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.missing = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.opsAndMultiplier = new HashMap<String, TwoIntegers>();
        this.monitor = new Object();
        this.watch = Stopwatch.createUnstarted();
        this.simulate = false;
        this.bytes = 0L;
        this.running = false;
        this.done = false;
        this.time = 5;
        this.incTime = Integer.MAX_VALUE;
        this.world = this.wrapWorld(w);
        this.output = what.copy();
        this.actionSrc = actionSrc;
        this.callback = callback;
        final ICraftingGrid cc = grid.getCache(ICraftingGrid.class);
        final IStorageGrid sg = grid.getCache(IStorageGrid.class);
        this.original = new MECraftingInventory(sg.getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)), actionSrc, false, false, false);
        this.setTree(this.getCraftingTree(cc, what));
        this.availableCheck = null;
    }
    
    private CraftingTreeNode getCraftingTree(final ICraftingGrid cc, final IAEItemStack what) {
        return new CraftingTreeNode(cc, this, what, null, -1, 0);
    }
    
    void refund(final IAEItemStack o) {
        this.availableCheck.injectItems(o, Actionable.MODULATE, this.actionSrc);
    }
    
    IAEItemStack checkUse(final IAEItemStack available) {
        return this.availableCheck.extractItems(available, Actionable.MODULATE, this.actionSrc);
    }
    
    public void writeToNBT(final NBTTagCompound out) {
    }
    
    void addTask(IAEItemStack what, final long crafts, final ICraftingPatternDetails details, final int depth) {
        if (crafts > 0L) {
            what = what.copy();
            what.setStackSize(what.getStackSize() * crafts);
            this.crafting.add(what);
        }
    }
    
    void addMissing(IAEItemStack what) {
        what = what.copy();
        this.missing.add(what);
    }
    
    @Override
    public void run() {
        try {
            try {
                TickHandler.INSTANCE.registerCraftingSimulation(this.world, this);
                this.handlePausing();
                final Stopwatch timer = Stopwatch.createStarted();
                final MECraftingInventory craftingInventory = new MECraftingInventory(this.original, true, false, true);
                craftingInventory.ignore(this.output);
                this.availableCheck = new MECraftingInventory(this.original, false, false, false);
                this.getTree().request(craftingInventory, this.output.getStackSize(), this.actionSrc);
                this.getTree().dive(this);
                for (final String s : this.opsAndMultiplier.keySet()) {
                    final TwoIntegers ti = this.opsAndMultiplier.get(s);
                    AELog.crafting(s + " * " + 0L + " = " + 0L * 0L, new Object[0]);
                }
                this.logCraftingJob("real", timer);
            }
            catch (final CraftBranchFailure e) {
                this.simulate = true;
                try {
                    final Stopwatch timer2 = Stopwatch.createStarted();
                    final MECraftingInventory craftingInventory2 = new MECraftingInventory(this.original, true, false, true);
                    craftingInventory2.ignore(this.output);
                    this.availableCheck = new MECraftingInventory(this.original, false, false, false);
                    this.getTree().setSimulate();
                    this.getTree().request(craftingInventory2, this.output.getStackSize(), this.actionSrc);
                    this.getTree().dive(this);
                    for (final String s2 : this.opsAndMultiplier.keySet()) {
                        final TwoIntegers ti2 = this.opsAndMultiplier.get(s2);
                        AELog.crafting(s2 + " * " + 0L + " = " + 0L * 0L, new Object[0]);
                    }
                    this.logCraftingJob("simulate", timer2);
                }
                catch (final CraftBranchFailure e2) {
                    AELog.debug(e2);
                }
                catch (final CraftingCalculationFailure f) {
                    AELog.debug(f);
                }
                catch (final InterruptedException e3) {
                    AELog.crafting("Crafting calculation canceled.", new Object[0]);
                    this.finish();
                    return;
                }
            }
            catch (final CraftingCalculationFailure f2) {
                AELog.debug(f2);
            }
            catch (final InterruptedException e4) {
                AELog.crafting("Crafting calculation canceled.", new Object[0]);
                this.finish();
                return;
            }
            AELog.craftingDebug("crafting job now done", new Object[0]);
        }
        catch (final Throwable t) {
            this.finish();
            throw new IllegalStateException(t);
        }
        this.finish();
    }
    
    void handlePausing() throws InterruptedException {
        if (this.incTime > 100) {
            this.incTime = 0;
            synchronized (this.monitor) {
                if (this.watch.elapsed(TimeUnit.MICROSECONDS) > this.time) {
                    this.running = false;
                    this.watch.stop();
                    this.monitor.notify();
                }
                if (!this.running) {
                    AELog.craftingDebug("crafting job will now sleep", new Object[0]);
                    while (!this.running) {
                        this.monitor.wait();
                    }
                    AELog.craftingDebug("crafting job now active", new Object[0]);
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }
        ++this.incTime;
    }
    
    private void finish() {
        if (this.callback != null) {
            this.callback.calculationComplete(this);
        }
        this.availableCheck = null;
        synchronized (this.monitor) {
            this.running = false;
            this.done = true;
            this.monitor.notify();
        }
    }
    
    @Override
    public boolean isSimulation() {
        return this.simulate;
    }
    
    @Override
    public long getByteTotal() {
        return this.bytes;
    }
    
    @Override
    public void populatePlan(final IItemList<IAEItemStack> plan) {
        if (this.getTree() != null) {
            this.getTree().getPlan(plan);
        }
    }
    
    @Override
    public IAEItemStack getOutput() {
        return this.output;
    }
    
    public boolean isDone() {
        return this.done;
    }
    
    World getWorld() {
        return this.world;
    }
    
    public boolean simulateFor(final int milli) {
        this.time = milli;
        synchronized (this.monitor) {
            if (this.done) {
                return false;
            }
            this.watch.reset();
            this.watch.start();
            this.running = true;
            AELog.craftingDebug("main thread is now going to sleep", new Object[0]);
            this.monitor.notify();
            while (this.running) {
                try {
                    this.monitor.wait();
                }
                catch (final InterruptedException ex) {}
            }
            AELog.craftingDebug("main thread is now active", new Object[0]);
        }
        return true;
    }
    
    void addBytes(final long crafts) {
        this.bytes += crafts;
    }
    
    public CraftingTreeNode getTree() {
        return this.tree;
    }
    
    private void setTree(final CraftingTreeNode tree) {
        this.tree = tree;
    }
    
    private void logCraftingJob(final String type, final Stopwatch timer) {
        if (AELog.isCraftingLogEnabled()) {
            final String itemToOutput = this.output.toString();
            final long elapsedTime = timer.elapsed(TimeUnit.MILLISECONDS);
            String actionSource;
            if (this.actionSrc.player().isPresent()) {
                final EntityPlayer player = this.actionSrc.player().get();
                actionSource = player.toString();
            }
            else if (this.actionSrc.machine().isPresent()) {
                final IActionHost machineSource = this.actionSrc.machine().get();
                final IGridNode actionableNode = machineSource.getActionableNode();
                final IGridHost machine = actionableNode.getMachine();
                final DimensionalCoord location = actionableNode.getGridBlock().getLocation();
                actionSource = String.format("Machine[object=%s, %s]", machine, location);
            }
            else {
                actionSource = "[unknown source]";
            }
            AELog.crafting("CraftingJob (%s) issued by %s requesting [%s] using %s bytes took %s ms", type, actionSource, itemToOutput, this.bytes, elapsedTime);
        }
    }
    
    private static class TwoIntegers
    {
        private final long perOp = 0L;
        private final long times = 0L;
    }
}
