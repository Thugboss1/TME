// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import javax.annotation.Nonnull;

public interface IGridCache
{
    void onUpdateTick();
    
    void removeNode(@Nonnull final IGridNode p0, @Nonnull final IGridHost p1);
    
    void addNode(@Nonnull final IGridNode p0, @Nonnull final IGridHost p1);
    
    void onSplit(@Nonnull final IGridStorage p0);
    
    void onJoin(@Nonnull final IGridStorage p0);
    
    void populateGridStorage(@Nonnull final IGridStorage p0);
}
