// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.gui.interfaces.Signal;
import org.lwjgl.util.Point;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.interfaces.IWidget;
import mcp.mobius.waila.gui.events.MouseEvent;

public class LayoutCanvas extends LayoutBase
{
    private MouseEvent lastMouseEvent;
    private IWidget draggedWidget;
    
    public LayoutCanvas() {
        super(null);
        this.draggedWidget = null;
        this.setGeometry(0.0, 0.0, this.rez.func_78326_a(), this.rez.func_78328_b(), CType.ABSXY, CType.ABSXY);
        Mouse.getDWheel();
        this.lastMouseEvent = new MouseEvent(this);
    }
    
    @Override
    public void draw() {
        this.rez = new ScaledResolution(this.mc);
        this.setGeometry(0.0, 0.0, this.rez.func_78326_a(), this.rez.func_78328_b(), CType.ABSXY, CType.ABSXY);
        super.draw();
        this.handleMouseInput();
    }
    
    @Override
    public void draw(final Point pos) {
        super.draw(pos);
    }
    
    @Override
    public void handleMouseInput() {
        final MouseEvent event = new MouseEvent(this);
        final MouseEvent.EventType type = event.getEventType(this.lastMouseEvent);
        final IWidget targetWidget = this.getWidgetAtCoordinates(event.x, event.y);
        switch (type) {
            case CLICK: {
                if (targetWidget != null) {
                    targetWidget.onMouseClick(event);
                    break;
                }
                break;
            }
            case DRAG: {
                if (targetWidget != null) {
                    targetWidget.onMouseDrag(event);
                    break;
                }
                break;
            }
            case MOVE: {
                if (targetWidget != null) {
                    targetWidget.onMouseMove(event);
                    break;
                }
                break;
            }
            case RELEASED: {
                if (targetWidget != null) {
                    targetWidget.onMouseRelease(event);
                    break;
                }
                break;
            }
            case WHEEL: {
                if (targetWidget != null) {
                    targetWidget.onMouseWheel(event);
                    break;
                }
                break;
            }
            case ENTER: {
                if (event.trgwidget != null) {
                    event.trgwidget.onMouseEnter(event);
                }
                if (this.lastMouseEvent.trgwidget != null) {
                    event.type = MouseEvent.EventType.LEAVE;
                    this.lastMouseEvent.trgwidget.onMouseLeave(event);
                    break;
                }
                break;
            }
        }
        this.lastMouseEvent = event;
    }
    
    @Override
    public void onWidgetEvent(final IWidget srcwidget, final Signal signal, final Object... params) {
        if (signal == Signal.DRAGGED) {
            this.draggedWidget = srcwidget;
        }
        else {
            super.onWidgetEvent(srcwidget, signal, params);
        }
    }
    
    @Override
    public void onMouseRelease(final MouseEvent event) {
        if (event.button == 0) {
            this.draggedWidget = null;
        }
        super.onMouseRelease(event);
    }
    
    @Override
    public void onMouseDrag(final MouseEvent event) {
        if (this.draggedWidget != null) {
            this.draggedWidget.onMouseDrag(event);
        }
        else {
            super.onMouseDrag(event);
        }
    }
}
