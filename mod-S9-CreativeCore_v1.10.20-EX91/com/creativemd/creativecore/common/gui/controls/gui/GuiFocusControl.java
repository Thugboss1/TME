// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.GuiControl;

public abstract class GuiFocusControl extends GuiControl
{
    public boolean focused;
    
    public GuiFocusControl(final String name, final int x, final int y, final int width, final int height) {
        super(name, x, y, width, height);
        this.focused = false;
    }
    
    @Override
    public void onLoseFocus() {
        this.focused = false;
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        return this.focused = true;
    }
}
