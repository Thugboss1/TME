// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import appeng.me.GridStorage;

public interface IWorldGridStorageData
{
    @Nullable
    GridStorage getGridStorage(final long p0);
    
    @Nonnull
    GridStorage getNewGridStorage();
    
    long nextGridStorage();
    
    void destroyGridStorage(final long p0);
    
    int getNextOrderedValue(final String p0);
}
