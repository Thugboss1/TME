// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.GuiRenderHelper;

public abstract class GuiButton extends GuiClickableLabel
{
    public GuiButton(final String caption, final int x, final int y) {
        this(caption, x, y, GuiRenderHelper.instance.getStringWidth(caption));
    }
    
    public GuiButton(final String caption, final int x, final int y, final int width) {
        this(caption, caption, x, y, width, 14);
    }
    
    public GuiButton(final String name, final String caption, final int x, final int y, final int width) {
        this(name, caption, x, y, width, 14);
    }
    
    public GuiButton(final String name, final String caption, final int x, final int y, final int width, final int height) {
        super(name, caption, x, y, width, height, -1);
    }
    
    public GuiButton(final String caption, final int x, final int y, final int width, final int height) {
        this(caption, caption, x, y, width, height);
    }
    
    @Override
    public boolean hasBorder() {
        return true;
    }
    
    @Override
    public boolean hasBackground() {
        return true;
    }
}
