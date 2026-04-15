// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.config.AccessRestriction;
import appeng.api.storage.data.IItemList;
import java.util.ArrayDeque;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridCache;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.networking.security.IActionHost;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import appeng.api.config.SecurityPermissions;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.List;
import java.util.NavigableMap;
import appeng.me.cache.SecurityCache;
import appeng.api.storage.IStorageChannel;
import java.util.Comparator;
import java.util.Deque;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.data.IAEStack;

public class NetworkInventoryHandler<T extends IAEStack<T>> implements IMEInventoryHandler<T>
{
    private static final ThreadLocal<Deque> DEPTH_MOD;
    private static final ThreadLocal<Deque> DEPTH_SIM;
    private static final Comparator<Integer> PRIORITY_SORTER;
    private static int currentPass;
    private final IStorageChannel<T> myChannel;
    private final SecurityCache security;
    private final NavigableMap<Integer, List<IMEInventoryHandler<T>>> priorityInventory;
    private int myPass;
    
    public NetworkInventoryHandler(final IStorageChannel<T> chan, final SecurityCache security) {
        this.myPass = 0;
        this.myChannel = chan;
        this.security = security;
        this.priorityInventory = new TreeMap<Integer, List<IMEInventoryHandler<T>>>(NetworkInventoryHandler.PRIORITY_SORTER);
    }
    
    public void addNewStorage(final IMEInventoryHandler<T> h) {
        final int priority = h.getPriority();
        List<IMEInventoryHandler<T>> list = this.priorityInventory.get(priority);
        if (list == null) {
            this.priorityInventory.put(priority, (ArrayList)(list = new ArrayList<IMEInventoryHandler<T>>()));
        }
        list.add(h);
    }
    
    @Override
    public T injectItems(T input, final Actionable type, final IActionSource src) {
        if (this.diveList(this, type)) {
            return input;
        }
        if (this.testPermission(src, SecurityPermissions.INJECT)) {
            this.surface(this, type);
            return input;
        }
        for (final List<IMEInventoryHandler<T>> invList : this.priorityInventory.values()) {
            IMEInventoryHandler<T> inv;
            for (Iterator<IMEInventoryHandler<T>> ii = invList.iterator(); ii.hasNext() && input != null; input = inv.injectItems(input, type, src)) {
                inv = ii.next();
                if (inv.validForPass(1) && inv.canAccept(input) && (inv.isPrioritized(input) || inv.extractItems(input, Actionable.SIMULATE, src) != null)) {}
            }
            for (Iterator<IMEInventoryHandler<T>> ii = invList.iterator(); ii.hasNext() && input != null; input = inv.injectItems(input, type, src)) {
                inv = ii.next();
                if (inv.validForPass(2) && inv.canAccept(input) && !inv.isPrioritized(input)) {}
            }
        }
        this.surface(this, type);
        return input;
    }
    
    private boolean diveList(final NetworkInventoryHandler<T> networkInventoryHandler, final Actionable type) {
        final Deque cDepth = this.getDepth(type);
        if (cDepth.contains(networkInventoryHandler)) {
            return true;
        }
        cDepth.push(this);
        return false;
    }
    
    private boolean testPermission(final IActionSource src, final SecurityPermissions permission) {
        if (src.player().isPresent()) {
            if (!this.security.hasPermission(src.player().get(), permission)) {
                return true;
            }
        }
        else if (src.machine().isPresent() && this.security.isAvailable()) {
            final IGridNode n = src.machine().get().getActionableNode();
            if (n == null) {
                return true;
            }
            final IGrid gn = n.getGrid();
            if (gn != this.security.getGrid()) {
                final ISecurityGrid sg = gn.getCache(ISecurityGrid.class);
                final int playerID = sg.getOwner();
                if (!this.security.hasPermission(playerID, permission)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void surface(final NetworkInventoryHandler<T> networkInventoryHandler, final Actionable type) {
        if (this.getDepth(type).pop() != this) {
            throw new IllegalStateException("Invalid Access to Networked Storage API detected.");
        }
    }
    
    private Deque getDepth(final Actionable type) {
        final ThreadLocal<Deque> depth = (type == Actionable.MODULATE) ? NetworkInventoryHandler.DEPTH_MOD : NetworkInventoryHandler.DEPTH_SIM;
        Deque s = depth.get();
        if (s == null) {
            depth.set(s = new ArrayDeque());
        }
        return s;
    }
    
    @Override
    public T extractItems(T request, final Actionable mode, final IActionSource src) {
        if (this.diveList(this, mode)) {
            return null;
        }
        if (this.testPermission(src, SecurityPermissions.EXTRACT)) {
            this.surface(this, mode);
            return null;
        }
        final Iterator<List<IMEInventoryHandler<T>>> i = this.priorityInventory.descendingMap().values().iterator();
        final T output = request.copy();
        request = request.copy();
        output.setStackSize(0L);
        final long req = request.getStackSize();
        while (i.hasNext()) {
            final List<IMEInventoryHandler<T>> invList = i.next();
            final Iterator<IMEInventoryHandler<T>> ii = invList.iterator();
            while (ii.hasNext() && output.getStackSize() < req) {
                final IMEInventoryHandler<T> inv = ii.next();
                request.setStackSize(req - output.getStackSize());
                output.add(inv.extractItems(request, mode, src));
            }
        }
        this.surface(this, mode);
        if (output.getStackSize() <= 0L) {
            return null;
        }
        return output;
    }
    
    @Override
    public IItemList<T> getAvailableItems(IItemList<T> out) {
        if (this.diveIteration(this, Actionable.SIMULATE)) {
            return out;
        }
        for (final List<IMEInventoryHandler<T>> i : this.priorityInventory.values()) {
            for (final IMEInventoryHandler<T> j : i) {
                out = j.getAvailableItems(out);
            }
        }
        this.surface(this, Actionable.SIMULATE);
        return out;
    }
    
    private boolean diveIteration(final NetworkInventoryHandler<T> networkInventoryHandler, final Actionable type) {
        final Deque cDepth = this.getDepth(type);
        if (cDepth.isEmpty()) {
            ++NetworkInventoryHandler.currentPass;
            this.myPass = NetworkInventoryHandler.currentPass;
        }
        else {
            if (NetworkInventoryHandler.currentPass == this.myPass) {
                return true;
            }
            this.myPass = NetworkInventoryHandler.currentPass;
        }
        cDepth.push(this);
        return false;
    }
    
    @Override
    public IStorageChannel<T> getChannel() {
        return this.myChannel;
    }
    
    @Override
    public AccessRestriction getAccess() {
        return AccessRestriction.READ_WRITE;
    }
    
    @Override
    public boolean isPrioritized(final T input) {
        return false;
    }
    
    @Override
    public boolean canAccept(final T input) {
        return true;
    }
    
    @Override
    public int getPriority() {
        return 0;
    }
    
    @Override
    public int getSlot() {
        return 0;
    }
    
    @Override
    public boolean validForPass(final int i) {
        return true;
    }
    
    static {
        DEPTH_MOD = new ThreadLocal<Deque>();
        DEPTH_SIM = new ThreadLocal<Deque>();
        PRIORITY_SORTER = ((o1, o2) -> Integer.compare(o2, o1));
        NetworkInventoryHandler.currentPass = 0;
    }
}
