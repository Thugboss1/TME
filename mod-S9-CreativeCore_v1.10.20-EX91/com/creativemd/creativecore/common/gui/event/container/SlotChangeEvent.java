// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.event.container;

import com.creativemd.creativecore.common.gui.ContainerControl;

public class SlotChangeEvent extends ContainerControlEvent
{
    public SlotChangeEvent(final ContainerControl source) {
        super(source);
    }
    
    @Override
    public boolean isCancelable() {
        return false;
    }
}
