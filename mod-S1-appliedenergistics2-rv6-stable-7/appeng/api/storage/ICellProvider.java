// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import java.util.List;

public interface ICellProvider
{
    List<IMEInventoryHandler> getCellArray(final IStorageChannel<?> p0);
    
    int getPriority();
}
