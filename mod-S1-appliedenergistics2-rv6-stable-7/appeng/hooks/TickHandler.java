// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

import appeng.core.sync.packets.PacketPaintedEntity;
import appeng.api.util.AEColor;
import java.util.HashSet;
import java.util.Set;
import appeng.core.AELog;
import java.util.concurrent.TimeUnit;
import com.google.common.base.Stopwatch;
import java.util.Collection;
import appeng.core.AEConfig;
import appeng.core.AppEng;
import appeng.api.AEApi;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import appeng.api.networking.IGridNode;
import java.util.ArrayList;
import net.minecraftforge.event.world.WorldEvent;
import appeng.me.Grid;
import appeng.tile.AEBaseTile;
import appeng.util.Platform;
import com.google.common.collect.LinkedListMultimap;
import java.util.ArrayDeque;
import appeng.api.parts.CableRenderMode;
import java.util.HashMap;
import java.util.WeakHashMap;
import appeng.crafting.CraftingJob;
import net.minecraft.world.World;
import com.google.common.collect.Multimap;
import appeng.util.IWorldCallable;
import java.util.Queue;

public class TickHandler
{
    public static final TickHandler INSTANCE;
    private final Queue<IWorldCallable<?>> serverQueue;
    private final Multimap<World, CraftingJob> craftingJobs;
    private final WeakHashMap<World, Queue<IWorldCallable<?>>> callQueue;
    private final HandlerRep server;
    private final HandlerRep client;
    private final HashMap<Integer, PlayerColor> cliPlayerColors;
    private final HashMap<Integer, PlayerColor> srvPlayerColors;
    private CableRenderMode crm;
    
    public TickHandler() {
        this.serverQueue = new ArrayDeque<IWorldCallable<?>>();
        this.craftingJobs = (Multimap<World, CraftingJob>)LinkedListMultimap.create();
        this.callQueue = new WeakHashMap<World, Queue<IWorldCallable<?>>>();
        this.server = new HandlerRep();
        this.client = new HandlerRep();
        this.cliPlayerColors = new HashMap<Integer, PlayerColor>();
        this.srvPlayerColors = new HashMap<Integer, PlayerColor>();
        this.crm = CableRenderMode.STANDARD;
    }
    
    public HashMap<Integer, PlayerColor> getPlayerColors() {
        if (Platform.isServer()) {
            return this.srvPlayerColors;
        }
        return this.cliPlayerColors;
    }
    
    public void addCallable(final World w, final IWorldCallable<?> c) {
        if (w == null) {
            this.serverQueue.add(c);
        }
        else {
            Queue<IWorldCallable<?>> queue = this.callQueue.get(w);
            if (queue == null) {
                queue = new ArrayDeque<IWorldCallable<?>>();
                this.callQueue.put(w, queue);
            }
            queue.add(c);
        }
    }
    
    public void addInit(final AEBaseTile tile) {
        if (Platform.isServer()) {
            this.getRepo().tiles.add(tile);
        }
    }
    
    private HandlerRep getRepo() {
        if (Platform.isServer()) {
            return this.server;
        }
        return this.client;
    }
    
    public void addNetwork(final Grid grid) {
        if (Platform.isServer()) {
            this.getRepo().addNetwork(grid);
        }
    }
    
    public void removeNetwork(final Grid grid) {
        if (Platform.isServer()) {
            this.getRepo().removeNetwork(grid);
        }
    }
    
    public Iterable<Grid> getGridList() {
        return this.getRepo().networks;
    }
    
    public void shutdown() {
        this.getRepo().clear();
    }
    
    @SubscribeEvent
    public void unloadWorld(final WorldEvent.Unload ev) {
        if (Platform.isServer()) {
            final List<IGridNode> toDestroy = new ArrayList<IGridNode>();
            this.getRepo().updateNetworks();
            for (final Grid g : this.getRepo().networks) {
                for (final IGridNode n : g.getNodes()) {
                    if (n.getWorld() == ev.getWorld()) {
                        toDestroy.add(n);
                    }
                }
            }
            for (final IGridNode n2 : toDestroy) {
                n2.destroy();
            }
        }
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent ev) {
        if (ev.type == TickEvent.Type.CLIENT && ev.phase == TickEvent.Phase.START) {
            this.tickColors(this.cliPlayerColors);
            final CableRenderMode currentMode = AEApi.instance().partHelper().getCableRenderMode();
            if (currentMode != this.crm) {
                this.crm = currentMode;
                AppEng.proxy.triggerUpdates();
            }
        }
        if (ev.type == TickEvent.Type.WORLD && ev.phase == TickEvent.Phase.END) {
            final TickEvent.WorldTickEvent wte = (TickEvent.WorldTickEvent)ev;
            synchronized (this.craftingJobs) {
                final Collection<CraftingJob> jobSet = this.craftingJobs.get((Object)wte.world);
                if (!jobSet.isEmpty()) {
                    final int simTime = Math.max(1, AEConfig.instance().getCraftingCalculationTimePerTick() / jobSet.size());
                    final Iterator<CraftingJob> i = jobSet.iterator();
                    while (i.hasNext()) {
                        final CraftingJob cj = i.next();
                        if (!cj.simulateFor(simTime)) {
                            i.remove();
                        }
                    }
                }
            }
        }
        else if (ev.type == TickEvent.Type.SERVER && ev.phase == TickEvent.Phase.END) {
            this.tickColors(this.srvPlayerColors);
            final HandlerRep repo = this.getRepo();
            while (!repo.tiles.isEmpty()) {
                final AEBaseTile bt = repo.tiles.poll();
                if (!bt.func_145837_r()) {
                    bt.onReady();
                }
            }
            this.getRepo().updateNetworks();
            for (final Grid g : this.getRepo().networks) {
                g.update();
            }
            this.processQueue(this.serverQueue, null);
        }
        if (ev.type == TickEvent.Type.WORLD && ev.phase == TickEvent.Phase.START) {
            final World world = ((TickEvent.WorldTickEvent)ev).world;
            final Queue<IWorldCallable<?>> queue = this.callQueue.get(world);
            this.processQueue(queue, world);
        }
    }
    
    private void tickColors(final HashMap<Integer, PlayerColor> playerSet) {
        final Iterator<PlayerColor> i = playerSet.values().iterator();
        while (i.hasNext()) {
            final PlayerColor pc = i.next();
            if (pc.ticksLeft <= 0) {
                i.remove();
            }
            pc.ticksLeft--;
        }
    }
    
    private void processQueue(final Queue<IWorldCallable<?>> queue, final World world) {
        if (queue == null) {
            return;
        }
        final Stopwatch sw = Stopwatch.createStarted();
        IWorldCallable<?> c = null;
        while ((c = queue.poll()) != null) {
            try {
                c.call(world);
                if (sw.elapsed(TimeUnit.MILLISECONDS) > 50L) {
                    break;
                }
                continue;
            }
            catch (final Exception e) {
                AELog.debug(e);
            }
        }
    }
    
    public void registerCraftingSimulation(final World world, final CraftingJob craftingJob) {
        synchronized (this.craftingJobs) {
            this.craftingJobs.put((Object)world, (Object)craftingJob);
        }
    }
    
    static {
        INSTANCE = new TickHandler();
    }
    
    private static class HandlerRep
    {
        private Queue<AEBaseTile> tiles;
        private Set<Grid> networks;
        private Set<Grid> toAdd;
        private Set<Grid> toRemove;
        
        private HandlerRep() {
            this.tiles = new ArrayDeque<AEBaseTile>();
            this.networks = new HashSet<Grid>();
            this.toAdd = new HashSet<Grid>();
            this.toRemove = new HashSet<Grid>();
        }
        
        private void clear() {
            this.tiles = new ArrayDeque<AEBaseTile>();
            this.networks = new HashSet<Grid>();
            this.toAdd = new HashSet<Grid>();
            this.toRemove = new HashSet<Grid>();
        }
        
        private synchronized void addNetwork(final Grid g) {
            this.toAdd.add(g);
            this.toRemove.remove(g);
        }
        
        private synchronized void removeNetwork(final Grid g) {
            this.toRemove.add(g);
            this.toAdd.remove(g);
        }
        
        private synchronized void updateNetworks() {
            this.networks.removeAll(this.toRemove);
            this.toRemove.clear();
            this.networks.addAll(this.toAdd);
            this.toAdd.clear();
        }
    }
    
    public static class PlayerColor
    {
        public final AEColor myColor;
        private final int myEntity;
        private int ticksLeft;
        
        public PlayerColor(final int id, final AEColor col, final int ticks) {
            this.myEntity = id;
            this.myColor = col;
            this.ticksLeft = ticks;
        }
        
        public PacketPaintedEntity getPacket() {
            return new PacketPaintedEntity(this.myEntity, this.myColor, this.ticksLeft);
        }
    }
}
