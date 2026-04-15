// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

public class PanelScrollBar extends ScrollBar
{
    public final Panel panel;
    
    public PanelScrollBar(final Panel parent, final Plane plane, final Panel p) {
        super(parent, plane, 0);
        this.panel = p;
        this.panel.attachedScrollbar = this;
    }
    
    public PanelScrollBar(final Panel parent, final Panel panel) {
        this(parent, Plane.VERTICAL, panel);
    }
    
    @Override
    public void setMinValue(final int min) {
    }
    
    @Override
    public int getMinValue() {
        return 0;
    }
    
    @Override
    public void setMaxValue(final int max) {
        super.setMaxValue(max - (this.plane.isVertical ? this.panel.height : this.panel.width));
    }
    
    @Override
    public void setScrollStep(final int s) {
        this.panel.setScrollStep(s);
    }
    
    @Override
    public int getScrollStep() {
        return this.panel.getScrollStep();
    }
    
    @Override
    public int getScrollBarSize() {
        final int max = this.getMaxValue();
        if (max <= 0) {
            return 0;
        }
        int size;
        if (this.plane.isVertical) {
            size = (int)(this.panel.height / (double)(max + this.panel.height) * this.height);
        }
        else {
            size = (int)(this.panel.width / (double)(max + this.panel.width) * this.width);
        }
        return (size < 10) ? 10 : size;
    }
    
    @Override
    public void onMoved() {
        final int value = (this.getMaxValue() <= 0) ? 0 : this.getValue();
        if (this.plane.isVertical) {
            this.panel.setScrollY(value);
        }
        else {
            this.panel.setScrollX(value);
        }
    }
    
    @Override
    public boolean canMouseScroll() {
        return super.canMouseScroll() || this.panel.isMouseOver();
    }
}
