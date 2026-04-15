// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import java.util.Collection;

@FunctionalInterface
public interface ITooltipSupplier
{
    default boolean hasTooltip() {
        return true;
    }
    
    void addTooltip(final Collection<String> p0, final IGuiElement p1, final int p2, final int p3);
}
