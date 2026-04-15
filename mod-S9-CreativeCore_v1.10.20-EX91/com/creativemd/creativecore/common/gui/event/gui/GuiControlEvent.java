// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.event.gui;

import com.creativemd.creativecore.common.gui.CoreControl;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.ControlEvent;

public abstract class GuiControlEvent extends ControlEvent
{
    public GuiControlEvent(final GuiControl source) {
        super(source);
    }
}
