// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.interfaces.IWidget;

public class LayoutMargin extends LayoutBase
{
    int left;
    int right;
    int top;
    int bottom;
    
    public LayoutMargin(final IWidget parent) {
        super(parent);
        this.left = 0;
        this.right = 0;
        this.top = 0;
        this.bottom = 0;
        this.setGeometry(new WidgetGeometry(0.0, 0.0, 0.0, 0.0, CType.ABSXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
    }
    
    public void setMargins(final int left, final int right, final int top, final int bottom) {
        this.left = left;
        this.right = right;
        this.top = top;
        this.bottom = bottom;
    }
    
    @Override
    public Point getSize() {
        final Point parentSize = this.parent.getSize();
        return new Point(parentSize.getX() - this.left - this.right, parentSize.getY() - this.top - this.bottom);
    }
    
    @Override
    public Point getPos() {
        final Point parentPos = this.parent.getPos();
        return new Point(parentPos.getX() + this.left, parentPos.getY() + this.top);
    }
    
    @Override
    public void draw(final Point pos) {
        super.draw(pos);
    }
}
