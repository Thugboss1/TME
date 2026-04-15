// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.gui.helpers.UIHelper;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.IWidget;

public class LayoutBase extends WidgetBase
{
    protected int bgcolor1;
    protected int bgcolor2;
    protected boolean renderBG;
    
    public LayoutBase(final IWidget parent) {
        super(parent);
        this.bgcolor1 = 0;
        this.bgcolor2 = 0;
    }
    
    @Override
    public void draw(final Point pos) {
        if (this.renderBG) {
            UIHelper.drawGradientRect(this.getLeft(), this.getTop(), this.getRight(), this.getBottom(), 0, this.bgcolor1, this.bgcolor2);
        }
    }
    
    public void setBackgroundColors(final int bg1, final int bg2) {
        this.bgcolor1 = bg1;
        this.bgcolor2 = bg2;
        this.renderBG = true;
    }
}
