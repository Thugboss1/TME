// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

import appeng.api.networking.IGridNode;

public class MENetworkPowerIdleChange extends MENetworkEvent
{
    public final IGridNode node;
    
    public MENetworkPowerIdleChange(final IGridNode nodeThatChanged) {
        this.node = nodeThatChanged;
    }
}
