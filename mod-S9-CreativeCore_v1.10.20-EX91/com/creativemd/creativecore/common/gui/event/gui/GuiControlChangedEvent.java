// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.event.gui;

import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiControlChangedEvent extends GuiControlEvent
{
    public GuiControlChangedEvent(final GuiControl source) {
        super(source);
    }
    
    @Override
    public boolean isCancelable() {
        return false;
    }
}
