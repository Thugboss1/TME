// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

import appeng.api.networking.IGridNode;
import appeng.api.networking.crafting.ICraftingProvider;

public class MENetworkCraftingPatternChange extends MENetworkEvent
{
    public final ICraftingProvider provider;
    public final IGridNode node;
    
    public MENetworkCraftingPatternChange(final ICraftingProvider p, final IGridNode n) {
        this.provider = p;
        this.node = n;
    }
}
