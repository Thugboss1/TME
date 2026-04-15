// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import javax.annotation.Nonnull;
import java.awt.Dimension;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public interface IWailaTooltipRenderer
{
    @Nonnull
    Dimension getSize(final String[] p0, final IWailaCommonAccessor p1);
    
    void draw(final String[] p0, final IWailaCommonAccessor p1);
}
