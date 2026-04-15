// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.security;

import javax.annotation.Nonnull;
import appeng.api.networking.IGridNode;

public interface IActionHost
{
    @Nonnull
    IGridNode getActionableNode();
}
