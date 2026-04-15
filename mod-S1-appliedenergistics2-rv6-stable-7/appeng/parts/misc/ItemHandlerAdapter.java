// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.misc;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.Arrays;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import java.util.Iterator;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IItemList;
import java.util.List;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.AELog;
import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import appeng.util.item.AEItemStack;
import appeng.me.GridAccessException;
import appeng.api.config.Actionable;
import java.util.HashMap;
import appeng.me.helpers.IGridProxyable;
import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.Map;
import appeng.me.storage.ITickingMonitor;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEInventory;

class ItemHandlerAdapter implements IMEInventory<IAEItemStack>, IBaseMonitor<IAEItemStack>, ITickingMonitor
{
    private final Map<IMEMonitorHandlerReceiver<IAEItemStack>, Object> listeners;
    private IActionSource mySource;
    private final IItemHandler itemHandler;
    private final IGridProxyable proxyable;
    private final InventoryCache cache;
    
    ItemHandlerAdapter(final IItemHandler itemHandler, final IGridProxyable proxy) {
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object>();
        this.itemHandler = itemHandler;
        this.proxyable = proxy;
        this.cache = new InventoryCache(this.itemHandler);
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack iox, final Actionable type, final IActionSource src) {
        ItemStack remaining;
        final ItemStack orgInput = remaining = iox.createItemStack();
        final int slotCount = this.itemHandler.getSlots();
        final boolean simulate = type == Actionable.SIMULATE;
        for (int i = 0; i < slotCount && !remaining.func_190926_b(); remaining = this.itemHandler.insertItem(i, remaining, simulate), ++i) {}
        if (remaining == orgInput) {
            return iox;
        }
        if (type == Actionable.MODULATE) {
            try {
                this.proxyable.getProxy().getTick().alertDevice(this.proxyable.getProxy().getNode());
            }
            catch (final GridAccessException ex) {}
        }
        return AEItemStack.fromItemStack(remaining);
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable mode, final IActionSource src) {
        final ItemStack requestedItemStack = request.createItemStack();
        int remainingSize = requestedItemStack.func_190916_E();
        ItemStack gathered = ItemStack.field_190927_a;
        final boolean simulate = mode == Actionable.SIMULATE;
        for (int i = 0; i < this.itemHandler.getSlots(); ++i) {
            final ItemStack stackInInventorySlot = this.itemHandler.getStackInSlot(i);
            if (Platform.itemComparisons().isSameItem(stackInInventorySlot, requestedItemStack)) {
                final int stackSizeCurrentSlot = stackInInventorySlot.func_190916_E();
                int remainingCurrentSlot = Math.min(remainingSize, stackSizeCurrentSlot);
                ItemStack extracted;
                do {
                    extracted = this.itemHandler.extractItem(i, remainingCurrentSlot, simulate);
                    if (!extracted.func_190926_b()) {
                        if (extracted.func_190916_E() > remainingCurrentSlot) {
                            AELog.warn("Mod that provided item handler %s is broken. Returned %s items while only requesting %d.", this.itemHandler.getClass().getName(), extracted.toString(), remainingCurrentSlot);
                            extracted.func_190920_e(remainingCurrentSlot);
                        }
                        if (gathered.func_190926_b()) {
                            gathered = extracted.func_77946_l();
                        }
                        else {
                            gathered.func_190917_f(extracted.func_190916_E());
                        }
                        remainingCurrentSlot -= extracted.func_190916_E();
                    }
                } while (!extracted.func_190926_b() && remainingCurrentSlot > 0);
                remainingSize -= stackSizeCurrentSlot - remainingCurrentSlot;
                if (remainingSize <= 0) {
                    break;
                }
            }
        }
        if (!gathered.func_190926_b()) {
            if (mode == Actionable.MODULATE) {
                try {
                    this.proxyable.getProxy().getTick().alertDevice(this.proxyable.getProxy().getNode());
                }
                catch (final GridAccessException ex) {}
            }
            return AEItemStack.fromItemStack(gathered);
        }
        return null;
    }
    
    @Override
    public TickRateModulation onTick() {
        final List<IAEItemStack> changes = this.cache.update();
        if (!changes.isEmpty()) {
            this.postDifference(changes);
            return TickRateModulation.URGENT;
        }
        return TickRateModulation.SLOWER;
    }
    
    @Override
    public void setActionSource(final IActionSource mySource) {
        this.mySource = mySource;
    }
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList<IAEItemStack> out) {
        return this.cache.getAvailableItems(out);
    }
    
    @Override
    public IItemStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEItemStack> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEItemStack> l) {
        this.listeners.remove(l);
    }
    
    private void postDifference(final Iterable<IAEItemStack> a) {
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object>> i = this.listeners.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object> l = i.next();
            final IMEMonitorHandlerReceiver<IAEItemStack> key = l.getKey();
            if (key.isValid(l.getValue())) {
                key.postChange(this, a, this.mySource);
            }
            else {
                i.remove();
            }
        }
    }
    
    private static class InventoryCache
    {
        private IAEItemStack[] cachedAeStacks;
        private final IItemHandler itemHandler;
        
        public InventoryCache(final IItemHandler itemHandler) {
            this.cachedAeStacks = new IAEItemStack[0];
            this.itemHandler = itemHandler;
        }
        
        public IItemList<IAEItemStack> getAvailableItems(final IItemList<IAEItemStack> out) {
            Arrays.stream(this.cachedAeStacks).forEach(out::add);
            return out;
        }
        
        public List<IAEItemStack> update() {
            final List<IAEItemStack> changes = new ArrayList<IAEItemStack>();
            final int slots = this.itemHandler.getSlots();
            if (slots > this.cachedAeStacks.length) {
                this.cachedAeStacks = Arrays.copyOf(this.cachedAeStacks, slots);
            }
            for (int slot = 0; slot < slots; ++slot) {
                final IAEItemStack oldAeIS = this.cachedAeStacks[slot];
                final ItemStack newIS = this.itemHandler.getStackInSlot(slot);
                this.handlePossibleSlotChanges(slot, oldAeIS, newIS, changes);
            }
            if (slots < this.cachedAeStacks.length) {
                for (int slot = slots; slot < this.cachedAeStacks.length; ++slot) {
                    final IAEItemStack aeStack = this.cachedAeStacks[slot];
                    if (aeStack != null) {
                        final IAEItemStack a = aeStack.copy();
                        a.setStackSize(-a.getStackSize());
                        changes.add(a);
                    }
                }
                this.cachedAeStacks = Arrays.copyOf(this.cachedAeStacks, slots);
            }
            return changes;
        }
        
        private void handlePossibleSlotChanges(final int slot, final IAEItemStack oldAeIS, final ItemStack newIS, final List<IAEItemStack> changes) {
            if (oldAeIS != null && oldAeIS.isSameType(newIS)) {
                this.handleStackSizeChanged(slot, oldAeIS, newIS, changes);
            }
            else {
                this.handleItemChanged(slot, oldAeIS, newIS, changes);
            }
        }
        
        private void handleStackSizeChanged(final int slot, final IAEItemStack oldAeIS, final ItemStack newIS, final List<IAEItemStack> changes) {
            final long diff = newIS.func_190916_E() - oldAeIS.getStackSize();
            if (diff != 0L) {
                final IAEItemStack stack = oldAeIS.copy();
                stack.setStackSize(newIS.func_190916_E());
                this.cachedAeStacks[slot] = stack;
                final IAEItemStack a = stack.copy();
                a.setStackSize(diff);
                changes.add(a);
            }
        }
        
        private void handleItemChanged(final int slot, final IAEItemStack oldAeIS, final ItemStack newIS, final List<IAEItemStack> changes) {
            this.cachedAeStacks[slot] = AEItemStack.fromItemStack(newIS);
            if (oldAeIS != null) {
                oldAeIS.setStackSize(-oldAeIS.getStackSize());
                changes.add(oldAeIS);
            }
            if (this.cachedAeStacks[slot] != null) {
                changes.add(this.cachedAeStacks[slot]);
            }
        }
    }
}
