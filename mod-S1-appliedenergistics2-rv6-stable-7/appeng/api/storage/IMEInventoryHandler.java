// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.config.AccessRestriction;
import appeng.api.storage.data.IAEStack;

public interface IMEInventoryHandler<T extends IAEStack<T>> extends IMEInventory<T>
{
    AccessRestriction getAccess();
    
    boolean isPrioritized(final T p0);
    
    boolean canAccept(final T p0);
    
    int getPriority();
    
    int getSlot();
    
    boolean validForPass(final int p0);
}
