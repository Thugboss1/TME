// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.lib;

@FunctionalInterface
public interface GuiColourProvider<R>
{
    R getColour();
    
    public interface HoverDisableColour<R>
    {
        R getColour(final boolean p0, final boolean p1);
    }
    
    public interface HoverColour<R>
    {
        R getColour(final boolean p0);
    }
}
