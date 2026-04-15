// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import java.util.function.Consumer;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.Arrays;
import java.util.ArrayList;
import appeng.api.storage.data.IAEStack;
import java.util.Iterator;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IItemList;
import java.util.List;
import appeng.api.networking.ticking.TickRateModulation;
import net.minecraftforge.fluids.FluidStack;
import appeng.fluids.util.AEFluidStack;
import appeng.me.GridAccessException;
import appeng.api.config.Actionable;
import java.util.HashMap;
import appeng.me.helpers.IGridProxyable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.Map;
import appeng.me.storage.ITickingMonitor;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.IMEInventory;

public class FluidHandlerAdapter implements IMEInventory<IAEFluidStack>, IBaseMonitor<IAEFluidStack>, ITickingMonitor
{
    private final Map<IMEMonitorHandlerReceiver<IAEFluidStack>, Object> listeners;
    private IActionSource source;
    private final IFluidHandler fluidHandler;
    private final IGridProxyable proxyable;
    private final InventoryCache cache;
    
    FluidHandlerAdapter(final IFluidHandler fluidHandler, final IGridProxyable proxy) {
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<IAEFluidStack>, Object>();
        this.fluidHandler = fluidHandler;
        this.proxyable = proxy;
        this.cache = new InventoryCache(this.fluidHandler);
    }
    
    @Override
    public IAEFluidStack injectItems(final IAEFluidStack input, final Actionable type, final IActionSource src) {
        final FluidStack fluidStack = input.getFluidStack();
        final int wasFillled = this.fluidHandler.fill(fluidStack, type != Actionable.SIMULATE);
        final int remaining = fluidStack.amount - wasFillled;
        if (fluidStack.amount == remaining) {
            return input;
        }
        if (type == Actionable.MODULATE) {
            try {
                this.proxyable.getProxy().getTick().alertDevice(this.proxyable.getProxy().getNode());
            }
            catch (final GridAccessException ex) {}
        }
        fluidStack.amount = remaining;
        return AEFluidStack.fromFluidStack(fluidStack);
    }
    
    @Override
    public IAEFluidStack extractItems(final IAEFluidStack request, final Actionable mode, final IActionSource src) {
        final FluidStack requestedFluidStack = request.getFluidStack();
        final boolean doDrain = mode == Actionable.MODULATE;
        final FluidStack gathered = this.fluidHandler.drain(requestedFluidStack, doDrain);
        if (gathered == null) {
            return null;
        }
        if (mode == Actionable.MODULATE) {
            try {
                this.proxyable.getProxy().getTick().alertDevice(this.proxyable.getProxy().getNode());
            }
            catch (final GridAccessException ex) {}
        }
        return AEFluidStack.fromFluidStack(gathered);
    }
    
    @Override
    public TickRateModulation onTick() {
        final List<IAEFluidStack> changes = this.cache.update();
        if (!changes.isEmpty()) {
            this.postDifference(changes);
            return TickRateModulation.URGENT;
        }
        return TickRateModulation.SLOWER;
    }
    
    @Override
    public IItemList<IAEFluidStack> getAvailableItems(final IItemList<IAEFluidStack> out) {
        return this.cache.getAvailableItems(out);
    }
    
    @Override
    public IStorageChannel<IAEFluidStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    @Override
    public void setActionSource(final IActionSource source) {
        this.source = source;
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEFluidStack> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEFluidStack> l) {
        this.listeners.remove(l);
    }
    
    private void postDifference(final Iterable<IAEFluidStack> a) {
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEFluidStack>, Object>> i = this.listeners.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<IAEFluidStack>, Object> l = i.next();
            final IMEMonitorHandlerReceiver<IAEFluidStack> key = l.getKey();
            if (key.isValid(l.getValue())) {
                key.postChange(this, a, this.source);
            }
            else {
                i.remove();
            }
        }
    }
    
    private static class InventoryCache
    {
        private IAEFluidStack[] cachedAeStacks;
        private final IFluidHandler fluidHandler;
        
        public InventoryCache(final IFluidHandler fluidHandler) {
            this.cachedAeStacks = new IAEFluidStack[0];
            this.fluidHandler = fluidHandler;
        }
        
        public List<IAEFluidStack> update() {
            final List<IAEFluidStack> changes = new ArrayList<IAEFluidStack>();
            final IFluidTankProperties[] tankProperties = this.fluidHandler.getTankProperties();
            final int slots = tankProperties.length;
            if (slots > this.cachedAeStacks.length) {
                this.cachedAeStacks = Arrays.copyOf(this.cachedAeStacks, slots);
            }
            for (int slot = 0; slot < slots; ++slot) {
                final IAEFluidStack oldAEFS = this.cachedAeStacks[slot];
                final FluidStack newFS = tankProperties[slot].getContents();
                this.handlePossibleSlotChanges(slot, oldAEFS, newFS, changes);
            }
            if (slots < this.cachedAeStacks.length) {
                for (int slot = slots; slot < this.cachedAeStacks.length; ++slot) {
                    final IAEFluidStack aeStack = this.cachedAeStacks[slot];
                    if (aeStack != null) {
                        final IAEFluidStack a = aeStack.copy();
                        a.setStackSize(-a.getStackSize());
                        changes.add(a);
                    }
                }
                this.cachedAeStacks = Arrays.copyOf(this.cachedAeStacks, slots);
            }
            return changes;
        }
        
        public IItemList<IAEFluidStack> getAvailableItems(final IItemList<IAEFluidStack> out) {
            Arrays.stream(this.cachedAeStacks).forEach(out::add);
            return out;
        }
        
        private void handlePossibleSlotChanges(final int slot, final IAEFluidStack oldAeFS, final FluidStack newFS, final List<IAEFluidStack> changes) {
            if (oldAeFS != null && oldAeFS.getFluidStack().isFluidEqual(newFS)) {
                this.handleStackSizeChanged(slot, oldAeFS, newFS, changes);
            }
            else {
                this.handleFluidChanged(slot, oldAeFS, newFS, changes);
            }
        }
        
        private void handleStackSizeChanged(final int slot, final IAEFluidStack oldAeFS, final FluidStack newFS, final List<IAEFluidStack> changes) {
            final long diff = newFS.amount - oldAeFS.getStackSize();
            if (diff != 0L) {
                final IAEFluidStack stack = oldAeFS.copy();
                stack.setStackSize(newFS.amount);
                this.cachedAeStacks[slot] = stack;
                final IAEFluidStack a = stack.copy();
                a.setStackSize(diff);
                changes.add(a);
            }
        }
        
        private void handleFluidChanged(final int slot, final IAEFluidStack oldAeFS, final FluidStack newFS, final List<IAEFluidStack> changes) {
            this.cachedAeStacks[slot] = AEFluidStack.fromFluidStack(newFS);
            if (oldAeFS != null) {
                oldAeFS.setStackSize(-oldAeFS.getStackSize());
                changes.add(oldAeFS);
            }
            if (this.cachedAeStacks[slot] != null) {
                changes.add(this.cachedAeStacks[slot]);
            }
        }
    }
}
