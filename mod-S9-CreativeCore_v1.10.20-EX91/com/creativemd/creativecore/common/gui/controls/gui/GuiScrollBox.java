// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.GuiControl;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.utils.math.SmoothValue;
import com.creativemd.creativecore.common.gui.container.GuiParent;

public class GuiScrollBox extends GuiParent
{
    public int maxScroll;
    public SmoothValue scrolled;
    public float scaleFactor;
    public boolean dragged;
    public int scrollbarWidth;
    
    public GuiScrollBox(final String name, final int x, final int y, final int width, final int height) {
        this(name, x, y, width, height, 1.0f);
    }
    
    public GuiScrollBox(final String name, final int x, final int y, final int width, final int height, final float scaleFactor) {
        super(name, x, y, width, height);
        this.maxScroll = 0;
        this.scrolled = new SmoothValue(200L);
        this.scrollbarWidth = 6;
        this.scaleFactor = scaleFactor;
        this.marginWidth = 0;
    }
    
    @Override
    public float getScaleFactor() {
        return this.scaleFactor;
    }
    
    @Override
    public double getOffsetY() {
        return -this.scrolled.current();
    }
    
    public void onScrolled() {
        if (this.scrolled.aimed() < 0.0) {
            this.scrolled.set(0.0);
        }
        if (this.scrolled.aimed() > this.maxScroll) {
            this.scrolled.set(this.maxScroll);
        }
    }
    
    @Override
    public boolean mouseScrolled(final int x, final int y, final int scrolled) {
        if (super.mouseScrolled(x, y, scrolled)) {
            return true;
        }
        this.scrolled.set(this.scrolled.aimed() - scrolled * 20);
        this.onScrolled();
        return true;
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        if (button == 0 && this.width - x + this.posX <= this.scrollbarWidth && this.needsScrollbar()) {
            GuiControl.playSound(SoundEvents.field_187909_gi);
            return this.dragged = true;
        }
        return super.mousePressed(x, y, button);
    }
    
    @Override
    public void mouseMove(final int x, final int y, final int button) {
        if (this.dragged) {
            final double percent = (y - this.posY) / (double)this.height;
            this.scrolled.set((int)(percent * this.maxScroll));
            this.onScrolled();
        }
        super.mouseMove(x, y, button);
    }
    
    @Override
    public void mouseReleased(final int x, final int y, final int button) {
        super.mouseReleased(x, y, button);
        this.dragged = false;
    }
    
    public boolean needsScrollbar() {
        return this.lastRenderedHeight > this.height - this.getContentOffset() * 2;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        super.renderContent(helper, style, width - this.scrollbarWidth, height);
        style.getBorder(this).renderStyle(width - this.scrollbarWidth, 0, helper, this.scrollbarWidth, height);
        style.getMouseOverBackground(this).renderStyle(width - this.scrollbarWidth + 1, 0, helper, this.scrollbarWidth - 1, height);
        this.scrolled.tick();
        int scrollThingHeight = Math.max(10, Math.min(height, this.lastRenderedHeight / height / height));
        if (this.lastRenderedHeight < height) {
            scrollThingHeight = height;
        }
        final double percent = this.scrolled.current() / this.maxScroll;
        style.getFace(this).renderStyle(width - this.scrollbarWidth + 1, (int)(percent * (height - scrollThingHeight)), helper, this.scrollbarWidth - 1, scrollThingHeight);
        this.maxScroll = Math.max(0, this.lastRenderedHeight - height) + 5;
    }
    
    @Override
    public boolean hasMouseOverEffect() {
        return false;
    }
}
