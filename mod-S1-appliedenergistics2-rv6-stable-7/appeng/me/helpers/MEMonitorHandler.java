// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import appeng.api.config.AccessRestriction;
import java.util.Iterator;
import appeng.api.networking.storage.IBaseMonitor;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.HashMap;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;

public class MEMonitorHandler<T extends IAEStack<T>> implements IMEMonitor<T>
{
    private final IMEInventoryHandler<T> internalHandler;
    private final IItemList<T> cachedList;
    private final HashMap<IMEMonitorHandlerReceiver<T>, Object> listeners;
    protected boolean hasChanged;
    
    public MEMonitorHandler(final IMEInventoryHandler<T> t) {
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<T>, Object>();
        this.hasChanged = true;
        this.internalHandler = t;
        this.cachedList = t.getChannel().createList();
    }
    
    public MEMonitorHandler(final IMEInventoryHandler<T> t, final IStorageChannel<T> chan) {
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<T>, Object>();
        this.hasChanged = true;
        this.internalHandler = t;
        this.cachedList = chan.createList();
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<T> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<T> l) {
        this.listeners.remove(l);
    }
    
    @Override
    public T injectItems(final T input, final Actionable mode, final IActionSource src) {
        if (mode == Actionable.SIMULATE) {
            return this.getHandler().injectItems(input, mode, src);
        }
        return this.monitorDifference(input.copy(), this.getHandler().injectItems(input, mode, src), false, src);
    }
    
    protected IMEInventoryHandler<T> getHandler() {
        return this.internalHandler;
    }
    
    private T monitorDifference(final T original, final T leftOvers, final boolean extraction, final IActionSource src) {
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
    
    protected void postChangesToListeners(final Iterable<T> changes, final IActionSource src) {
        this.notifyListenersOfChange(changes, src);
    }
    
    protected void notifyListenersOfChange(final Iterable<T> diff, final IActionSource src) {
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
    
    protected Iterator<Map.Entry<IMEMonitorHandlerReceiver<T>, Object>> getListeners() {
        return this.listeners.entrySet().iterator();
    }
    
    @Override
    public T extractItems(final T request, final Actionable mode, final IActionSource src) {
        if (mode == Actionable.SIMULATE) {
            return this.getHandler().extractItems(request, mode, src);
        }
        return this.monitorDifference(request.copy(), this.getHandler().extractItems(request, mode, src), true, src);
    }
    
    @Override
    public IStorageChannel<T> getChannel() {
        return this.getHandler().getChannel();
    }
    
    @Override
    public AccessRestriction getAccess() {
        return this.getHandler().getAccess();
    }
    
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
    public boolean isPrioritized(final T input) {
        return this.getHandler().isPrioritized(input);
    }
    
    @Override
    public boolean canAccept(final T input) {
        return this.getHandler().canAccept(input);
    }
    
    @Override
    public IItemList<T> getAvailableItems(final IItemList<T> out) {
        return this.getHandler().getAvailableItems(out);
    }
    
    @Override
    public int getPriority() {
        return this.getHandler().getPriority();
    }
    
    @Override
    public int getSlot() {
        return this.getHandler().getSlot();
    }
    
    @Override
    public boolean validForPass(final int i) {
        return this.getHandler().validForPass(i);
    }
}
