// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

import appeng.api.networking.IGridNode;

public class MENetworkCraftingCpuChange extends MENetworkEvent
{
    public final IGridNode node;
    
    public MENetworkCraftingCpuChange(final IGridNode n) {
        this.node = n;
    }
}
