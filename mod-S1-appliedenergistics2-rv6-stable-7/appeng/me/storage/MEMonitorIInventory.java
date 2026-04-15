// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.storage.data.IAEStack;
import appeng.api.config.AccessRestriction;
import appeng.api.networking.storage.IBaseMonitor;
import java.util.Map;
import appeng.util.Platform;
import java.util.Iterator;
import java.util.List;
import appeng.util.inv.ItemSlot;
import java.util.ArrayList;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.storage.IStorageChannel;
import appeng.util.inv.IInventoryDestination;
import net.minecraft.item.ItemStack;
import appeng.api.config.Actionable;
import java.util.concurrent.ConcurrentSkipListMap;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.config.StorageFilter;
import appeng.api.networking.security.IActionSource;
import java.util.NavigableMap;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.HashMap;
import appeng.api.storage.data.IItemList;
import appeng.util.InventoryAdaptor;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitor;

public class MEMonitorIInventory implements IMEMonitor<IAEItemStack>, ITickingMonitor
{
    private final InventoryAdaptor adaptor;
    private final IItemList<IAEItemStack> list;
    private final HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object> listeners;
    private final NavigableMap<Integer, CachedItemStack> memory;
    private IActionSource mySource;
    private StorageFilter mode;
    
    public MEMonitorIInventory(final InventoryAdaptor adaptor) {
        this.list = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object>();
        this.mode = StorageFilter.EXTRACTABLE_ONLY;
        this.adaptor = adaptor;
        this.memory = new ConcurrentSkipListMap<Integer, CachedItemStack>();
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEItemStack> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEItemStack> l) {
        this.listeners.remove(l);
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable type, final IActionSource src) {
        ItemStack out = ItemStack.field_190927_a;
        if (type == Actionable.SIMULATE) {
            out = this.adaptor.simulateAdd(input.createItemStack());
        }
        else {
            out = this.adaptor.addItems(input.createItemStack());
        }
        if (type == Actionable.MODULATE) {
            this.onTick();
        }
        if (out.func_190926_b()) {
            return null;
        }
        final IAEItemStack o = input.copy();
        o.setStackSize(out.func_190916_E());
        return o;
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable type, final IActionSource src) {
        ItemStack out = ItemStack.field_190927_a;
        if (type == Actionable.SIMULATE) {
            out = this.adaptor.simulateRemove((int)request.getStackSize(), request.getDefinition(), null);
        }
        else {
            out = this.adaptor.removeItems((int)request.getStackSize(), request.getDefinition(), null);
        }
        if (out.func_190926_b()) {
            return null;
        }
        final IAEItemStack o = request.copy();
        o.setStackSize(out.func_190916_E());
        if (type == Actionable.MODULATE) {
            this.onTick();
        }
        return o;
    }
    
    @Override
    public IStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public TickRateModulation onTick() {
        final List<IAEItemStack> changes = new ArrayList<IAEItemStack>();
        this.list.resetStatus();
        int high = 0;
        boolean changed = false;
        for (final ItemSlot is : this.adaptor) {
            final CachedItemStack old = this.memory.get(is.getSlot());
            high = Math.max(high, is.getSlot());
            final ItemStack newIS = (!is.isExtractable() && this.getMode() == StorageFilter.EXTRACTABLE_ONLY) ? ItemStack.field_190927_a : is.getItemStack();
            final ItemStack oldIS = (old == null) ? ItemStack.field_190927_a : old.itemStack;
            if (this.isDifferent(newIS, oldIS)) {
                final CachedItemStack cis = new CachedItemStack(is.getItemStack());
                this.memory.put(is.getSlot(), cis);
                if (old != null && old.aeStack != null) {
                    old.aeStack.setStackSize(-old.aeStack.getStackSize());
                    changes.add(old.aeStack);
                }
                if (cis.aeStack != null) {
                    changes.add(cis.aeStack);
                    this.list.add(cis.aeStack);
                }
                changed = true;
            }
            else {
                final int newSize = newIS.func_190926_b() ? 0 : newIS.func_190916_E();
                final int diff = newSize - (oldIS.func_190926_b() ? 0 : oldIS.func_190916_E());
                final IAEItemStack stack = (old == null || old.aeStack == null) ? AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(newIS) : old.aeStack.copy();
                if (stack != null) {
                    stack.setStackSize(newSize);
                    this.list.add(stack);
                }
                if (diff == 0 || stack == null) {
                    continue;
                }
                final CachedItemStack cis2 = new CachedItemStack(is.getItemStack());
                this.memory.put(is.getSlot(), cis2);
                final IAEItemStack a = stack.copy();
                a.setStackSize(diff);
                changes.add(a);
                changed = true;
            }
        }
        final NavigableMap<Integer, CachedItemStack> end = this.memory.tailMap(high, false);
        if (!end.isEmpty()) {
            for (final CachedItemStack cis3 : end.values()) {
                if (cis3 != null && cis3.aeStack != null) {
                    final IAEItemStack a2 = cis3.aeStack.copy();
                    a2.setStackSize(-a2.getStackSize());
                    changes.add(a2);
                    changed = true;
                }
            }
            end.clear();
        }
        if (!changes.isEmpty()) {
            this.postDifference(changes);
        }
        return changed ? TickRateModulation.URGENT : TickRateModulation.SLOWER;
    }
    
    private boolean isDifferent(final ItemStack a, final ItemStack b) {
        return (a != b || !b.func_190926_b()) && ((a.func_190926_b() && !b.func_190926_b()) || (!a.func_190926_b() && b.func_190926_b()) || !Platform.itemComparisons().isSameItem(a, b));
    }
    
    private void postDifference(final Iterable<IAEItemStack> a) {
        if (a != null) {
            final Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object>> i = this.listeners.entrySet().iterator();
            while (i.hasNext()) {
                final Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object> l = i.next();
                final IMEMonitorHandlerReceiver<IAEItemStack> key = l.getKey();
                if (key.isValid(l.getValue())) {
                    key.postChange(this, a, this.getActionSource());
                }
                else {
                    i.remove();
                }
            }
        }
    }
    
    @Override
    public AccessRestriction getAccess() {
        return AccessRestriction.READ_WRITE;
    }
    
    @Override
    public boolean isPrioritized(final IAEItemStack input) {
        return false;
    }
    
    @Override
    public boolean canAccept(final IAEItemStack input) {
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
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList out) {
        for (final CachedItemStack is : this.memory.values()) {
            out.addStorage(is.aeStack);
        }
        return out;
    }
    
    @Override
    public IItemList<IAEItemStack> getStorageList() {
        return this.list;
    }
    
    private StorageFilter getMode() {
        return this.mode;
    }
    
    public void setMode(final StorageFilter mode) {
        this.mode = mode;
    }
    
    private IActionSource getActionSource() {
        return this.mySource;
    }
    
    @Override
    public void setActionSource(final IActionSource mySource) {
        this.mySource = mySource;
    }
    
    private static class CachedItemStack
    {
        private final ItemStack itemStack;
        private final IAEItemStack aeStack;
        
        public CachedItemStack(final ItemStack is) {
            if (is.func_190926_b()) {
                this.itemStack = ItemStack.field_190927_a;
                this.aeStack = null;
            }
            else {
                this.itemStack = is.func_77946_l();
                this.aeStack = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createStack(is);
            }
        }
    }
}
