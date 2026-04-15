// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.widgets;

import mcp.mobius.waila.gui.helpers.UIHelper;
import mcp.mobius.waila.gui.interfaces.Signal;
import mcp.mobius.waila.gui.events.MouseEvent;
import org.lwjgl.util.Point;
import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.interfaces.IWidget;

public class ViewportScrollable extends WidgetBase
{
    IWidget attachedWidget;
    int yOffset;
    int step;
    
    public ViewportScrollable(final IWidget parent) {
        super(parent);
        this.attachedWidget = null;
        this.yOffset = 0;
        this.step = 5;
        this.addWidget("Cropping", new LayoutCropping(null)).setGeometry(new WidgetGeometry(0.0, 0.0, 100.0, 100.0, CType.RELXY, CType.RELXY, WAlign.LEFT, WAlign.TOP));
        this.addWidget("Escalator", new Escalator(null, this.step * 5)).setGeometry(new WidgetGeometry(100.0, 0.0, 8.0, 100.0, CType.RELXY, CType.REL_Y, WAlign.RIGHT, WAlign.TOP)).hide();
    }
    
    public IWidget attachWidget(final IWidget widget) {
        return this.attachedWidget = this.getWidget("Cropping").addWidget("Cropped", widget);
    }
    
    public IWidget getAttachedWidget() {
        return this.attachedWidget;
    }
    
    public IWidget setStep(final int step) {
        this.step = step;
        ((Escalator)this.getWidget("Escalator")).setStep(this.step * 5);
        return this;
    }
    
    @Override
    public void draw(final Point pos) {
    }
    
    @Override
    public void draw() {
        if (this.attachedWidget != null && this.attachedWidget.getSize().getY() > this.getSize().getY()) {
            this.getWidget("Escalator").show();
        }
        else {
            this.getWidget("Escalator").hide();
        }
        super.draw();
    }
    
    @Override
    public void onMouseWheel(final MouseEvent event) {
        this.yOffset += (int)(event.z / 120.0 * this.step);
        this.yOffset = Math.max(this.yOffset, this.getSize().getY() - this.attachedWidget.getSize().getY());
        this.yOffset = Math.min(this.yOffset, 0);
        ((LayoutCropping)this.getWidget("Cropping")).setOffsets(0, this.yOffset);
        ((Escalator)this.getWidget("Escalator")).setOffset(this.yOffset);
    }
    
    @Override
    public void onWidgetEvent(final IWidget srcwidget, final Signal signal, final Object... params) {
        if (srcwidget.equals(this.attachedWidget) && signal == Signal.GEOM_CHANGED) {
            ((Escalator)this.getWidget("Escalator")).setMaxValue(this.getSize().getY() - srcwidget.getSize().getY());
        }
        else if (srcwidget.equals(this.getWidget("Escalator")) && signal == Signal.VALUE_CHANGED) {
            this.yOffset = (int)params[0];
            ((LayoutCropping)this.getWidget("Cropping")).setOffsets(0, this.yOffset);
        }
        else {
            super.onWidgetEvent(srcwidget, signal, params);
        }
    }
    
    @Override
    public void onMouseDrag(final MouseEvent event) {
        if (this.getWidget("Escalator").shouldRender() && ((Escalator)this.getWidget("Escalator")).drag) {
            this.getWidget("Escalator").onMouseDrag(event);
        }
        else {
            super.onMouseDrag(event);
        }
    }
    
    @Override
    public void onMouseClick(final MouseEvent event) {
        if (event.button == 0) {
            if (!this.getWidget("Escalator").isWidgetAtCoordinates(event.x, event.y)) {
                ((Escalator)this.getWidget("Escalator")).drag = false;
                super.onMouseClick(event);
            }
            else {
                this.getWidget("Escalator").onMouseClick(event);
            }
        }
        else {
            super.onMouseClick(event);
        }
    }
    
    public class Escalator extends WidgetBase
    {
        int yOffset;
        int sizeCursor;
        int maxValue;
        int step;
        boolean drag;
        
        public Escalator(final IWidget parent, final int step) {
            this.yOffset = 0;
            this.sizeCursor = 8;
            this.maxValue = 0;
            this.step = 0;
            this.drag = false;
            this.parent = parent;
            this.step = step;
        }
        
        public void setOffset(final int yoffset) {
            this.yOffset = yoffset;
        }
        
        public void setMaxValue(final int value) {
            this.maxValue = value;
        }
        
        public void setStep(final int step) {
            this.step = step;
        }
        
        @Override
        public void draw(final Point pos) {
            UIHelper.drawGradientRect(this.getLeft(), this.getTop(), this.getRight(), this.getBottom(), 1, -6710887, -6710887);
            final int offsetScaled = (int)((this.getSize().getY() - (double)this.sizeCursor + 1.0) / this.maxValue * this.yOffset);
            UIHelper.drawGradientRect(this.getLeft(), this.getTop() + offsetScaled, this.getRight(), this.getTop() + offsetScaled + this.sizeCursor, 1, -1, -1);
        }
        
        @Override
        public void onMouseClick(final MouseEvent event) {
            if (event.button == 0) {
                final int offsetScaled = this.getTop() + (int)((this.getSize().getY() - (double)this.sizeCursor + 1.0) / this.maxValue * this.yOffset);
                this.drag = false;
                if (event.y < offsetScaled) {
                    this.yOffset += this.step;
                }
                else if (event.y > offsetScaled + this.sizeCursor) {
                    this.yOffset -= this.step;
                }
                else {
                    this.drag = true;
                }
                this.emit(Signal.VALUE_CHANGED, this.yOffset);
            }
            else {
                super.onMouseClick(event);
            }
        }
        
        @Override
        public void onMouseRelease(final MouseEvent event) {
            if (event.button == 0) {
                this.drag = false;
            }
            super.onMouseRelease(event);
        }
        
        @Override
        public void onMouseDrag(final MouseEvent event) {
            if (this.drag) {
                final int relativeY = (int)event.y - this.getTop();
                final double factor = (this.getSize().getY() - (double)this.sizeCursor + 1.0) / this.maxValue;
                this.yOffset = (int)(relativeY / factor);
                this.yOffset = Math.max(this.yOffset, this.maxValue);
                this.yOffset = Math.min(this.yOffset, 0);
                this.emit(Signal.VALUE_CHANGED, this.yOffset);
                this.emit(Signal.DRAGGED, this);
            }
            else {
                super.onMouseDrag(event);
            }
        }
    }
}
