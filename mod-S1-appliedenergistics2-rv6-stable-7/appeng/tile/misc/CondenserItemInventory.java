// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.api.storage.data.IAEStack;
import java.util.Iterator;
import appeng.api.networking.storage.IBaseMonitor;
import java.util.Map;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.api.config.AccessRestriction;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IItemList;
import net.minecraft.item.ItemStack;
import appeng.util.item.AEItemStack;
import appeng.api.config.Actionable;
import appeng.me.helpers.BaseActionSource;
import appeng.api.networking.security.IActionSource;
import appeng.util.item.ItemList;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import java.util.HashMap;
import appeng.me.storage.ITickingMonitor;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitor;

class CondenserItemInventory implements IMEMonitor<IAEItemStack>, ITickingMonitor
{
    private final HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object> listeners;
    private final TileCondenser target;
    private boolean hasChanged;
    private final ItemList cachedList;
    private IActionSource actionSource;
    private ItemList changeSet;
    
    CondenserItemInventory(final TileCondenser te) {
        this.listeners = new HashMap<IMEMonitorHandlerReceiver<IAEItemStack>, Object>();
        this.hasChanged = true;
        this.cachedList = new ItemList();
        this.actionSource = new BaseActionSource();
        this.changeSet = new ItemList();
        this.target = te;
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable mode, final IActionSource src) {
        if (mode == Actionable.MODULATE && input != null) {
            this.target.addPower((double)input.getStackSize());
        }
        return null;
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable mode, final IActionSource src) {
        AEItemStack ret = null;
        final ItemStack slotItem = this.target.getOutputSlot().getStackInSlot(0);
        if (!slotItem.func_190926_b() && request.isSameType(slotItem)) {
            final int count = (int)Math.min(request.getStackSize(), 2147483647L);
            ret = AEItemStack.fromItemStack(this.target.getOutputSlot().extractItem(0, count, mode == Actionable.SIMULATE));
        }
        return ret;
    }
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList<IAEItemStack> out) {
        if (!this.target.getOutputSlot().getStackInSlot(0).func_190926_b()) {
            out.add(AEItemStack.fromItemStack(this.target.getOutputSlot().getStackInSlot(0)));
        }
        return out;
    }
    
    @Override
    public IItemList<IAEItemStack> getStorageList() {
        if (this.hasChanged) {
            this.hasChanged = false;
            this.cachedList.resetStatus();
            return this.getAvailableItems(this.cachedList);
        }
        return this.cachedList;
    }
    
    @Override
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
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
        return i == 2;
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEItemStack> l, final Object verificationToken) {
        this.listeners.put(l, verificationToken);
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEItemStack> l) {
        this.listeners.remove(l);
    }
    
    public void updateOutput(final ItemStack added, final ItemStack removed) {
        this.hasChanged = true;
        if (!added.func_190926_b()) {
            this.changeSet.add((IAEItemStack)AEItemStack.fromItemStack(added));
        }
        if (!removed.func_190926_b()) {
            this.changeSet.add((IAEItemStack)AEItemStack.fromItemStack(removed).setStackSize(-removed.func_190916_E()));
        }
    }
    
    @Override
    public TickRateModulation onTick() {
        final ItemList currentChanges = this.changeSet;
        if (currentChanges.isEmpty()) {
            return TickRateModulation.IDLE;
        }
        this.changeSet = new ItemList();
        final Iterator<Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object>> i = this.listeners.entrySet().iterator();
        while (i.hasNext()) {
            final Map.Entry<IMEMonitorHandlerReceiver<IAEItemStack>, Object> l = i.next();
            final IMEMonitorHandlerReceiver<IAEItemStack> key = l.getKey();
            if (key.isValid(l.getValue())) {
                key.postChange(this, currentChanges, this.actionSource);
            }
            else {
                i.remove();
            }
        }
        return TickRateModulation.URGENT;
    }
    
    @Override
    public void setActionSource(final IActionSource actionSource) {
        this.actionSource = actionSource;
    }
}
