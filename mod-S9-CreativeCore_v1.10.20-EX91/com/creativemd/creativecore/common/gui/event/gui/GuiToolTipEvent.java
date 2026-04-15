// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.event.gui;

import com.creativemd.creativecore.common.gui.GuiControl;
import java.util.List;

public class GuiToolTipEvent extends GuiControlEvent
{
    public List<String> tooltip;
    
    public GuiToolTipEvent(final List<String> tooltip, final GuiControl source) {
        super(source);
        this.tooltip = tooltip;
    }
    
    @Override
    public boolean isCancelable() {
        return true;
    }
}
