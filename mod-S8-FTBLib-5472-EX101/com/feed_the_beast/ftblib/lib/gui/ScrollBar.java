// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import com.feed_the_beast.ftblib.lib.math.MathUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;

public class ScrollBar extends Widget
{
    public final Plane plane;
    private int scrollBarSize;
    private int value;
    private int scrollStep;
    private int grab;
    private int minValue;
    private int maxValue;
    private boolean canAlwaysScroll;
    private boolean canAlwaysScrollPlane;
    
    public ScrollBar(final Panel parent, final Plane p, final int ss) {
        super(parent);
        this.value = 0;
        this.scrollStep = 20;
        this.grab = -10000;
        this.minValue = 0;
        this.maxValue = 100;
        this.canAlwaysScroll = false;
        this.canAlwaysScrollPlane = true;
        this.plane = p;
        this.scrollBarSize = Math.max(ss, 0);
    }
    
    public void setCanAlwaysScroll(final boolean v) {
        this.canAlwaysScroll = v;
    }
    
    public void setCanAlwaysScrollPlane(final boolean v) {
        this.canAlwaysScrollPlane = v;
    }
    
    public void setMinValue(final int min) {
        this.minValue = min;
        this.setValue(this.getValue());
    }
    
    public int getMinValue() {
        return this.minValue;
    }
    
    public void setMaxValue(final int max) {
        this.maxValue = max;
        this.setValue(this.getValue());
    }
    
    public int getMaxValue() {
        return this.maxValue;
    }
    
    public void setScrollStep(final int s) {
        this.scrollStep = Math.max(1, s);
    }
    
    public int getScrollBarSize() {
        return this.scrollBarSize;
    }
    
    @Override
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver()) {
            this.grab = (this.plane.isVertical ? (this.getMouseY() - (this.getY() + this.getValueI(this.height - this.getScrollBarSize()))) : (this.getMouseX() - (this.getX() + this.getValueI(this.width - this.getScrollBarSize()))));
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseScrolled(final int scroll) {
        if (scroll != 0 && this.canMouseScrollPlane() && this.canMouseScroll()) {
            this.setValue(this.getValue() - this.getScrollStep() * scroll);
            return true;
        }
        return false;
    }
    
    @Override
    public void addMouseOverText(final List<String> list) {
        if (this.showValueOnMouseOver()) {
            final String t = this.getTitle();
            list.add(t.isEmpty() ? Integer.toString(this.getValue()) : (t + ": " + this.getValue()));
        }
        if (Theme.renderDebugBoxes) {
            list.add(TextFormatting.DARK_GRAY + "Size: " + this.getScrollBarSize());
            list.add(TextFormatting.DARK_GRAY + "Max: " + this.getMaxValue());
            list.add(TextFormatting.DARK_GRAY + "Value: " + this.getValue());
        }
    }
    
    public boolean showValueOnMouseOver() {
        return false;
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        final int scrollBarSize = this.getScrollBarSize();
        if (scrollBarSize > 0) {
            int v = this.getValue();
            if (this.grab != -10000) {
                if (Widget.isMouseButtonDown(MouseButton.LEFT)) {
                    if (this.plane.isVertical) {
                        v = (int)((this.getMouseY() - (y + this.grab)) * this.getMaxValue() / (double)(this.height - scrollBarSize));
                    }
                    else {
                        v = (int)((this.getMouseX() - (x + this.grab)) * this.getMaxValue() / (double)(this.width - scrollBarSize));
                    }
                }
                else {
                    this.grab = -10000;
                }
            }
            this.setValue(v);
        }
        this.drawBackground(theme, x, y, this.width, this.height);
        if (scrollBarSize > 0) {
            if (this.plane.isVertical) {
                this.drawScrollBar(theme, x, y + this.getValueI(this.height - scrollBarSize), this.width, scrollBarSize);
            }
            else {
                this.drawScrollBar(theme, x + this.getValueI(this.width - scrollBarSize), y, scrollBarSize, this.height);
            }
        }
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawScrollBarBackground(x, y, w, h, this.getWidgetType());
    }
    
    public void drawScrollBar(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawScrollBar(x, y, w, h, WidgetType.mouseOver(this.grab != -10000), this.plane.isVertical);
    }
    
    public void onMoved() {
    }
    
    public boolean canMouseScrollPlane() {
        return this.canAlwaysScrollPlane || isShiftKeyDown() != this.plane.isVertical;
    }
    
    public boolean canMouseScroll() {
        return this.canAlwaysScroll || this.isMouseOver();
    }
    
    public void setValue(int v) {
        v = MathHelper.func_76125_a(v, this.getMinValue(), this.getMaxValue());
        if (this.value != v) {
            this.value = v;
            this.onMoved();
        }
    }
    
    public int getValue() {
        return this.value;
    }
    
    public int getValueI(final int max) {
        return (int)MathUtils.map(this.getMinValue(), this.getMaxValue(), 0.0, max, this.value);
    }
    
    public int getScrollStep() {
        return this.scrollStep;
    }
    
    public enum Plane
    {
        HORIZONTAL(false), 
        VERTICAL(true);
        
        public final boolean isVertical;
        
        private Plane(final boolean v) {
            this.isVertical = v;
        }
    }
}
