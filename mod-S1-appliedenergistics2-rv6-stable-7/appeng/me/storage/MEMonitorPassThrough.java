// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import java.util.Iterator;
import java.util.Map;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.util.Platform;
import appeng.api.storage.data.IItemList;
import appeng.util.inv.ItemListIgnoreCrafting;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.security.IActionSource;
import java.util.HashMap;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;

public class MEMonitorPassThrough<T extends IAEStack<T>> extends MEPassThrough<T> implements IMEMonitor<T>, IMEMonitorHandlerReceiver<T>
{
    private final HashMap<IMEMonitorHandlerReceiver<T>, Object> listeners;
    private IActionSource changeSource;
    private IMEMonitor<T> monitor;
    
    public MEMonitorPassThrough(final IMEInventory<T> i, final IStorageChannel channel) {
        super(i, channel);
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<T>, Object>();
        if (i instanceof IMEMonitor) {
            this.monitor = (IMEMonitor)i;
        }
    }
    
    @Override
    public void setInternal(final IMEInventory<T> i) {
        if (this.monitor != null) {
            this.monitor.removeListener(this);
        }
        this.monitor = null;
        final IItemList<T> before = (this.getInternal() == null) ? this.getWrappedChannel().createList() : this.getInternal().getAvailableItems(new ItemListIgnoreCrafting<T>(this.getWrappedChannel().createList()));
        super.setInternal(i);
        if (i instanceof IMEMonitor) {
            this.monitor = (IMEMonitor)i;
        }
        final IItemList<T> after = (this.getInternal() == null) ? this.getWrappedChannel().createList() : this.getInternal().getAvailableItems(new ItemListIgnoreCrafting<T>(this.getWrappedChannel().createList()));
        if (this.monitor != null) {
            this.monitor.addListener(this, this.monitor);
        }
        Platform.postListChanges(before, after, this, this.getChangeSource());
    }
    
    @Override
    public IItemList<T> getAvailableItems(final IItemList out) {
        super.getAvailableItems(new ItemListIgnoreCrafting(out));
        return out;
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
    public IItemList<T> getStorageList() {
        if (this.monitor == null) {
            final IItemList<T> out = this.getWrappedChannel().createList();
            this.getInternal().getAvailableItems(new ItemListIgnoreCrafting<T>(out));
            return out;
        }
        return this.monitor.getStorageList();
    }
    
    @Override
    public boolean isValid(final Object verificationToken) {
        return verificationToken == this.monitor;
    }
    
    @Override
    public void postChange(final IBaseMonitor<T> monitor, final Iterable<T> change, final IActionSource source) {
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<T>, Object>> i = this.listeners.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<T>, Object> e = i.next();
            final IMEMonitorHandlerReceiver<T> receiver = e.getKey();
            if (receiver.isValid(e.getValue())) {
                receiver.postChange(this, change, source);
            }
            else {
                i.remove();
            }
        }
    }
    
    @Override
    public void onListUpdate() {
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<T>, Object>> i = this.listeners.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<T>, Object> e = i.next();
            final IMEMonitorHandlerReceiver<T> receiver = e.getKey();
            if (receiver.isValid(e.getValue())) {
                receiver.onListUpdate();
            }
            else {
                i.remove();
            }
        }
    }
    
    private IActionSource getChangeSource() {
        return this.changeSource;
    }
    
    public void setChangeSource(final IActionSource changeSource) {
        this.changeSource = changeSource;
    }
}
