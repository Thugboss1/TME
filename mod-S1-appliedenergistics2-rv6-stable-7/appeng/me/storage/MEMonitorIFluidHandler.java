// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.storage.data.IAEStack;
import appeng.api.config.AccessRestriction;
import appeng.api.networking.storage.IBaseMonitor;
import java.util.Map;
import java.util.Iterator;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.List;
import java.util.ArrayList;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.storage.IStorageChannel;
import net.minecraftforge.fluids.FluidStack;
import appeng.api.config.Actionable;
import java.util.concurrent.ConcurrentSkipListMap;
import appeng.api.AEApi;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.config.StorageFilter;
import appeng.api.networking.security.IActionSource;
import java.util.NavigableMap;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.HashMap;
import appeng.api.storage.data.IItemList;
import net.minecraftforge.fluids.capability.IFluidHandler;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IMEMonitor;

public class MEMonitorIFluidHandler implements IMEMonitor<IAEFluidStack>, ITickingMonitor
{
    private final IFluidHandler handler;
    private final IItemList<IAEFluidStack> list;
    private final HashMap<IMEMonitorHandlerReceiver<IAEFluidStack>, Object> listeners;
    private final NavigableMap<Integer, CachedFluidStack> memory;
    private IActionSource mySource;
    private StorageFilter mode;
    
    public MEMonitorIFluidHandler(final IFluidHandler handler) {
        this.list = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createList();
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<IAEFluidStack>, Object>();
        this.mode = StorageFilter.EXTRACTABLE_ONLY;
        this.handler = handler;
        this.memory = new ConcurrentSkipListMap<Integer, CachedFluidStack>();
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEFluidStack> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEFluidStack> l) {
        this.listeners.remove(l);
    }
    
    @Override
    public IAEFluidStack injectItems(final IAEFluidStack input, final Actionable type, final IActionSource src) {
        final int filled = this.handler.fill(input.getFluidStack(), type == Actionable.MODULATE);
        if (filled == 0) {
            return input.copy();
        }
        if (type == Actionable.MODULATE) {
            this.onTick();
        }
        if (filled == input.getStackSize()) {
            return null;
        }
        final IAEFluidStack o = input.copy();
        o.setStackSize(input.getStackSize() - filled);
        return o;
    }
    
    @Override
    public IAEFluidStack extractItems(final IAEFluidStack request, final Actionable type, final IActionSource src) {
        final FluidStack removed = this.handler.drain(request.getFluidStack(), type == Actionable.MODULATE);
        if (removed == null || removed.amount == 0) {
            return null;
        }
        if (type == Actionable.MODULATE) {
            this.onTick();
        }
        final IAEFluidStack o = request.copy();
        o.setStackSize(removed.amount);
        return o;
    }
    
    @Override
    public IStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    @Override
    public TickRateModulation onTick() {
        final List<IAEFluidStack> changes = new ArrayList<IAEFluidStack>();
        this.list.resetStatus();
        int high = 0;
        boolean changed = false;
        final IFluidTankProperties[] props = this.handler.getTankProperties();
        for (int slot = 0; slot < this.handler.getTankProperties().length; ++slot) {
            final CachedFluidStack old = this.memory.get(slot);
            high = Math.max(high, slot);
            final FluidStack newIS = (!props[slot].canDrain() && this.getMode() == StorageFilter.EXTRACTABLE_ONLY) ? null : props[slot].getContents();
            final FluidStack oldIS = (old == null) ? null : old.fluidStack;
            if (isDifferent(newIS, oldIS)) {
                final CachedFluidStack cis = new CachedFluidStack(newIS);
                this.memory.put(slot, cis);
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
                final int newSize = (newIS == null) ? 0 : newIS.amount;
                final int diff = newSize - ((oldIS == null) ? 0 : oldIS.amount);
                IAEFluidStack stack = null;
                if (newIS != null) {
                    stack = ((old == null || old.aeStack == null) ? AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createStack(newIS) : old.aeStack.copy());
                }
                if (stack != null) {
                    stack.setStackSize(newSize);
                    this.list.add(stack);
                }
                if (diff != 0 && stack != null) {
                    final CachedFluidStack cis2 = new CachedFluidStack(newIS);
                    this.memory.put(slot, cis2);
                    final IAEFluidStack a = stack.copy();
                    a.setStackSize(diff);
                    changes.add(a);
                    changed = true;
                }
            }
        }
        final NavigableMap<Integer, CachedFluidStack> end = this.memory.tailMap(high, false);
        if (!end.isEmpty()) {
            for (final CachedFluidStack cis3 : end.values()) {
                if (cis3 != null && cis3.aeStack != null) {
                    final IAEFluidStack a2 = cis3.aeStack.copy();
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
    
    private static boolean isDifferent(final FluidStack a, final FluidStack b) {
        return a != b && (a == null || b == null || !a.getFluid().equals(b.getFluid()));
    }
    
    private void postDifference(final Iterable<IAEFluidStack> a) {
        if (a != null) {
            final Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEFluidStack>, Object>> i = this.listeners.entrySet().iterator();
            while (i.hasNext()) {
                final Map.Entry<IMEMonitorHandlerReceiver<IAEFluidStack>, Object> l = i.next();
                final IMEMonitorHandlerReceiver<IAEFluidStack> key = l.getKey();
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
    public boolean isPrioritized(final IAEFluidStack input) {
        return false;
    }
    
    @Override
    public boolean canAccept(final IAEFluidStack input) {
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
    public IItemList<IAEFluidStack> getAvailableItems(final IItemList out) {
        for (final CachedFluidStack is : this.memory.values()) {
            out.addStorage(is.aeStack);
        }
        return out;
    }
    
    @Override
    public IItemList<IAEFluidStack> getStorageList() {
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
    
    private static class CachedFluidStack
    {
        private final FluidStack fluidStack;
        private final IAEFluidStack aeStack;
        
        CachedFluidStack(final FluidStack is) {
            if (is == null) {
                this.fluidStack = null;
                this.aeStack = null;
            }
            else {
                this.fluidStack = is.copy();
                this.aeStack = AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class).createStack(is);
            }
        }
    }
}
