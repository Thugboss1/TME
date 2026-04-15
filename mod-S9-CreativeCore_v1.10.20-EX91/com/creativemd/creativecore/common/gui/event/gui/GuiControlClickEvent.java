// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.event.gui;

import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiControlClickEvent extends GuiControlEvent
{
    public int mouseX;
    public int mouseY;
    public int button;
    
    public GuiControlClickEvent(final GuiControl source, final int mouseX, final int mouseY, final int button) {
        super(source);
        this.mouseX = mouseX;
        this.mouseY = mouseY;
        this.button = button;
    }
    
    @Override
    public boolean isCancelable() {
        return false;
    }
}
