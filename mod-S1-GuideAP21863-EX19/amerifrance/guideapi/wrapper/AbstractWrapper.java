// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.wrapper;

import amerifrance.guideapi.gui.GuiBase;

public abstract class AbstractWrapper
{
    public abstract void onHoverOver(final int p0, final int p1);
    
    public abstract boolean canPlayerSee();
    
    public abstract void draw(final int p0, final int p1, final GuiBase p2);
    
    public abstract void drawExtras(final int p0, final int p1, final GuiBase p2);
    
    public abstract boolean isMouseOnWrapper(final int p0, final int p1);
}
