// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiLabel extends GuiControl
{
    public String caption;
    public int color;
    
    public GuiLabel(final String caption, final int x, final int y) {
        this(caption, x, y, -1);
    }
    
    public GuiLabel(final String name, final String caption, final int x, final int y) {
        this(name, caption, x, y, -1);
    }
    
    public GuiLabel(final String name, final String caption, final int x, final int y, final int color) {
        this(name, caption, x, y, GuiRenderHelper.instance.getStringWidth(caption), GuiRenderHelper.instance.getFontHeight(), color);
    }
    
    public GuiLabel(final String caption, final int x, final int y, final int color) {
        this(caption, caption, x, y, color);
    }
    
    public GuiLabel(final String caption, final int x, final int y, final int width, final int height, final int color) {
        this(caption, caption, x, y, width, height, color);
    }
    
    public GuiLabel(final String name, final String caption, final int x, final int y, final int width, final int height, final int color) {
        super(name, x, y, width, height);
        this.width += this.getAdditionalSize();
        this.color = color;
        this.caption = caption;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        if (this.shouldDrawTitle()) {
            helper.drawStringWithShadow(this.caption, 0, 0, width, height, this.getColor(), this.getAdditionalSize());
        }
    }
    
    protected int getAdditionalSize() {
        return 0;
    }
    
    @Override
    public boolean hasBorder() {
        return false;
    }
    
    @Override
    public boolean hasBackground() {
        return false;
    }
    
    public boolean shouldDrawTitle() {
        return true;
    }
    
    public int getColor() {
        return this.color;
    }
}
