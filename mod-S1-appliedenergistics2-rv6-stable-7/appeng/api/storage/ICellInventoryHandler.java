// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import appeng.api.config.IncludeExclude;
import javax.annotation.Nullable;
import appeng.api.storage.data.IAEStack;

public interface ICellInventoryHandler<T extends IAEStack<T>> extends IMEInventoryHandler<T>
{
    @Nullable
    ICellInventory<T> getCellInv();
    
    boolean isPreformatted();
    
    boolean isFuzzy();
    
    IncludeExclude getIncludeExcludeMode();
}
