// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.interfaces;

import mcp.mobius.waila.gui.events.MouseEvent;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.widgets.WidgetGeometry;

public interface IWidget
{
    IWidget getParent();
    
    void setParent(final IWidget p0);
    
    WidgetGeometry getGeometry();
    
    IWidget setGeometry(final WidgetGeometry p0);
    
    IWidget setPos(final double p0, final double p1);
    
    IWidget setPos(final double p0, final double p1, final boolean p2, final boolean p3);
    
    IWidget setSize(final double p0, final double p1);
    
    IWidget setSize(final double p0, final double p1, final boolean p2, final boolean p3);
    
    IWidget adjustSize();
    
    Point getPos();
    
    Point getSize();
    
    int getRight();
    
    int getLeft();
    
    int getTop();
    
    int getBottom();
    
    void draw();
    
    void draw(final Point p0);
    
    void show();
    
    void hide();
    
    float getAlpha();
    
    void setAlpha(final float p0);
    
    boolean shouldRender();
    
    IWidget addWidget(final String p0, final IWidget p1);
    
    IWidget addWidget(final String p0, final IWidget p1, final RenderPriority p2);
    
    IWidget getWidget(final String p0);
    
    IWidget delWidget(final String p0);
    
    IWidget getWidgetAtCoordinates(final double p0, final double p1);
    
    boolean isWidgetAtCoordinates(final double p0, final double p1);
    
    void handleMouseInput();
    
    void onMouseClick(final MouseEvent p0);
    
    void onMouseDrag(final MouseEvent p0);
    
    void onMouseMove(final MouseEvent p0);
    
    void onMouseRelease(final MouseEvent p0);
    
    void onMouseWheel(final MouseEvent p0);
    
    void onMouseEnter(final MouseEvent p0);
    
    void onMouseLeave(final MouseEvent p0);
    
    void emit(final Signal p0, final Object... p1);
    
    void onWidgetEvent(final IWidget p0, final Signal p1, final Object... p2);
}
