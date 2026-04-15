// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import java.awt.Rectangle;

public interface TooltipProvider
{
    Rectangle getTooltipBounds(final blk p0, final int p1, final int p2);
    
    String[] getTooltipLines(final bja p0, final int p1);
    
    boolean isRenderBorder();
}
