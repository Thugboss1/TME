// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import appeng.api.networking.IGridStorage;
import appeng.api.networking.ticking.TickingRequest;
import com.google.common.base.Preconditions;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.IGridHost;
import net.minecraft.crash.CrashReportCategory;
import appeng.api.networking.ticking.TickRateModulation;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import java.util.PriorityQueue;
import appeng.me.cache.helpers.TickTracker;
import appeng.api.networking.IGridNode;
import java.util.HashMap;
import appeng.api.networking.IGrid;
import appeng.api.networking.ticking.ITickManager;

public class TickManagerCache implements ITickManager
{
    private final IGrid myGrid;
    private final HashMap<IGridNode, TickTracker> alertable;
    private final HashMap<IGridNode, TickTracker> sleeping;
    private final HashMap<IGridNode, TickTracker> awake;
    private final PriorityQueue<TickTracker> upcomingTicks;
    private long currentTick;
    
    public TickManagerCache(final IGrid g) {
        this.alertable = new HashMap<IGridNode, TickTracker>();
        this.sleeping = new HashMap<IGridNode, TickTracker>();
        this.awake = new HashMap<IGridNode, TickTracker>();
        this.upcomingTicks = new PriorityQueue<TickTracker>();
        this.currentTick = 0L;
        this.myGrid = g;
    }
    
    public long getCurrentTick() {
        return this.currentTick;
    }
    
    public long getAvgNanoTime(final IGridNode node) {
        TickTracker tt = this.awake.get(node);
        if (tt == null) {
            tt = this.sleeping.get(node);
        }
        if (tt == null) {
            return -1L;
        }
        return tt.getAvgNanos();
    }
    
    @Override
    public void onUpdateTick() {
        TickTracker tt = null;
        try {
            ++this.currentTick;
            while (!this.upcomingTicks.isEmpty()) {
                tt = this.upcomingTicks.peek();
                final int diff = (int)(this.currentTick - tt.getLastTick());
                if (diff < tt.getCurrentRate()) {
                    return;
                }
                this.upcomingTicks.poll();
                final TickRateModulation mod = tt.getGridTickable().tickingRequest(tt.getNode(), diff);
                switch (mod) {
                    case FASTER: {
                        tt.setRate(tt.getCurrentRate() - 2);
                        break;
                    }
                    case IDLE: {
                        tt.setRate(tt.getRequest().maxTickRate);
                    }
                    case SLEEP: {
                        this.sleepDevice(tt.getNode());
                        break;
                    }
                    case SLOWER: {
                        tt.setRate(tt.getCurrentRate() + 1);
                        break;
                    }
                    case URGENT: {
                        tt.setRate(0);
                        break;
                    }
                }
                if (!this.awake.containsKey(tt.getNode())) {
                    continue;
                }
                this.addToQueue(tt);
            }
        }
        catch (final Throwable t) {
            final CrashReport crashreport = CrashReport.func_85055_a(t, "Ticking GridNode");
            final CrashReportCategory crashreportcategory = crashreport.func_85058_a(tt.getGridTickable().getClass().getSimpleName() + " being ticked.");
            tt.addEntityCrashInfo(crashreportcategory);
            throw new ReportedException(crashreport);
        }
    }
    
    private void addToQueue(final TickTracker tt) {
        tt.setLastTick(this.currentTick);
        this.upcomingTicks.add(tt);
    }
    
    @Override
    public void removeNode(final IGridNode gridNode, final IGridHost machine) {
        if (machine instanceof IGridTickable) {
            this.alertable.remove(gridNode);
            this.sleeping.remove(gridNode);
            this.awake.remove(gridNode);
        }
    }
    
    @Override
    public void addNode(final IGridNode gridNode, final IGridHost machine) {
        if (machine instanceof IGridTickable) {
            final IGridTickable tickable = (IGridTickable)machine;
            final TickingRequest tr = tickable.getTickingRequest(gridNode);
            Preconditions.checkNotNull((Object)tr);
            final TickTracker tt = new TickTracker(tr, gridNode, (IGridTickable)machine, this.currentTick, this);
            if (tr.canBeAlerted) {
                this.alertable.put(gridNode, tt);
            }
            if (tr.isSleeping) {
                this.sleeping.put(gridNode, tt);
            }
            else {
                this.awake.put(gridNode, tt);
                this.addToQueue(tt);
            }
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
    
    @Override
    public boolean alertDevice(final IGridNode node) {
        Preconditions.checkNotNull((Object)node);
        final TickTracker tt = this.alertable.get(node);
        if (tt == null) {
            return false;
        }
        this.sleeping.remove(node);
        this.awake.put(node, tt);
        tt.setLastTick(tt.getLastTick() - tt.getRequest().maxTickRate);
        tt.setCurrentRate(tt.getRequest().minTickRate);
        this.upcomingTicks.remove(tt);
        this.upcomingTicks.add(tt);
        return true;
    }
    
    @Override
    public boolean sleepDevice(final IGridNode node) {
        Preconditions.checkNotNull((Object)node);
        if (this.awake.containsKey(node)) {
            final TickTracker gt = this.awake.get(node);
            this.awake.remove(node);
            this.sleeping.put(node, gt);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean wakeDevice(final IGridNode node) {
        Preconditions.checkNotNull((Object)node);
        if (this.sleeping.containsKey(node)) {
            final TickTracker gt = this.sleeping.get(node);
            this.sleeping.remove(node);
            this.awake.put(node, gt);
            this.addToQueue(gt);
            return true;
        }
        return false;
    }
}
