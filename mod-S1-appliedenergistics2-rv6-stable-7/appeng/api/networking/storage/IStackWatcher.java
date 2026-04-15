// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.storage;

import appeng.api.storage.data.IAEStack;

public interface IStackWatcher
{
    boolean add(final IAEStack<?> p0);
    
    boolean remove(final IAEStack<?> p0);
    
    void reset();
}
