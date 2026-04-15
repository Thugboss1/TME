// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.GuiControl;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;

public abstract class GuiClickableLabel extends GuiLabel
{
    public GuiClickableLabel(final String caption, final int x, final int y) {
        super(caption, x, y, 14737632);
    }
    
    public GuiClickableLabel(final String caption, final int x, final int y, final int color) {
        this(caption, caption, x, y, color);
    }
    
    public GuiClickableLabel(final String name, final String caption, final int x, final int y, final int color) {
        this(name, caption, x, y, GuiRenderHelper.instance.getStringWidth(caption), GuiRenderHelper.instance.getFontHeight(), color);
    }
    
    public GuiClickableLabel(final String caption, final int x, final int y, final int width, final int height, final int color) {
        this(caption, caption, x, y, width, height, color);
    }
    
    public GuiClickableLabel(final String name, final String caption, final int x, final int y, final int width, final int height, final int color) {
        super(name, caption, x, y, width, height, color);
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        GuiControl.playSound(SoundEvents.field_187909_gi);
        this.onClicked(x, y, button);
        return true;
    }
    
    public abstract void onClicked(final int p0, final int p1, final int p2);
}
