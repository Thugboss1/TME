// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import appeng.api.storage.data.IAEItemStack;

public interface ICraftingWatcherHost
{
    void updateWatcher(final ICraftingWatcher p0);
    
    void onRequestChange(final ICraftingGrid p0, final IAEItemStack p1);
}
