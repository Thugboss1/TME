// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import java.util.List;

@FunctionalInterface
public interface ITooltipCallback<T>
{
    void onTooltip(final int p0, final boolean p1, final T p2, final List<String> p3);
}
