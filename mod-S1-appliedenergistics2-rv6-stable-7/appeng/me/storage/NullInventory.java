// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.api.config.AccessRestriction;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.data.IItemList;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.data.IAEStack;

public class NullInventory<T extends IAEStack<T>> implements IMEInventoryHandler<T>
{
    @Override
    public T injectItems(final T input, final Actionable mode, final IActionSource src) {
        return input;
    }
    
    @Override
    public T extractItems(final T request, final Actionable mode, final IActionSource src) {
        return null;
    }
    
    @Override
    public IItemList<T> getAvailableItems(final IItemList out) {
        return out;
    }
    
    @Override
    public IStorageChannel getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public AccessRestriction getAccess() {
        return AccessRestriction.READ;
    }
    
    @Override
    public boolean isPrioritized(final T input) {
        return false;
    }
    
    @Override
    public boolean canAccept(final T input) {
        return false;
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
}
