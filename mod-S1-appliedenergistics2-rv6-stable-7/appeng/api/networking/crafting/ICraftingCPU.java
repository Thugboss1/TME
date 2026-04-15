// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import appeng.api.networking.security.IActionSource;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.storage.IBaseMonitor;

public interface ICraftingCPU extends IBaseMonitor<IAEItemStack>
{
    boolean isBusy();
    
    IActionSource getActionSource();
    
    long getAvailableStorage();
    
    int getCoProcessors();
    
    String getName();
}
