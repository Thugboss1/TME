// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEItemStack;
import com.google.common.collect.ImmutableSet;
import appeng.api.networking.security.IActionHost;

public interface ICraftingRequester extends IActionHost
{
    ImmutableSet<ICraftingLink> getRequestedJobs();
    
    IAEItemStack injectCraftedItems(final ICraftingLink p0, final IAEItemStack p1, final Actionable p2);
    
    void jobStateChange(final ICraftingLink p0);
}
