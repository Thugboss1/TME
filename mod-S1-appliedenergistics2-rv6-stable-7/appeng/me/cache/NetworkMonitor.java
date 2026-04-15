// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache;

import com.google.common.collect.Queues;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkStorageEvent;
import java.util.Collection;
import appeng.me.storage.ItemWatcher;
import appeng.api.networking.storage.IBaseMonitor;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import javax.annotation.Nullable;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.config.AccessRestriction;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import java.util.HashMap;
import javax.annotation.Nonnegative;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.Map;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IStorageChannel;
import javax.annotation.Nonnull;
import java.util.Deque;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;

public class NetworkMonitor<T extends IAEStack<T>> implements IMEMonitor<T>
{
    @Nonnull
    private static final Deque<NetworkMonitor<?>> GLOBAL_DEPTH;
    @Nonnull
    private final GridStorageCache myGridCache;
    @Nonnull
    private final IStorageChannel<T> myChannel;
    @Nonnull
    private final IItemList<T> cachedList;
    @Nonnull
    private final Map<IMEMonitorHandlerReceiver<T>, Object> listeners;
    private boolean sendEvent;
    private boolean hasChanged;
    @Nonnegative
    private int localDepthSemaphore;
    
    public NetworkMonitor(final GridStorageCache cache, final IStorageChannel<T> chan) {
        this.sendEvent = false;
        this.hasChanged = false;
        this.localDepthSemaphore = 0;
        this.myGridCache = cache;
        this.myChannel = chan;
        this.cachedList = chan.createList();
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<T>, Object>();
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<T> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public boolean canAccept(final T input) {
        return this.getHandler().canAccept(input);
    }
    
    @Override
    public T extractItems(final T request, final Actionable mode, final IActionSource src) {
        if (mode == Actionable.SIMULATE) {
            return this.getHandler().extractItems(request, mode, src);
        }
        ++this.localDepthSemaphore;
        final T leftover = this.getHandler().extractItems(request, mode, src);
        --this.localDepthSemaphore;
        if (this.localDepthSemaphore == 0) {
            this.monitorDifference(((IAEStack<IAEStack<T>>)request).copy(), leftover, true, src);
        }
        return leftover;
    }
    
    @Override
    public AccessRestriction getAccess() {
        return this.getHandler().getAccess();
    }
    
    @Override
    public IItemList<T> getAvailableItems(final IItemList<T> out) {
        return this.getHandler().getAvailableItems(out);
    }
    
    @Override
    public IStorageChannel<T> getChannel() {
        return this.getHandler().getChannel();
    }
    
    @Override
    public int getPriority() {
        return this.getHandler().getPriority();
    }
    
    @Override
    public int getSlot() {
        return this.getHandler().getSlot();
    }
    
    @Nonnull
    @Override
    public IItemList<T> getStorageList() {
        if (this.hasChanged) {
            this.hasChanged = false;
            this.cachedList.resetStatus();
            return this.getAvailableItems(this.cachedList);
        }
        return this.cachedList;
    }
    
    @Override
    public T injectItems(final T input, final Actionable mode, final IActionSource src) {
        if (mode == Actionable.SIMULATE) {
            return this.getHandler().injectItems(input, mode, src);
        }
        ++this.localDepthSemaphore;
        final T leftover = this.getHandler().injectItems(input, mode, src);
        --this.localDepthSemaphore;
        if (this.localDepthSemaphore == 0) {
            this.monitorDifference(((IAEStack<IAEStack<T>>)input).copy(), leftover, false, src);
        }
        return leftover;
    }
    
    @Override
    public boolean isPrioritized(final T input) {
        return this.getHandler().isPrioritized(input);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<T> l) {
        this.listeners.remove(l);
    }
    
    @Override
    public boolean validForPass(final int i) {
        return this.getHandler().validForPass(i);
    }
    
    @Nullable
    private IMEInventoryHandler<T> getHandler() {
        return this.myGridCache.getInventoryHandler(this.myChannel);
    }
    
    private Iterator<Map.Entry<IMEMonitorHandlerReceiver<T>, Object>> getListeners() {
        return this.listeners.entrySet().iterator();
    }
    
    private T monitorDifference(final IAEStack<T> original, final T leftOvers, final boolean extraction, final IActionSource src) {
        final T diff = original.copy();
        if (extraction) {
            diff.setStackSize((leftOvers == null) ? 0L : (-leftOvers.getStackSize()));
        }
        else if (leftOvers != null) {
            diff.decStackSize(leftOvers.getStackSize());
        }
        if (diff.getStackSize() != 0L) {
            this.postChangesToListeners((Iterable<T>)ImmutableList.of((Object)diff), src);
        }
        return leftOvers;
    }
    
    private void notifyListenersOfChange(final Iterable<T> diff, final IActionSource src) {
        this.hasChanged = true;
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<T>, Object>> i = this.getListeners();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<T>, Object> o = i.next();
            final IMEMonitorHandlerReceiver<T> receiver = o.getKey();
            if (receiver.isValid(o.getValue())) {
                receiver.postChange(this, diff, src);
            }
            else {
                i.remove();
            }
        }
    }
    
    private void postChangesToListeners(final Iterable<T> changes, final IActionSource src) {
        this.postChange(true, changes, src);
    }
    
    protected void postChange(final boolean add, final Iterable<T> changes, final IActionSource src) {
        if (this.localDepthSemaphore > 0 || NetworkMonitor.GLOBAL_DEPTH.contains(this)) {
            return;
        }
        NetworkMonitor.GLOBAL_DEPTH.push(this);
        ++this.localDepthSemaphore;
        this.sendEvent = true;
        this.notifyListenersOfChange(changes, src);
        for (T difference : changes) {
            final T changedItem = difference;
            if (!add && changedItem != null) {
                difference = changedItem.copy();
                difference.setStackSize(-changedItem.getStackSize());
            }
            if (this.myGridCache.getInterestManager().containsKey(changedItem)) {
                final Collection<ItemWatcher> list = this.myGridCache.getInterestManager().get(changedItem);
                if (list.isEmpty()) {
                    continue;
                }
                IAEStack<T> fullStack = this.getStorageList().findPrecise(changedItem);
                if (fullStack == null) {
                    fullStack = ((IAEStack<IAEStack<T>>)changedItem).copy();
                    fullStack.setStackSize(0L);
                }
                this.myGridCache.getInterestManager().enableTransactions();
                for (final ItemWatcher iw : list) {
                    iw.getHost().onStackChange(this.getStorageList(), fullStack, difference, src, this.getChannel());
                }
                this.myGridCache.getInterestManager().disableTransactions();
            }
        }
        final NetworkMonitor<?> last = NetworkMonitor.GLOBAL_DEPTH.pop();
        --this.localDepthSemaphore;
        if (last != this) {
            throw new IllegalStateException("Invalid Access to Networked Storage API detected.");
        }
    }
    
    void forceUpdate() {
        this.hasChanged = true;
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<T>, Object>> i = this.getListeners();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<T>, Object> o = i.next();
            final IMEMonitorHandlerReceiver<T> receiver = o.getKey();
            if (receiver.isValid(o.getValue())) {
                receiver.onListUpdate();
            }
            else {
                i.remove();
            }
        }
    }
    
    void onTick() {
        if (this.sendEvent) {
            this.sendEvent = false;
            this.myGridCache.getGrid().postEvent(new MENetworkStorageEvent(this, this.myChannel));
        }
    }
    
    static {
        GLOBAL_DEPTH = Queues.newArrayDeque();
    }
}
